---
title: getMessage()
compat: java.util.FormatFlagsConversionMismatchException#getMessage
---

# getMessage()

```java
public String getMessage()
```

## 描述

返回此异常的详细消息：把不兼容的转换符与标志按固定格式拼成一句可读文本。

实现为 `"Conversion = " + c + ", Flags = " + f`，其中 `c` 是转换符，`f` 是标志字符串。例如标志 `+` 配转换符 `s` 时消息为 `Conversion = s, Flags = +`。

官方 javadoc 中该方法沿用了 `Throwable.getMessage()` 的说明：返回此 throwable 的详细消息字符串；其 `@return` 写作「此 `Throwable` 实例的详细消息字符串（可能为 `null`）」。`FormatFlagsConversionMismatchException` 重写了该方法并总是返回上面格式的字符串，所以对本类实例而言返回值不会为 `null`。

## 返回值

返回非 `null` 的 `String`，格式固定为 `Conversion = <转换符>, Flags = <标志>`；每次调用都会重新拼接一个字符串。由于标志可以是一个空格 `" "`，消息末尾可能带有空白字符。与 `Throwable.getMessage()` 一致，它只做展示，不包含堆栈信息。

## 示例

<!-- doctest java/util/FormatFlagsConversionMismatchException/FormatFlagsBasics.java#getMessage -->
```java
FormatFlagsConversionMismatchException msgEx = new FormatFlagsConversionMismatchException("#", 'd');
System.out.println("getMessage(): " + msgEx.getMessage());
// => getMessage(): Conversion = d, Flags = #
System.out.println("格式固定为 Conversion = <转换符>, Flags = <标志>: " + msgEx.getMessage().equals("Conversion = d, Flags = #"));
// => 格式固定为 Conversion = <转换符>, Flags = <标志>: true
FormatFlagsConversionMismatchException msgSpace = new FormatFlagsConversionMismatchException(" ", 'x');
System.out.println("空格标志的消息: [" + msgSpace.getMessage() + "]");
// => 空格标志的消息: [Conversion = x, Flags =  ]
try {
    String.format("%+s", "abc");
} catch (FormatFlagsConversionMismatchException ex) {
    System.out.println("抛出时的 getMessage(): " + ex.getMessage());
// => 抛出时的 getMessage(): Conversion = s, Flags = +
}
```
<!-- /doctest -->

`#` 配 `d` 的消息为 `Conversion = d, Flags = #`；标志是单个空格时，消息以 `Flags =  ` 结尾（等号后一个空格加上标志本身的空格），放在方括号里能看清末尾空白。

## 版本兼容性

{{Compat java.util.FormatFlagsConversionMismatchException#getMessage}}

## 参见

- {{Jref java.util.FormatFlagsConversionMismatchException#getConversion}} —— 消息里的转换符来源
- {{Jref java.util.FormatFlagsConversionMismatchException#getFlags}} —— 消息里的标志来源
- [`FormatFlagsConversionMismatchException`](../index.md) —— 这个类型的全部成员
