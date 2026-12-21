---
title: NaN
compat: java.lang.Float#NaN
---

# NaN

```java
public static final float NaN
```

## 描述

`Float.NaN` 是 `float` 类型的 **Not-a-Number（非数）** 常量，等价于 `0.0f / 0.0f` 的结果，也等于 `Float.intBitsToFloat(0x7fc00000)` 的结果。

当运算没有有意义的数值结果时（如 `0.0f / 0.0f`、`Infinity - Infinity`、对负数开平方），浮点运算会得到 NaN。它与其他任何值（包括自身）用 `==` 比较都为 `false`，所以 `Float.NaN == Float.NaN` 是 `false`；判断一个值是否为 NaN 必须用 `Float.isNaN(float)`（或 `value != value`）。用 `Float.floatToIntBits` 查看时，所有 NaN 都会被折叠成规范值 `0x7fc00000`。

## 字段值

类型 `float`，`static final`，值为 `NaN`，规范位模式为 `0x7fc00000`。

## 示例

<!-- doctest java/lang/Float/FloatJob32.java#field-NaN -->
```java
System.out.println("Float.NaN = " + Float.NaN);
// => Float.NaN = NaN
System.out.println("NaN == NaN: " + (Float.NaN == Float.NaN));
// => NaN == NaN: false
System.out.println("Float.isNaN(Float.NaN): " + Float.isNaN(Float.NaN));
// => Float.isNaN(Float.NaN): true
System.out.println("Float.isNaN(0.0f / 0.0f): " + Float.isNaN(0.0f / 0.0f));
// => Float.isNaN(0.0f / 0.0f): true
System.out.println("等于 intBitsToFloat(0x7fc00000) 的结果: "
        + Float.isNaN(Float.intBitsToFloat(0x7fc00000)));
// => 等于 intBitsToFloat(0x7fc00000) 的结果: true
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.lang.Float#NaN}}

## 参见

- {{Jref java.lang.Float#isNaN-float}}：判断一个值是否为 `NaN`
- {{Jref java.lang.Float#POSITIVE_INFINITY}}：正无穷常量
- {{Jref java.lang.Float#NEGATIVE_INFINITY}}：负无穷常量
- {{Jref java.lang.Float#floatToIntBits}}：查看位模式并把 NaN 折叠为规范值
- [`Float`](../index.md) —— 这个类型的全部成员
