---
title: getMessage()
compat: java.util.UnknownFormatConversionException#getMessage
---

# getMessage()

```java
public String getMessage()
```

## 描述

返回此异常（`Throwable` 实例）的详细消息字符串。按照 `Throwable.getMessage` 的一般约定，详细消息字符串可能为 `null`；在本类中它总是非 `null`，把未知转换符放进 `Conversion = '<转换符>'` 格式的诊断文本。

实现为 `String.format("Conversion = '%s'", s)`，其中 `s` 是构造时传入的转换符。例如转换符 `q` 得到 `Conversion = 'q'`，转换符 `%` 得到 `Conversion = '%'`，日期时间后缀非法的 `tq` 得到 `Conversion = 'tq'`。每次调用都会重新格式化出一个新字符串。

## 返回值

返回类型为 `String`，非 `null`，格式固定为 `Conversion = '<转换符>'`，转换符原样嵌在单引号之间，不做转义。

## 示例

<!-- doctest java/util/UnknownFormatConversionException/UnknownFormatConversionBasics.java#getMessage -->
```java
System.out.println("new(\"q\").getMessage(): " + new UnknownFormatConversionException("q").getMessage());
// => new("q").getMessage(): Conversion = 'q'
System.out.println("new(\"%\").getMessage(): " + new UnknownFormatConversionException("%").getMessage());
// => new("%").getMessage(): Conversion = '%'
System.out.println("消息格式固定为 Conversion = '<转换符>': " + new UnknownFormatConversionException("q").getMessage().equals("Conversion = 'q'"));
// => 消息格式固定为 Conversion = '<转换符>': true
try {
    String.format("%tq", new java.util.Date(0));
} catch (UnknownFormatConversionException ex) {
    System.out.println("日期时间后缀非法时的 getMessage(): " + ex.getMessage());
// => 日期时间后缀非法时的 getMessage(): Conversion = 'tq'
}
```
<!-- /doctest -->

不同转换符都套用同一个模板；被 `String.format("%tq", ...)` 抛出时，消息中的转换符是两个字符的 `tq`。

## 版本兼容性

{{Compat java.util.UnknownFormatConversionException#getMessage}}

## 参见

- {{Jref java.util.UnknownFormatConversionException#getConversion}} —— 消息里的转换符来源
- {{Jref java.util.UnknownFormatConversionException#UnknownFormatConversionException}} —— 构造时传入转换符
- [`UnknownFormatConversionException`](../index.md) —— 这个类型的全部成员
