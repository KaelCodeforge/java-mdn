---
title: contentEquals()
compat: java.lang.String#contentEquals
---

# contentEquals()

```java
public boolean contentEquals(CharSequence charSequence)
public boolean contentEquals(StringBuffer stringBuffer)
```

## 描述

`String` 的 **`contentEquals()`** 方法把本字符串与另一个字符序列的**内容**逐字符比较，不要求对方是 `String`：`StringBuilder`、`StringBuffer`、任何 `CharSequence` 都能直接传。共有两个重载：一个收 `CharSequence`，一个收 `StringBuffer`。

**与 equals 的分工**

`equals` 的参数是 `Object`，但只认 `String`：内容一样也不是 `false` 的唯一来源——参数不是 `String` 就直接 `false`。所以 `"abc".equals(stringBuilder)` 永远是 `false`。`contentEquals` 补的正是这个缺口：它只看字符内容，不看对方是什么类。参数确实是 `String` 时两者结果一致，选哪个取决于有没有可能拿到非 `String`。

**两个重载怎么选**

`StringBuffer` 本身也是 `CharSequence`，声明成具体类型时编译器会优先选中更具体的 `contentEquals(StringBuffer)`；这个重载的实现只有一行，把参数转成 `CharSequence` 再委托过去：

```java
public boolean contentEquals(StringBuffer stringBuffer) {
    return contentEquals((CharSequence) stringBuffer);
}
```

真正的分路发生在 `CharSequence` 版本里，按**实参的运行时类型**走，加不加锁只看类型，与调的是哪个重载无关：

| 实参类型 | 做法 | 是否加锁 |
|---|---|---|
| `String` | 直接委托 `equals` | 否 |
| `StringBuffer` | 锁住该 buffer 后比较内部字符数组 | 是，锁住该 buffer |
| `StringBuilder` | 直接比较内部字符数组 | 否 |
| 其他 `CharSequence` | 先比 `length()`，再逐个 `charAt` | 否 |

### 比较任意 CharSequence

**String.contentEquals(CharSequence)**

<span id="contentEquals-CharSequence"></span>

```java
public boolean contentEquals(CharSequence charSequence)
```

最通用的版本，`StringBuilder`、`StringBuffer`、`CharBuffer` 等都能直接传。`String` 走 `equals`，`StringBuilder` 走内部字符数组，其余类型先比长度再逐位 `charAt`。

这条路径对 `StringBuilder` **不加锁**：如果别的线程正在改这个对象，逐字符读可能读到「一半旧一半新」的混合状态，比较结果没有意义。多线程共享一个 `StringBuilder` 本身就是错的；确实需要一致结果时，自己加锁或先 `toString()` 拿快照。

### 比较 StringBuffer

**String.contentEquals(StringBuffer)**

<span id="contentEquals-StringBuffer"></span>

```java
public boolean contentEquals(StringBuffer stringBuffer)
```

专为 `StringBuffer` 保留的重载，用于让重载解析和意图都明确落在这一支。行为上等价于把参数转成 `CharSequence` 再比——比较期间**锁住该 buffer**，其他线程对它的 `append` / `insert` / `setLength` 会等待，读到的一定是一致的内容，不会出现「前半段旧、后半段新」的撕裂状态。

几个使用要点：

- **锁只覆盖比较过程**。方法返回后 buffer 随时可能被改掉；需要「比较 + 后续操作」整体一致，锁要自己在外面加。
- **比较也会挡住写线程**。如果这个 buffer 是热点共享对象，一次比较会短暂阻塞其他写入方。
- **别为了比较先 `toString()`**。`toString()` 会复制一份字符数组（多一次 O(n) 的内存分配），`contentEquals` 直接读 buffer 内部的字符数组，不复制。

## 参数

<dl class="api-list">
<dt><code>charSequence</code></dt>
<dd>要比较的字符序列，接受任意 <code>CharSequence</code> 实现。</dd>
<dt><code>stringBuffer</code></dt>
<dd>要比较的缓冲区，比较期间会锁住它。可以为 <code>null</code>，但两个重载都会抛 <code>NullPointerException</code>。空字符序列是合法参数，只在两个都为空时才相等。</dd>
</dl>

## 返回值

`boolean`：长度相同且每个 UTF-16 `char` 都相同返回 `true`，否则 `false`。边界与口径：

- **长度不同直接 `false`**：不会抛下标越界之类的异常。空字符序列只和空字符串相等——`"abc".contentEquals("")` 是 `false`，`"".contentEquals("")` 是 `true`。
- **比较单位是 UTF-16 `char`**：与 `equals` 一致，不做 Unicode 归一化——`"é"`（单码点）与 `"é"`（`e` + 组合音标）不相等，emoji 按两个 `char` 比。
- **参数可变时，结果是调用那一刻的快照**：返回之后对方再 `append`，不影响已经拿到的 `boolean`；反过来，想把「当时的内容」留到以后用，仍然要 `toString()` 复制一份。

## 异常

| 情况 | 抛出的异常 |
|---|---|
| `charSequence` 为 `null`（`contentEquals(CharSequence)`） | `NullPointerException` |
| `stringBuffer` 为 `null`（`contentEquals(StringBuffer)`） | `NullPointerException` |

## 示例

**可变参数：结果跟着调用时刻走**

<!-- doctest java/lang/String/Compare.java#ce-cs-basic -->
```java
StringBuilder sb = new StringBuilder("abc");
System.out.println("\"abc\".contentEquals(sb) -> " + "abc".contentEquals(sb));
// => "abc".contentEquals(sb) -> true
sb.append("d");
System.out.println("append(\"d\") 之后 \"abc\".contentEquals(sb) -> " + "abc".contentEquals(sb));
// => append("d") 之后 "abc".contentEquals(sb) -> false
System.out.println("此时 \"abcd\".contentEquals(sb) -> " + "abcd".contentEquals(sb));
// => 此时 "abcd".contentEquals(sb) -> true
```
<!-- /doctest -->

**与 equals 对照**

<!-- doctest java/lang/String/Compare.java#ce-cs-vs-equals -->
```java
StringBuilder sb2 = new StringBuilder("abc");
System.out.println("\"abc\".contentEquals(sb) -> " + "abc".contentEquals(sb2));
// => "abc".contentEquals(sb) -> true
System.out.println("\"abc\".equals(sb) -> " + "abc".equals(sb2));
// => "abc".equals(sb) -> false
System.out.println("\"abc\".contentEquals(\"abc\") -> " + "abc".contentEquals("abc"));
// => "abc".contentEquals("abc") -> true
```
<!-- /doctest -->

**null 与空串**

<!-- doctest java/lang/String/Compare.java#ce-cs-null -->
```java
try {
    "abc".contentEquals((CharSequence) null);
} catch (NullPointerException e) {
    System.out.println("contentEquals((CharSequence) null) -> " + e.getClass().getSimpleName());
// => contentEquals((CharSequence) null) -> NullPointerException
}
System.out.println("\"abc\".contentEquals(\"\") -> " + "abc".contentEquals(""));
// => "abc".contentEquals("") -> false
System.out.println("\"\".contentEquals(\"\") -> " + "".contentEquals(""));
// => "".contentEquals("") -> true
```
<!-- /doctest -->

**与 StringBuffer 比较**

<!-- doctest java/lang/String/Compare.java#ce-sb-basic -->
```java
StringBuffer buf = new StringBuffer("abc");
System.out.println("\"abc\".contentEquals(buf) -> " + "abc".contentEquals(buf));
// => "abc".contentEquals(buf) -> true
buf.append("d");
System.out.println("append(\"d\") 之后 \"abc\" -> " + "abc".contentEquals(buf));
// => append("d") 之后 "abc" -> false
System.out.println("此时 \"abcd\" -> " + "abcd".contentEquals(buf));
// => 此时 "abcd" -> true
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.lang.String#contentEquals-CharSequence, java.lang.String#contentEquals-StringBuffer}}

## 参见

- {{Jref java.lang.String#equals}} —— 只接受 `String` 的相等比较
- {{Jref java.lang.String#contains}} —— 判断是否包含某个字符序列，不要求整串相同
- {{Jref java.lang.String#String-StringBuffer}} —— 构造器版本：`new String(buffer)` 复制一份内容快照
