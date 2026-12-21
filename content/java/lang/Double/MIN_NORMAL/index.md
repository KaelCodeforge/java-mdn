---
title: MIN_NORMAL
compat: java.lang.Double#MIN_NORMAL
---

# MIN_NORMAL

```java
public static final double MIN_NORMAL
```

## 描述

`Double.MIN_NORMAL` 是 `double` 类型能表示的**最小正规格化值**，等于 `2^-1022`，十进制约为 `2.2250738585072014E-308`。

它等于十六进制浮点字面量 `0x1.0p-1022`，也等于 `Double.longBitsToDouble(0x0010000000000000L)`。比它更小的正数只能以次正规形式表示（有效位数逐位减少），直到 `MIN_VALUE`。判断一个数是否为次正规数时，可以用 `Math.abs(x) < Double.MIN_NORMAL`。

## 字段值

类型 `double`，`static final`，值为 `2.2250738585072014E-308`（`0x1.0p-1022`）。

## 示例

<!-- doctest java/lang/Double/DoubleJob31.java#field-min-normal -->
```java
System.out.println("Double.MIN_NORMAL = " + Double.MIN_NORMAL);
// => Double.MIN_NORMAL = 2.2250738585072014E-308
System.out.println("等于 0x1.0p-1022: " + (Double.MIN_NORMAL == 0x1.0p-1022));
// => 等于 0x1.0p-1022: true
System.out.println("等于 longBitsToDouble(0x0010000000000000L): "
        + (Double.MIN_NORMAL == Double.longBitsToDouble(0x0010000000000000L)));
// => 等于 longBitsToDouble(0x0010000000000000L): true
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.lang.Double#MIN_NORMAL}}

## 参见

- {{Jref java.lang.Double#MIN_VALUE}}：最小的正非零值（次正规）
- {{Jref java.lang.Double#MIN_EXPONENT}}：规格化值的最小指数
- {{Jref java.lang.Double#MAX_VALUE}}：最大的正有限值
- [`Double`](../index.md) —— 这个类型的全部成员
