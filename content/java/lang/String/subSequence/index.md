---
title: subSequence()
compat: java.lang.String#subSequence
---

# subSequence()

```java
public CharSequence subSequence(int beginIndex, int endIndex)
```

## 描述

`String` 的 **`subSequence(int beginIndex, int endIndex)`** 方法返回 `[beginIndex, endIndex)` 这一段字符序列。参数含义与 {{Jref java.lang.String#substring-int-int}} 完全一样，区别只在**返回类型**：声明为 `CharSequence`。

对 `String` 来说，返回的就是 `substring(beginIndex, endIndex)` 的结果：实际对象仍然是 `String`，`getClass().getName()` 是 `java.lang.String`，内容、`equals`、`==` 行为都和 `substring` 一致。

`subSequence` 不是 `String` 自己的设计，而是 `CharSequence` 接口声明的方法。`String`、`StringBuilder`、`StringBuffer`、`CharBuffer` 都实现它，签名统一是 `CharSequence subSequence(int, int)`。所以这个方法的价值在于**多态**：

- 你写的方法只依赖 `CharSequence` 时，调用方传 `String`、`StringBuilder` 都能用，内部用 `subSequence` 取片段不用强转。
- 拿到返回的 `CharSequence` 后只能用接口上的东西：`length()`、`charAt()`、`toString()`、`subSequence()`。想要 `String` 特有方法（`startsWith`、`split`……）就得先 `toString()`。

`String` 的实现只有一行 `return this.substring(beginIndex, endIndex);`，所以两件事和 `substring` 一模一样：越界抛 `StringIndexOutOfBoundsException`；整段区间返回原对象本身。

一个常见误解是"`subSequence` 会返回某个轻量视图"。不会，`String` 上它就是 `substring`，同样会复制字符数组。传 `StringBuilder` 时才可能有别的实现语义。

选择建议：类型是 `String` 就用 `substring`（返回类型更具体，省得再 `toString()`）；写通用代码、参数是 `CharSequence` 时才用 `subSequence`。

## 参数

<dl class="api-list">
<dt><code>beginIndex</code></dt>
<dd>起始下标，包含在内，不能为负。</dd>
<dt><code>endIndex</code></dt>
<dd>结束下标，不包含，最大等于 <code>length()</code>。</dd>
</dl>

## 返回值

区间 `[beginIndex, endIndex)` 的字符序列，声明类型为 `CharSequence`，实际对象是 `String`（即 `substring(beginIndex, endIndex)` 的结果，内容、`equals`、`==` 行为都和 `substring` 一致）；整段区间时返回原字符串对象本身。

## 示例

**返回的就是 String**

<!-- doctest java/lang/String/SliceReplace.java#subsequence-basic -->
```java
String w = "hello";
CharSequence cs = w.subSequence(1, 3);
System.out.println("cs -> " + cs);
// => cs -> el
System.out.println("cs.getClass().getName() -> " + cs.getClass().getName());
// => cs.getClass().getName() -> java.lang.String
System.out.println("cs.equals(w.substring(1, 3)) -> " + cs.equals(w.substring(1, 3)));
// => cs.equals(w.substring(1, 3)) -> true
System.out.println("w.subSequence(0, 5) == w -> " + (w.subSequence(0, 5) == w));
// => w.subSequence(0, 5) == w -> true
```
<!-- /doctest -->

**按 CharSequence 使用**

<!-- doctest java/lang/String/SliceReplace.java#subsequence-bounds -->
```java
String y = "hello";
CharSequence sub = y.subSequence(1, 3);
System.out.println("sub.length() -> " + sub.length());
// => sub.length() -> 2
System.out.println("sub.charAt(0) -> " + sub.charAt(0));
// => sub.charAt(0) -> e
try {
    y.subSequence(1, 9);
} catch (StringIndexOutOfBoundsException e) {
    System.out.println("subSequence(1, 9) -> " + e.getClass().getSimpleName());
// => subSequence(1, 9) -> StringIndexOutOfBoundsException
}
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.lang.String#subSequence}}

## 参见

- {{Jref java.lang.String#substring-int-int}} —— 同参数，返回类型是 `String`
- {{Jref java.lang.String#substring-int}} —— 只给起点
- {{Jref java.lang.String#charAt}} —— `CharSequence` 上也有的取字符方法
