---
title: contentEquals()
compat: java.lang.String#contentEquals
---

# contentEquals()

`String` 的 **`contentEquals()`** 方法把本字符串与另一个字符序列（`String`、`StringBuilder`、`StringBuffer`、任何 `CharSequence`）的**内容**逐字符比较，返回是否完全相同，共有两个重载。

```java
public boolean contentEquals(CharSequence string)
public boolean contentEquals(StringBuffer string)
```

## 返回值

`boolean`：内容完全相同为 `true`。`string` 为 `null` 抛 `NullPointerException`（不论声明成 `String` 还是 `StringBuilder`，参数为 null 都直接崩）。

`equals` 只能比 `String`：`"abc".equals(stringBuilder)` 永远是 `false`，因为参数不是 `String`。`contentEquals` 补的正是这个缺口——它只看字符内容，不看对方是什么类。

两个重载共有的行为：

- 长度相同且每个 `char` 都相同返回 `true`，否则 `false`。参数是可变对象时，结果反映的是**调用那一刻**的内容。
- 传 `null` 抛 `NullPointerException`，两个重载都一样。
- 比较单位是 UTF-16 `char`，与 `equals` 一致：不做归一化，`"é"`（单码点）与 `"é"`（`e` + 组合音标）不相等，emoji 按两个 `char` 比。

`String.contentEquals(StringBuffer)` 的实现就是一行 `return contentEquals((CharSequence) sb);`——加不加锁其实按**实参类型**分路，而不是按重载分路：

| 实参类型 | 做法 | 是否加锁 |
|---|---|---|
| `String` | 直接委托 `equals` | 不需要 |
| `StringBuffer` | `synchronized (cs)` 后比内部的 `char[]` | 是，锁住该 buffer |
| `StringBuilder` | 直接比内部的 `char[]` | 否 |
| 其他 `CharSequence` | 先比 `length()`，再逐个 `charAt` | 否 |

所以无论调哪个重载，`StringBuilder` 都不加锁；多线程共享 `StringBuilder` 本身就是错的，需要一致快照时自己加锁或先 `toString()`。

**String.contentEquals(CharSequence)**

<span id="contentEquals-CharSequence"></span>

```java
public boolean contentEquals(CharSequence string)
```

接受任意 `CharSequence` 实现，是最通用的版本。`StringBuilder`、`CharBuffer` 等都走它；如上表所示，这条路径不对 `StringBuilder` 加锁——如果别的线程正在改这个对象，逐字符读可能读到「一半旧一半新」的混合状态，比较结果没有意义。

## 示例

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

**String.contentEquals(StringBuffer)**

<span id="contentEquals-StringBuffer"></span>

```java
public boolean contentEquals(StringBuffer string)
```

专为 `StringBuffer` 保留的重载。`StringBuffer` 同时也是 `CharSequence`，两个重载都会对它同步读取、拿到一致的内容快照；把参数声明成具体类型，意义在重载解析和表达意图——也避免在 API 里传 `null` 时纠结选哪个重载（两个都会抛 `NullPointerException`）。

同步的细节：

- 读取过程在 `string` 上加锁，期间其他线程对这个 buffer 的 `append` / `insert` / `setLength` 会等待，不会出现「前半段旧、后半段新」的撕裂状态。
- 反过来，如果这个 buffer 是热点共享对象，比较也会短暂阻塞其他写线程。
- 锁只覆盖比较过程。`contentEquals` 返回之后，`string` 完全可能已经被改掉——需要「比较 + 后续操作」整体一致的话，锁要自己在外面加。

与先 `string.toString()` 再 `equals` 的区别：`toString()` 会复制一份字符数组（多一次 O(n) 的内存分配），`contentEquals` 直接读 `StringBuffer` 内部的字符数组，不复制。要拿「当时的快照」留着以后用，仍然得 `toString()`。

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

<!-- doctest java/lang/String/Compare.java#ce-sb-sync -->
```java
StringBuffer shared = new StringBuffer("abc");
Thread writer = new Thread(() -> shared.append("d"));
writer.start();
try {
    writer.join();
} catch (InterruptedException e) {
    Thread.currentThread().interrupt();
}
System.out.println("子线程 append 之后的 buffer -> " + shared);
// => 子线程 append 之后的 buffer -> abcd
System.out.println("\"abcd\".contentEquals(buf) -> " + "abcd".contentEquals(shared));
// => "abcd".contentEquals(buf) -> true
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.lang.String#contentEquals-CharSequence, java.lang.String#contentEquals-StringBuffer}}

## 参见

- {{Jref java.lang.String#equals}} —— 只接受 `String` 的相等比较
- {{Jref java.lang.String#contains}} —— 判断是否包含某个字符序列，不要求整串相同
- {{Jref java.lang.String#String-StringBuffer}} —— 构造器版本：`new String(buffer)` 复制一份内容快照
