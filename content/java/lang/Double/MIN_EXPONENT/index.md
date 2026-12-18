---
title: MIN_EXPONENT
compat: java.lang.Double#MIN_EXPONENT
---

# MIN_EXPONENT

```java
public static final int MIN_EXPONENT
```

## 描述

`Double.MIN_EXPONENT` 是**规格化**（normalized）`double` 变量能拥有的**最小指数**，值为 `-1022`，等于 `Math.getExponent(Double.MIN_NORMAL)`。

指数小于它的数进入次正规（subnormal）范围，精度逐渐丢失，直到最小的正非零值 `MIN_VALUE`。它和 `MAX_EXPONENT` 一起给出 `double` 指数的完整范围。

## 字段值

类型 `int`，`static final`，值为 `-1022`，等于 `Math.getExponent(Double.MIN_NORMAL)`。

## 示例

<!-- doctest java/lang/Double/DoubleJob31.java#field-min-exponent -->
```java
System.out.println("Double.MIN_EXPONENT = " + Double.MIN_EXPONENT);
// => Double.MIN_EXPONENT = -1022
System.out.println("Math.getExponent(Double.MIN_NORMAL) = " + Math.getExponent(Double.MIN_NORMAL));
// => Math.getExponent(Double.MIN_NORMAL) = -1022
System.out.println("两者相等: " + (Double.MIN_EXPONENT == Math.getExponent(Double.MIN_NORMAL)));
// => 两者相等: true
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.lang.Double#MIN_EXPONENT}}

## 参见

- {{Jref java.lang.Double#MAX_EXPONENT}}：有限 `double` 的最大指数
- {{Jref java.lang.Double#MIN_NORMAL}}：该指数对应的最小正规格化值
- {{Jref java.lang.Double#MIN_VALUE}}：最小正非零值（次正规）
- [`Double`](../index.md) —— 这个类型的全部成员
