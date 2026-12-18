---
title: copyValueOf()
compat: java.lang.String#copyValueOf
---

# copyValueOf()

```java
public static String copyValueOf(char[] data)
public static String copyValueOf(char[] data, int offset, int count)
```

## 描述

`String` 的 **`copyValueOf()`** 有两个重载，都用字符数组（或数组中的一段）构造字符串。它和 `valueOf(char[])`、`valueOf(char[], int, int)` 是同一份行为，名字是历史遗留，至今没有废弃标记。

新代码直接写 {{Jref java.lang.String#valueOf-char}}；这一页说明两个名字为什么都在，以及 `copy` 到底指什么。

**和 valueOf 是同一份行为**

这两个方法的实现就是转发给构造器：

```java
public static String copyValueOf(char[] data) {
    return new String(data);
}

public static String copyValueOf(char[] data, int offset, int count) {
    return new String(data, offset, count);
}
```

所以 `copyValueOf(data, 1, 3)` 与 `valueOf(data, 1, 3)` 内容逐字符相同、异常条件也相同。方法没有 `@Deprecated`，两个名字都能放心用。

**名字里的 copy 不构成区别**

`valueOf(char[])` 同样复制数组，不存在「一个拷贝、一个不拷贝」的版本。`copy` 强调的是**拷贝语义**：返回值和数组不共享内存，调用之后改数组不影响结果。这一点两者一致，选哪个只看可读性。

- 新代码写 `valueOf`：字短，也不会让人误会存在非拷贝版本。
- 见到别人的代码写 `copyValueOf` 不必改造，行为一致，可以混用。
- 它还在的唯一理由是向后兼容：删掉会破坏已有字节码。

### 从字符数组构造

**String.copyValueOf(char[])**

<span id="copyValueOf-char"></span>

```java
public static String copyValueOf(char[] data)
```

整个数组拷贝成字符串，长度等于 `data.length`。三个等价写法：`copyValueOf(data)`、`valueOf(data)`、`new String(data)`。

**String.copyValueOf(char[], int, int)**

<span id="copyValueOf-char-int-int"></span>

```java
public static String copyValueOf(char[] data, int offset, int count)
```

取数组的一段，`count` 是长度。和 `substring(begin, end)` 的「起点 + 终点」相反，写惯了 `substring` 容易多拿一个字符——而且只要不越界就不会报错。

## 参数

<dl class="api-list">
<dt><code>data</code></dt>
<dd>字符数组，不能为 <code>null</code>，空数组合法。</dd>
<dt><code>offset</code></dt>
<dd>起点下标（含），从 0 开始，不能为负。</dd>
<dt><code>count</code></dt>
<dd><strong>长度</strong>，不是结束下标；区间是 <code>[offset, offset + count)</code>。</dd>
</dl>

## 返回值

返回新字符串（类型 `String`），内容等于字符数组（或指定区间 `[offset, offset + count)`）的字符；空数组返回 `""`，`count` 为 0 时返回空串而不是 `null`。返回值与传入数组不共享内存。两个重载的行为分别与 `valueOf(char[])`、`valueOf(char[], int, int)` 完全一致。

## 异常

| 情况 | 抛出的异常 |
|---|---|
| `data` 为 `null` | `NullPointerException` |
| `offset < 0`、`count < 0` 或 `offset + count > data.length` | `StringIndexOutOfBoundsException`（`IndexOutOfBoundsException` 的子类） |

## 示例

**String.copyValueOf(char[])**

<!-- doctest java/lang/String/StaticFactory.java#copyValueOf-basic -->
```java
char[] data4 = "hello".toCharArray();
String copied = String.copyValueOf(data4);
data4[0] = 'Y';
System.out.println("copyValueOf(data) -> " + copied);
// => copyValueOf(data) -> hello
System.out.println("改数组后          -> " + copied);
// => 改数组后          -> hello
System.out.println("与 valueOf 等价   -> " + copied.equals(String.valueOf("hello".toCharArray())));
// => 与 valueOf 等价   -> true
```
<!-- /doctest -->

**String.copyValueOf(char[], int, int)**

<!-- doctest java/lang/String/StaticFactory.java#copyValueOf-range -->
```java
char[] data5 = "hello".toCharArray();
System.out.println("copyValueOf(data,1,3) -> " + String.copyValueOf(data5, 1, 3));
// => copyValueOf(data,1,3) -> ell
System.out.println("valueOf(data,1,3)     -> " + String.valueOf(data5, 1, 3));
// => valueOf(data,1,3)     -> ell
try {
    String.copyValueOf(data5, 0, 6);
} catch (StringIndexOutOfBoundsException e) {
    System.out.println("count 越界 -> StringIndexOutOfBoundsException");
// => count 越界 -> StringIndexOutOfBoundsException
}
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.lang.String#copyValueOf-char, java.lang.String#copyValueOf-char-int-int}}

## 参见

- {{Jref java.lang.String#valueOf-char}} —— 完全等价的现行写法
- {{Jref java.lang.String#valueOf-char-int-int}} —— 取数组一段的现行写法
- {{Jref java.lang.String#String-char-int-int}} —— 构造器写法 `new String(char[], int, int)`
