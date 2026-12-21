---
title: MIN_EXPONENT
compat: java.lang.Float#MIN_EXPONENT
---

# MIN_EXPONENT

```java
public static final int MIN_EXPONENT
```

## 描述

`Float.MIN_EXPONENT` 是**规格化** `float` 值能具有的最小二进制指数，值为 `-126`，等于 `Math.getExponent(Float.MIN_NORMAL)`。

按 IEEE 754 的定义，指数位全为 0 的 `float` 是非规格化数，不被视为规格化表示；最小的规格化正数是 `2^-126`（即 `Float.MIN_NORMAL`），对应的无偏置指数就是 `-126`。更小的正数只能以非规格化形式存在，直到 `Float.MIN_VALUE`。

## 字段值

类型 `int`，`static final`，值为 `-126`。

## 示例

<!-- doctest java/lang/Float/FloatJob32.java#field-MIN_EXPONENT -->
```java
System.out.println("Float.MIN_EXPONENT = " + Float.MIN_EXPONENT);
// => Float.MIN_EXPONENT = -126
System.out.println("Math.getExponent(Float.MIN_NORMAL) = " + Math.getExponent(Float.MIN_NORMAL));
// => Math.getExponent(Float.MIN_NORMAL) = -126
System.out.println("两者相等: " + (Float.MIN_EXPONENT == Math.getExponent(Float.MIN_NORMAL)));
// => 两者相等: true
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.lang.Float#MIN_EXPONENT}}

## 参见

- {{Jref java.lang.Float#MAX_EXPONENT}}：规格化数的最大指数
- {{Jref java.lang.Float#MIN_NORMAL}}：最小指数对应的最小规格化值
- {{Jref java.lang.Math#getExponent}}：求任意浮点数的指数
- [`Float`](../index.md) —— 这个类型的全部成员
