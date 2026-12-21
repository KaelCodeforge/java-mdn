---
title: length()
compat: java.lang.CharSequence#length
---

# length()

```java
public abstract int length()
```

## 描述

返回本字符序列的长度，即序列中 16 位 `char` 的个数。

`length` 按 **UTF-16 代码单元**计数，而不是按字符数：一个 BMP 之外的字符（如 emoji）需要一对代理项表示，所以会占 2 个长度；下标 `0` 到 `length() - 1` 恰好是 {{Jref java.lang.CharSequence#charAt}} 的合法范围。

## 返回值

返回序列中 16 位 `char` 的个数，类型为 `int`。空序列返回 `0`。

## 示例

<!-- doctest java/lang/CharSequence/CharSequenceJob081.java#length-basic -->
```java
CharSequence lengthEmpty = "";
CharSequence lengthAscii = "hello";
CharSequence lengthChinese = "中文";
CharSequence lengthSurrogate = "\uD83D\uDE00";
System.out.println("空序列 length() -> " + lengthEmpty.length());
// => 空序列 length() -> 0
System.out.println("hello length() -> " + lengthAscii.length());
// => hello length() -> 5
System.out.println("中文字符串 length() -> " + lengthChinese.length());
// => 中文字符串 length() -> 2
System.out.println("😀 的 length() -> " + lengthSurrogate.length() + "（按 16 位 char 计数）");
// => 😀 的 length() -> 2（按 16 位 char 计数）
System.out.println("StringBuilder length() -> " + new StringBuilder("abcd").length());
// => StringBuilder length() -> 4
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.lang.CharSequence#length}}

## 参见

- {{Jref java.lang.CharSequence#charAt}} —— 下标上限是 `length() - 1`
- {{Jref java.lang.CharSequence#subSequence}} —— 结束下标的上限是 `length()`
- {{Jref java.lang.CharSequence#codePoints}} —— 按码点计数
- [`CharSequence`](../index.md) —— 这个接口的全部成员
