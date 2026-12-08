---
title: String.charAt()
compat: java.lang.String#charAt
---

# String.charAt()

`String` 的 **`charAt(int)`** 方法返回指定下标处的单个 `char`，下标从 0 开始，上限是 `length() - 1`。

## 语法

```java
public char charAt(int index)
```

### 参数

<dl class="api-list">
<dt><code>index</code></dt>
<dd>下标，从 0 开始，合法范围 <code>0</code> 到 <code>length() - 1</code>。</dd>
</dl>

### 返回值

该下标处的 UTF-16 代码单元，类型是 `char`（16 位无符号）。`index` 为负数或不小于 `length()` 时抛 `StringIndexOutOfBoundsException`。

## 描述

`charAt` 按**代码单元**取字符，返回 `char` 而不是 `String`，所以能直接和字符字面量比较，比如 `s.charAt(0) == 'h'`。它的边界和相邻方法的差别值得记一下：

| 情况 | `charAt` 的行为 |
|---|---|
| `index < 0` 或 `index >= length()` | 抛 `StringIndexOutOfBoundsException`，它是 `IndexOutOfBoundsException` 的子类 |
| 空串 `""` 上取任何下标 | 一定抛异常，因为没有合法下标 |
| BMP 之外的字符（emoji、部分生僻字） | 只能取到"半个字符"：高代理或低代理，单个 `char` 无法表示 |

最后一条是本方法最容易踩的坑。`"😀"` 的 `length()` 是 2，`charAt(0)` 和 `charAt(1)` 分别拿到代理对的两半，两个 `char` 拼起来才是完整的字符。要按"字符"访问，用 {{Jref java.lang.String#codePointAt}}，它会把代理对合并成一个码点。

另外两个常见混淆：{{Jref java.lang.String#indexOf-int}} 是"找字符，找不到返回 `-1`"，不抛异常；`substring(i, i + 1)` 得到的是 `String`，`charAt(i)` 得到的是 `char`，后者更轻量。

## 示例

### 取指定下标的字符

<!-- doctest java/lang/String/CharAccess.java#charAt-basic -->
```java
String s = "hello";
String zh = "中文";
System.out.println("s.charAt(0)   -> " + s.charAt(0));
// => s.charAt(0)   -> h
System.out.println("s.charAt(4)   -> " + s.charAt(4) + "（最后一个，下标 length() - 1）");
// => s.charAt(4)   -> o（最后一个，下标 length() - 1）
System.out.println("zh.charAt(1)  -> " + zh.charAt(1) + "，int 值 -> " + (int) zh.charAt(1));
// => zh.charAt(1)  -> 文，int 值 -> 25991
```
<!-- /doctest -->

### 代理对字符只能取到半个

<!-- doctest java/lang/String/CharAccess.java#charAt-surrogate -->
```java
String surro = "\uD83D\uDE00";
char hi = surro.charAt(0);
char lo = surro.charAt(1);
System.out.println("surro.length() -> " + surro.length());
// => surro.length() -> 2
System.out.println("charAt(0) -> " + (int) hi + " (U+" + Integer.toHexString(hi).toUpperCase() + ")，高代理");
// => charAt(0) -> 55357 (U+D83D)，高代理
System.out.println("charAt(1) -> " + (int) lo + " (U+" + Integer.toHexString(lo).toUpperCase() + ")，低代理");
// => charAt(1) -> 56832 (U+DE00)，低代理
System.out.println("两个 char 拼回来 -> " + new String(new char[] {hi, lo}));
// => 两个 char 拼回来 -> 😀
```
<!-- /doctest -->

### 越界抛 StringIndexOutOfBoundsException

<!-- doctest java/lang/String/CharAccess.java#charAt-out-of-bounds -->
```java
String str = "hello";
try {
    str.charAt(-1);
} catch (StringIndexOutOfBoundsException ex) {
    System.out.println("charAt(-1)        -> " + ex.getClass().getName());
// => charAt(-1)        -> java.lang.StringIndexOutOfBoundsException
    System.out.println("是 IndexOutOfBoundsException 子类 -> " + (ex instanceof IndexOutOfBoundsException));
// => 是 IndexOutOfBoundsException 子类 -> true
}
try {
    str.charAt(str.length());
} catch (IndexOutOfBoundsException ex) {
    System.out.println("charAt(length())  -> " + ex.getClass().getName());
// => charAt(length())  -> java.lang.StringIndexOutOfBoundsException
}
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.lang.String#charAt}}

## 参见

- {{Jref java.lang.String#codePointAt}} —— 按码点取字符，自动合并代理对
- {{Jref java.lang.String#length}} —— 下标的上限来自它
- {{Jref java.lang.String#toCharArray}} —— 一次取出全部 `char`
