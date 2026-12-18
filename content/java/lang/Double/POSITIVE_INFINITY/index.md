---
title: POSITIVE_INFINITY
compat: java.lang.Double#POSITIVE_INFINITY
---

# POSITIVE_INFINITY

```java
public static final double POSITIVE_INFINITY
```

## 描述

`Double.POSITIVE_INFINITY` 是 `double` 类型的**正无穷大**常量，等于 `1.0 / 0.0`，也等于 `Double.longBitsToDouble(0x7ff0000000000000L)`。

当正数运算结果超出 `MAX_VALUE` 能表示的范围时（例如 `Double.MAX_VALUE * 2`），按 IEEE 754 规则溢出为正无穷。它比任何有限 `double` 都大；`Double.isInfinite(x)` 对它为 `true`，`Double.isNaN(x)` 为 `false`。注意 `0.0 / 0.0` 的结果不是无穷而是 `NaN`。

## 字段值

类型 `double`，`static final`，值为 `Infinity`（等价于 `1.0 / 0.0`，位模式 `0x7ff0000000000000L`）。

## 示例

<!-- doctest java/lang/Double/DoubleJob31.java#field-positive-infinity -->
```java
System.out.println("Double.POSITIVE_INFINITY = " + Double.POSITIVE_INFINITY);
// => Double.POSITIVE_INFINITY = Infinity
System.out.println("1.0 / 0.0 相等: " + (Double.POSITIVE_INFINITY == 1.0 / 0.0));
// => 1.0 / 0.0 相等: true
System.out.println("等于 longBitsToDouble(0x7ff0000000000000L): "
        + (Double.POSITIVE_INFINITY == Double.longBitsToDouble(0x7ff0000000000000L)));
// => 等于 longBitsToDouble(0x7ff0000000000000L): true
System.out.println("Double.MAX_VALUE * 2 = " + (Double.MAX_VALUE * 2));
// => Double.MAX_VALUE * 2 = Infinity
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.lang.Double#POSITIVE_INFINITY}}

## 参见

- {{Jref java.lang.Double#NEGATIVE_INFINITY}}：负无穷大
- {{Jref java.lang.Double#NaN}}：非数常量
- {{Jref java.lang.Double#MAX_VALUE}}：溢出前的最大有限值
- {{Jref java.lang.Double#isInfinite}}：判断无穷的静态方法
- [`Double`](../index.md) —— 这个类型的全部成员
