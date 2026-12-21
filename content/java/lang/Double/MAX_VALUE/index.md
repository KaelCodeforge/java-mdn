---
title: MAX_VALUE
compat: java.lang.Double#MAX_VALUE
---

# MAX_VALUE

```java
public static final double MAX_VALUE
```

## 描述

`Double.MAX_VALUE` 是 `double` 类型能表示的**最大正有限值**，数学上等于 `(2 - 2^-52) · 2^1023`，十进制约为 `1.7976931348623157E308`。

它等于十六进制浮点字面量 `0x1.fffffffffffffP+1023`，也等于 `Double.longBitsToDouble(0x7fefffffffffffffL)`。注意它是**有限值**：再往上多一个有效位就会溢出成正无穷 `POSITIVE_INFINITY`，例如 `MAX_VALUE * 2` 得到 `Infinity`。

## 字段值

类型 `double`，`static final`，值为 `1.7976931348623157E308`（`0x1.fffffffffffffP+1023`）。

## 示例

<!-- doctest java/lang/Double/DoubleJob31.java#field-max-value -->
```java
System.out.println("Double.MAX_VALUE = " + Double.MAX_VALUE);
// => Double.MAX_VALUE = 1.7976931348623157E308
System.out.println("乘以 2 = " + (Double.MAX_VALUE * 2));
// => 乘以 2 = Infinity
System.out.println("等于十六进制字面量 0x1.fffffffffffffP+1023: " + (Double.MAX_VALUE == 0x1.fffffffffffffP+1023));
// => 等于十六进制字面量 0x1.fffffffffffffP+1023: true
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.lang.Double#MAX_VALUE}}

## 参见

- {{Jref java.lang.Double#MIN_VALUE}}：最小的正非零值
- {{Jref java.lang.Double#POSITIVE_INFINITY}}：溢出后的结果
- {{Jref java.lang.Double#MAX_EXPONENT}}：最大有限值的指数
- [`Double`](../index.md) —— 这个类型的全部成员
