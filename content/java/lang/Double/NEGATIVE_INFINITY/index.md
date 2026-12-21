---
title: NEGATIVE_INFINITY
compat: java.lang.Double#NEGATIVE_INFINITY
---

# NEGATIVE_INFINITY

```java
public static final double NEGATIVE_INFINITY
```

## 描述

`Double.NEGATIVE_INFINITY` 是 `double` 类型的**负无穷大**常量，等于 `-1.0 / 0.0`，也等于 `Double.longBitsToDouble(0xfff0000000000000L)`。

当运算结果的绝对值大到超出 `MAX_VALUE` 能表示的范围时（例如一个很大负数继续翻倍），IEEE 754 规定结果是负无穷。负无穷参与运算时：加上有限数仍是负无穷，`Double.isInfinite(x)` 为 `true`，`Double.isNaN(x)` 为 `false`，与任何有限数比较都小于它们。判断一个值是否为无穷用 `Double.isInfinite`，不要用 `==` 写一串特判。

## 字段值

类型 `double`，`static final`，值为 `-Infinity`（等价于 `-1.0 / 0.0`，位模式 `0xfff0000000000000L`）。

## 示例

<!-- doctest java/lang/Double/DoubleJob31.java#field-negative-infinity -->
```java
System.out.println("Double.NEGATIVE_INFINITY = " + Double.NEGATIVE_INFINITY);
// => Double.NEGATIVE_INFINITY = -Infinity
System.out.println("-1.0 / 0.0 相等: " + (Double.NEGATIVE_INFINITY == -1.0 / 0.0));
// => -1.0 / 0.0 相等: true
System.out.println("等于 longBitsToDouble(0xfff0000000000000L): "
        + (Double.NEGATIVE_INFINITY == Double.longBitsToDouble(0xfff0000000000000L)));
// => 等于 longBitsToDouble(0xfff0000000000000L): true
System.out.println("Double.isInfinite: " + Double.isInfinite(Double.NEGATIVE_INFINITY));
// => Double.isInfinite: true
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.lang.Double#NEGATIVE_INFINITY}}

## 参见

- {{Jref java.lang.Double#POSITIVE_INFINITY}}：正无穷大
- {{Jref java.lang.Double#NaN}}：非数常量
- {{Jref java.lang.Double#isInfinite}}：判断无穷的静态方法
- [`Double`](../index.md) —— 这个类型的全部成员
