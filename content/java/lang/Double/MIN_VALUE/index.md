---
title: MIN_VALUE
compat: java.lang.Double#MIN_VALUE
---

# MIN_VALUE

```java
public static final double MIN_VALUE
```

## 描述

`Double.MIN_VALUE` 是 `double` 类型能表示的**最小正非零值**，等于 `2^-1074`，十进制约为 `4.9E-324`。

它等于十六进制浮点字面量 `0x0.0000000000001P-1022`，也等于 `Double.longBitsToDouble(0x1L)`。名字里虽然带 `MIN`，它的值却是**正数**，而且是一个次正规数（小于 `MIN_NORMAL`）：`double` 没有「最小的负数」常量，负数一侧的边界是 `-MAX_VALUE`。`MIN_VALUE / 2` 会舍入为 `0.0`。

## 字段值

类型 `double`，`static final`，值为 `4.9E-324`（`0x0.0000000000001P-1022`）。

## 示例

<!-- doctest java/lang/Double/DoubleJob31.java#field-min-value -->
```java
System.out.println("Double.MIN_VALUE = " + Double.MIN_VALUE);
// => Double.MIN_VALUE = 4.9E-324
System.out.println("等于 0x0.0000000000001P-1022: " + (Double.MIN_VALUE == 0x0.0000000000001P-1022));
// => 等于 0x0.0000000000001P-1022: true
System.out.println("等于 longBitsToDouble(0x1L): " + (Double.MIN_VALUE == Double.longBitsToDouble(0x1L)));
// => 等于 longBitsToDouble(0x1L): true
System.out.println("除以 2 = " + (Double.MIN_VALUE / 2));
// => 除以 2 = 0.0
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.lang.Double#MIN_VALUE}}

## 参见

- {{Jref java.lang.Double#MIN_NORMAL}}：最小的正规格化值
- {{Jref java.lang.Double#MAX_VALUE}}：最大的正有限值
- {{Jref java.lang.Double#MIN_EXPONENT}}：规格化值的最小指数
- [`Double`](../index.md) —— 这个类型的全部成员
