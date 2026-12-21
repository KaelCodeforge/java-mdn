---
title: getMessage()
compat: java.util.IllegalFormatPrecisionException#getMessage
---

# getMessage()

```java
public String getMessage()
```

## 描述

返回此异常的详细消息字符串——即不合法精度值的十进制字符串。这是对 `Throwable` 详细消息约定的实现：返回此 `Throwable` 实例的详细消息字符串。

实现等价于 `Integer.toString(p)`，其中 `p` 是构造时传入并由 `getPrecision()` 返回的精度值。

## 返回值

返回非 `null` 的 `String`，内容就是精度值的十进制表示（与 `Integer.toString(getPrecision())` 相同），负数带前导 `-`。每次调用都会重新生成消息字符串；它只用于展示，不包含堆栈信息。

## 示例

<!-- doctest java/util/IllegalFormatPrecisionException/IllegalFormatPrecisionBasics.java#getMessage -->
```java
System.out.println(new IllegalFormatPrecisionException(5).getMessage());
// => 5
System.out.println("消息就是十进制的精度值: " + new IllegalFormatPrecisionException(12).getMessage().equals("12"));
// => 消息就是十进制的精度值: true
try {
    String.format("%.2d", 1);
} catch (IllegalFormatPrecisionException ex) {
    System.out.println("抛出时的 getMessage(): " + ex.getMessage());
// => 抛出时的 getMessage(): 2
}
```
<!-- /doctest -->

直接构造与由 `String.format` 抛出时，消息都只是精度数字本身，例如 `5`、`2`。

## 版本兼容性

{{Compat java.util.IllegalFormatPrecisionException#getMessage}}

## 参见

- {{Jref java.util.IllegalFormatPrecisionException#getPrecision}} —— 消息里的精度值来源
- {{Jref java.util.IllegalFormatPrecisionException#IllegalFormatPrecisionException}} —— 构造异常并保存精度值
- [`IllegalFormatPrecisionException`](../index.md) —— 这个类型的全部成员
