---
title: getConversion()
compat: java.util.UnknownFormatConversionException#getConversion
---

# getConversion()

```java
public String getConversion()
```

## 描述

返回引发本次异常的未知转换符。

返回值就是构造时传入的转换符字符串。由 `String.format` 抛出时，它是格式说明符中不被识别的那个字符；`%5` 这种缺参数的说明符会把 `5` 当作转换符报错，非法日期时间后缀 `%tq` 则报告 `tq`。

## 返回值

返回类型为 `String`，非 `null`。返回的是构造时传入的同一个字符串引用，不会被复制或改写。

## 示例

<!-- doctest java/util/UnknownFormatConversionException/UnknownFormatConversionBasics.java#getConversion -->
```java
String convText = new String("%");
UnknownFormatConversionException convEx = new UnknownFormatConversionException(convText);
System.out.println("getConversion(): " + convEx.getConversion());
// => getConversion(): %
System.out.println("返回构造时传入的同一个字符串引用: " + (convEx.getConversion() == convText));
// => 返回构造时传入的同一个字符串引用: true
try {
    String.format("%q", "x");
} catch (UnknownFormatConversionException ex) {
    System.out.println("真实异常的 getConversion(): " + ex.getConversion());
// => 真实异常的 getConversion(): q
}
```
<!-- /doctest -->

直接构造时 `getConversion()` 原样返回传入的同一个字符串引用；`String.format("%q", "x")` 抛出的异常中，`getConversion()` 返回 `q`。

## 版本兼容性

{{Compat java.util.UnknownFormatConversionException#getConversion}}

## 参见

- {{Jref java.util.UnknownFormatConversionException#getMessage}} —— 消息中展示的转换符来源
- {{Jref java.util.UnknownFormatConversionException#UnknownFormatConversionException}} —— 构造时传入转换符
- [`UnknownFormatConversionException`](../index.md) —— 这个类型的全部成员
