---
title: ALTERNATE
compat: java.util.FormattableFlags#ALTERNATE
generated: true
---

# ALTERNATE

`FormattableFlags` 的 `ALTERNATE` 字段，类型 `int`，不可变，属于类本身。

```java
public static final int ALTERNATE
```

> 规范原文：Converts the output to upper case according to the rules of the locale given during creation of the formatter argument of the Formattable#formatTo formatTo() method. The output should be equivalent the following invocation of String#toUpperCase(java.util.Locale) &lt;pre&gt; out.toUpperCase() &lt;/pre&gt; This flag corresponds to 'S' (' u0053') in the format specifier

## 字段值

类型 `int`。标记为 `final`，赋值后不再改变。

## 示例

<!-- 示例待补 -->

这个成员还没有手写示例；签名、参数与规范原文已经能查清事实，示例等写它的时候补。

## 版本兼容性

{{Compat java.util.FormattableFlags#ALTERNATE}}

## 参见

- {{Jref java.util.FormattableFlags#LEFT_JUSTIFY}} —— 同类的字段，放在一起看更清楚
- {{Jref java.util.FormattableFlags#UPPERCASE}} —— 同类的字段，放在一起看更清楚
- [`FormattableFlags`](../index.md) —— 这个类型的全部成员