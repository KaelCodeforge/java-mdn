---
title: POSITIVE_INFINITY
compat: java.lang.Float#POSITIVE_INFINITY
---

# POSITIVE_INFINITY

```java
public static final float POSITIVE_INFINITY
```

## 描述

`Float.POSITIVE_INFINITY` 是 `float` 类型的**正无穷大**常量，数值上等于 `1.0f / 0.0f`，也等于 `Float.intBitsToFloat(0x7f800000)` 的结果。

浮点运算在正方向溢出时得到它，例如 `Float.MAX_VALUE * 2`。正无穷大于一切有限数和负无穷，`Float.POSITIVE_INFINITY == Float.MAX_VALUE * 2` 为 `true`；与负无穷相加得到 `NaN`；`Float.isInfinite(Float.POSITIVE_INFINITY)` 返回 `true`。

## 字段值

类型 `float`，`static final`，值为正无穷 `Infinity`，位模式为 `0x7f800000`。

## 示例

<!-- doctest java/lang/Float/FloatJob32.java#field-POSITIVE_INFINITY -->
```java
System.out.println("Float.POSITIVE_INFINITY = " + Float.POSITIVE_INFINITY);
// => Float.POSITIVE_INFINITY = Infinity
System.out.println("等于 1.0f / 0.0f: " + (Float.POSITIVE_INFINITY == 1.0f / 0.0f));
// => 等于 1.0f / 0.0f: true
System.out.println("等于 intBitsToFloat(0x7f800000): "
        + (Float.POSITIVE_INFINITY == Float.intBitsToFloat(0x7f800000)));
// => 等于 intBitsToFloat(0x7f800000): true
System.out.println("Float.MAX_VALUE * 2 = " + (Float.MAX_VALUE * 2));
// => Float.MAX_VALUE * 2 = Infinity
System.out.println("Float.isInfinite: " + Float.isInfinite(Float.POSITIVE_INFINITY));
// => Float.isInfinite: true
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.lang.Float#POSITIVE_INFINITY}}

## 参见

- {{Jref java.lang.Float#NEGATIVE_INFINITY}}：负无穷常量
- {{Jref java.lang.Float#NaN}}：非数常量
- {{Jref java.lang.Float#isInfinite-float}}：判断是否为无穷大
- {{Jref java.lang.Float#intBitsToFloat}}：按位模式还原浮点数
- [`Float`](../index.md) —— 这个类型的全部成员
