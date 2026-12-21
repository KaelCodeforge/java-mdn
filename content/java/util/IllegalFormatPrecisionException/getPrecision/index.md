---
title: getPrecision()
compat: java.util.IllegalFormatPrecisionException#getPrecision
---

# getPrecision()

```java
public int getPrecision()
```

## 描述

返回导致异常的精度值。

返回值就是构造异常时传入的精度值，类型为 `int`；由 `String.format` 抛出时，它是格式说明符里 `'.'` 后面的那个数字，例如 `"%.2d"` 得到 `2`。

## 返回值

返回 `int`（基本类型，不是 `String`）；该值就是构造时保存的精度，构造器不做校验，所以也可能是 `0` 或负数。不存在 `null`，也不涉及返回原对象身份的问题。

## 示例

<!-- doctest java/util/IllegalFormatPrecisionException/IllegalFormatPrecisionBasics.java#getPrecision -->
```java
System.out.println("new(0).getPrecision(): " + new IllegalFormatPrecisionException(0).getPrecision());
// => new(0).getPrecision(): 0
System.out.println("new(12).getPrecision(): " + new IllegalFormatPrecisionException(12).getPrecision());
// => new(12).getPrecision(): 12
try {
    String.format("%.2c", 'c');
} catch (IllegalFormatPrecisionException ex) {
    System.out.println("真实异常的 getPrecision(): " + ex.getPrecision());
// => 真实异常的 getPrecision(): 2
}
```
<!-- /doctest -->

直接构造时原样返回传入的 `int`；真实异常中，`%.2c` 的 `getPrecision()` 返回 `2`。

## 版本兼容性

{{Compat java.util.IllegalFormatPrecisionException#getPrecision}}

## 参见

- {{Jref java.util.IllegalFormatPrecisionException#IllegalFormatPrecisionException}} —— 精度值的来源
- {{Jref java.util.IllegalFormatPrecisionException#getMessage}} —— 精度值在诊断消息中的呈现
- [`IllegalFormatPrecisionException`](../index.md) —— 这个类型的全部成员
