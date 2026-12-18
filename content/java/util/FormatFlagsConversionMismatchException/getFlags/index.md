---
title: getFlags()
compat: java.util.FormatFlagsConversionMismatchException#getFlags
---

# getFlags()

```java
public String getFlags()
```

## 描述

返回导致这次异常的、与转换符不兼容的标志字符串。

返回值就是构造异常时传入的那个标志字符串，例如 `"+"`、`"#"`、`"0"`、`","` 或空格 `" "`。异常由格式化器抛出时，它对应格式说明符里 `%` 与转换符之间出现的那个引发冲突的标志。

## 返回值

返回类型为 `String`，非 `null`（构造器不接受 `null`）。返回的是构造时传入的同一个字符串引用，不会被复制或改写；值是单个标志字符组成的字符串，可能是一个空格。

## 示例

<!-- doctest java/util/FormatFlagsConversionMismatchException/FormatFlagsBasics.java#getFlags -->
```java
String flagText = new String("+");
FormatFlagsConversionMismatchException flagsEx = new FormatFlagsConversionMismatchException(flagText, 's');
System.out.println("getFlags(): [" + flagsEx.getFlags() + "]");
// => getFlags(): [+]
System.out.println("返回构造时传入的同一个字符串引用: " + (flagsEx.getFlags() == flagText));
// => 返回构造时传入的同一个字符串引用: true
try {
    String.format("%0s", "abc");
} catch (FormatFlagsConversionMismatchException ex) {
    System.out.println("真实异常的 getFlags: [" + ex.getFlags() + "]，getMessage: " + ex.getMessage());
// => 真实异常的 getFlags: [0]，getMessage: Conversion = s, Flags = 0
}
```
<!-- /doctest -->

构造时传入一个新建的 `"+"` 字符串，`getFlags()` 返回的是同一个引用；由 `String.format("%0s", "abc")` 抛出的异常中，`getFlags()` 返回 `0`，与消息里的 `Flags = 0` 一致。

## 版本兼容性

{{Compat java.util.FormatFlagsConversionMismatchException#getFlags}}

## 参见

- {{Jref java.util.FormatFlagsConversionMismatchException#getConversion}} —— 与之不兼容的转换符
- {{Jref java.util.FormatFlagsConversionMismatchException#getMessage}} —— 标志在诊断消息中的位置
- [`FormatFlagsConversionMismatchException`](../index.md) —— 这个类型的全部成员
