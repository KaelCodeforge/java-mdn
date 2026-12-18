---
title: MAX_EXPONENT
compat: java.lang.Float#MAX_EXPONENT
---

# MAX_EXPONENT

```java
public static final int MAX_EXPONENT
```

## 描述

`Float.MAX_EXPONENT` 是有限 `float` 值能具有的**最大二进制指数**，值为 `127`，等于 `Math.getExponent(Float.MAX_VALUE)`。它描述的是规格化单精度浮点数指数位的上限，而不是最大数值本身。

`float` 的 32 位按 IEEE 754 划分：1 位符号、8 位指数（偏置 127）、23 位尾数。`MAX_EXPONENT` 是去掉偏置后的最大指数，即 `Float.MAX_VALUE = (2 - 2^-23) · 2^127` 中的 `127`。

## 字段值

类型 `int`，`static final`，值为 `127`。

## 示例

<!-- doctest java/lang/Float/FloatJob32.java#field-MAX_EXPONENT -->
```java
System.out.println("Float.MAX_EXPONENT = " + Float.MAX_EXPONENT);
// => Float.MAX_EXPONENT = 127
System.out.println("Math.getExponent(Float.MAX_VALUE) = " + Math.getExponent(Float.MAX_VALUE));
// => Math.getExponent(Float.MAX_VALUE) = 127
System.out.println("两者相等: " + (Float.MAX_EXPONENT == Math.getExponent(Float.MAX_VALUE)));
// => 两者相等: true
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.lang.Float#MAX_EXPONENT}}

## 参见

- {{Jref java.lang.Float#MIN_EXPONENT}}：规格化数的最小指数
- {{Jref java.lang.Float#MAX_VALUE}}：最大指数对应的最大有限值
- {{Jref java.lang.Math#getExponent}}：求任意浮点数的指数
- [`Float`](../index.md) —— 这个类型的全部成员
