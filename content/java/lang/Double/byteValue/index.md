---
title: byteValue()
compat: java.lang.Double#byteValue
---

# byteValue()

```java
public byte byteValue()
```

## 描述

把该 `Double` 对象表示的 `double` 值经过**窄化基本类型转换**转成 `byte`。转换规则同 `(byte) value`：先把 `double` 向零舍入成整数，再取低 8 位。

因为多了一步 `int` 到 `byte` 的截断，小数部分被丢弃之后还会按 8 位补码回绕：`200.0` 转成 `byte` 是 `-56`；`NaN` 先转成 `int` 的 `0`，结果也是 `0`；正无穷先变成 `Integer.MAX_VALUE`，取低 8 位得到 `-1`。需要保留更大范围时用 `intValue()`、`longValue()` 或 `doubleValue()`。

## 返回值

返回该对象所表示的 `double` 值转换成的 `byte`（按窄化基本类型转换规则，可能丢失精度或回绕）。

## 示例

<!-- doctest java/lang/Double/DoubleJob31.java#byteValue-basic -->
```java
System.out.println("new Double(65.9).byteValue() = " + new Double(65.9).byteValue());
// => new Double(65.9).byteValue() = 65
System.out.println("new Double(-65.9).byteValue() = " + new Double(-65.9).byteValue());
// => new Double(-65.9).byteValue() = -65
System.out.println("new Double(200.0).byteValue() = " + new Double(200.0).byteValue());
// => new Double(200.0).byteValue() = -56
System.out.println("new Double(Double.NaN).byteValue() = " + new Double(Double.NaN).byteValue());
// => new Double(Double.NaN).byteValue() = 0
System.out.println("new Double(Double.POSITIVE_INFINITY).byteValue() = " + new Double(Double.POSITIVE_INFINITY).byteValue());
// => new Double(Double.POSITIVE_INFINITY).byteValue() = -1
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.lang.Double#byteValue}}

## 参见

- {{Jref java.lang.Double#intValue}}：转成 `int`
- {{Jref java.lang.Double#floatValue}}：转成 `float`
- {{Jref java.lang.Double#doubleValue}}：取回原始的 `double`
- [`Double`](../index.md) —— 这个类型的全部成员
