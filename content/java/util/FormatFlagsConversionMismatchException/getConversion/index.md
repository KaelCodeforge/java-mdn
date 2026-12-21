---
title: getConversion()
compat: java.util.FormatFlagsConversionMismatchException#getConversion
---

# getConversion()

```java
public char getConversion()
```

## 描述

返回与标志不兼容的转换符。

返回值是构造异常时传入的转换符字符，对应格式说明符末尾表示转换类型的那个字符，例如 `'s'`、`'d'`、`'x'`。

## 返回值

返回 `char`（基本类型，不是 `String`）。它是构造时给定的转换符，不存在 `null`，也不涉及返回原对象身份的问题。

## 示例

<!-- doctest java/util/FormatFlagsConversionMismatchException/FormatFlagsBasics.java#getConversion -->
```java
System.out.println("new('+', 's').getConversion(): " + new FormatFlagsConversionMismatchException("+", 's').getConversion());
// => new('+', 's').getConversion(): s
System.out.println("new('#', 'd').getConversion(): " + new FormatFlagsConversionMismatchException("#", 'd').getConversion());
// => new('#', 'd').getConversion(): d
System.out.println("new(' ', 'x').getConversion(): " + new FormatFlagsConversionMismatchException(" ", 'x').getConversion());
// => new(' ', 'x').getConversion(): x
try {
    String.format("%#d", 42);
} catch (FormatFlagsConversionMismatchException ex) {
    System.out.println("真实异常的 getConversion(): " + ex.getConversion());
// => 真实异常的 getConversion(): d
}
```
<!-- /doctest -->

三种构造参数下都原样返回传入的转换符；`String.format("%#d", 42)` 抛出的真实异常返回 `d`。

## 版本兼容性

{{Compat java.util.FormatFlagsConversionMismatchException#getConversion}}

## 参见

- {{Jref java.util.FormatFlagsConversionMismatchException#getFlags}} —— 与之不兼容的标志字符串
- {{Jref java.util.FormatFlagsConversionMismatchException#getMessage}} —— 转换符在诊断消息中的位置
- [`FormatFlagsConversionMismatchException`](../index.md) —— 这个类型的全部成员
