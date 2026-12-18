---
title: NEGATIVE_INFINITY
compat: java.lang.Float#NEGATIVE_INFINITY
---

# NEGATIVE_INFINITY

```java
public static final float NEGATIVE_INFINITY
```

## 描述

`Float.NEGATIVE_INFINITY` 是 `float` 类型的**负无穷大**常量，数值上等于 `-1.0f / 0.0f`，也等于 `Float.intBitsToFloat(0xff800000)` 的结果。

浮点运算在负方向溢出时得到它，例如 `-Float.MAX_VALUE * 2`。负无穷小于一切有限数和正无穷，`Float.NEGATIVE_INFINITY == -Float.MAX_VALUE * 2` 为 `true`；与正无穷相加会得到 `NaN`；`Float.isInfinite(Float.NEGATIVE_INFINITY)` 返回 `true`。

## 字段值

类型 `float`，`static final`，值为负无穷 `-Infinity`，位模式为 `0xff800000`。

## 示例

<!-- doctest java/lang/Float/FloatJob32.java#field-NEGATIVE_INFINITY -->
```java
System.out.println("Float.NEGATIVE_INFINITY = " + Float.NEGATIVE_INFINITY);
// => Float.NEGATIVE_INFINITY = -Infinity
System.out.println("等于 -1.0f / 0.0f: " + (Float.NEGATIVE_INFINITY == -1.0f / 0.0f));
// => 等于 -1.0f / 0.0f: true
System.out.println("等于 intBitsToFloat(0xff800000): "
        + (Float.NEGATIVE_INFINITY == Float.intBitsToFloat(0xff800000)));
// => 等于 intBitsToFloat(0xff800000): true
System.out.println("Float.isInfinite: " + Float.isInfinite(Float.NEGATIVE_INFINITY));
// => Float.isInfinite: true
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.lang.Float#NEGATIVE_INFINITY}}

## 参见

- {{Jref java.lang.Float#POSITIVE_INFINITY}}：正无穷常量
- {{Jref java.lang.Float#NaN}}：非数常量
- {{Jref java.lang.Float#isInfinite-float}}：判断是否为无穷大
- {{Jref java.lang.Float#intBitsToFloat}}：按位模式还原浮点数
- [`Float`](../index.md) —— 这个类型的全部成员
