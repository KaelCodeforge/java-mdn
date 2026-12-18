---
title: toString()
compat: java.lang.CharSequence#toString
---

# toString()

```java
public abstract String toString()
```

## 描述

返回一个 `String`，包含本序列中的字符，顺序与本序列相同。接口要求实现重写 `toString` 以保证返回内容与序列一致，但不保证对象身份。

## 返回值

返回 `String`，其中字符与本序列完全一致，字符串长度等于本序列的 `length()`。

是否返回原对象取决于实现：对 `String` 调用 `toString()` 直接返回 `this`（`s.toString() == s` 为 `true`）；`StringBuilder` 等可变实现每次调用通常构造一个新的 `String` 对象。

## 示例

<!-- doctest java/lang/CharSequence/CharSequenceJob081.java#toString-basic -->
```java
String toStringOriginal = "abc";
CharSequence toStringAsString = toStringOriginal;
System.out.println("String.toString() -> " + toStringAsString.toString());
// => String.toString() -> abc
System.out.println("String 上返回的是原对象 -> " + (toStringAsString.toString() == toStringOriginal));
// => String 上返回的是原对象 -> true
CharSequence toStringAsBuilder = new StringBuilder("abc");
String toStringText = toStringAsBuilder.toString();
System.out.println("StringBuilder.toString() -> " + toStringText + "，类型 -> " + toStringText.getClass().getSimpleName());
// => StringBuilder.toString() -> abc，类型 -> String
System.out.println("StringBuilder 每次返回新字符串 -> " + (toStringAsBuilder.toString() != toStringAsBuilder.toString()));
// => StringBuilder 每次返回新字符串 -> true
System.out.println("内容相等 -> " + toStringText.equals(toStringOriginal));
// => 内容相等 -> true
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.lang.CharSequence#toString}}

## 参见

- {{Jref java.lang.CharSequence#subSequence}} —— 取出一段子序列
- {{Jref java.lang.CharSequence#chars}} —— 以 `int` 流访问字符
- [`CharSequence`](../index.md) —— 这个接口的全部成员
