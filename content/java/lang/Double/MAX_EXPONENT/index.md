---
title: MAX_EXPONENT
compat: java.lang.Double#MAX_EXPONENT
---

# MAX_EXPONENT

```java
public static final int MAX_EXPONENT
```

## 描述

`Double.MAX_EXPONENT` 是有限的 `double` 变量能拥有的**最大指数**，值为 `1023`，等于 `Math.getExponent(Double.MAX_VALUE)`。

它对应 IEEE 754 `double` 阶码字段的偏置后的最大值。解码 `doubleToLongBits` 得到的位模式、自己实现浮点拆装时，用它作为指数上下界（另一端是 `MIN_EXPONENT`）。

## 字段值

类型 `int`，`static final`，值为 `1023`，等于 `Math.getExponent(Double.MAX_VALUE)`。

## 示例

<!-- doctest java/lang/Double/DoubleJob31.java#field-max-exponent -->
```java
System.out.println("Double.MAX_EXPONENT = " + Double.MAX_EXPONENT);
// => Double.MAX_EXPONENT = 1023
System.out.println("Math.getExponent(Double.MAX_VALUE) = " + Math.getExponent(Double.MAX_VALUE));
// => Math.getExponent(Double.MAX_VALUE) = 1023
System.out.println("两者相等: " + (Double.MAX_EXPONENT == Math.getExponent(Double.MAX_VALUE)));
// => 两者相等: true
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.lang.Double#MAX_EXPONENT}}

## 参见

- {{Jref java.lang.Double#MIN_EXPONENT}}：规格化 `double` 的最小指数
- {{Jref java.lang.Double#MAX_VALUE}}：该指数下能表示的最大有限值
- {{Jref java.lang.Double#doubleToLongBits}}：指数位在 `long` 位模式中的位置
- [`Double`](../index.md) —— 这个类型的全部成员
