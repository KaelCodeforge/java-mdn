---
title: MIN_NORMAL
compat: java.lang.Float#MIN_NORMAL
---

# MIN_NORMAL

```java
public static final float MIN_NORMAL
```

## 描述

`Float.MIN_NORMAL` 是 `float` 类型能表示的**最小正规格化值**，等于 `2^-126`，十进制约为 `1.17549435E-38`。

它等于十六进制浮点字面量 `0x1.0p-126f`，也等于 `Float.intBitsToFloat(0x00800000)`。比它更小的正数是**非规格化数**，精度随数值减小而逐渐损失，一直可以小到 `Float.MIN_VALUE`（`2^-149`）。所以比 `MIN_NORMAL` 小并不意味着就是零，只是进入了非规格化区间。

## 字段值

类型 `float`，`static final`，值为 `1.17549435E-38`（`0x1.0p-126f`，位模式 `0x00800000`）。

## 示例

<!-- doctest java/lang/Float/FloatJob32.java#field-MIN_NORMAL -->
```java
System.out.println("Float.MIN_NORMAL = " + Float.MIN_NORMAL);
// => Float.MIN_NORMAL = 1.17549435E-38
System.out.println("等于 0x1.0p-126f: " + (Float.MIN_NORMAL == 0x1.0p-126f));
// => 等于 0x1.0p-126f: true
System.out.println("等于 intBitsToFloat(0x00800000): "
        + (Float.MIN_NORMAL == Float.intBitsToFloat(0x00800000)));
// => 等于 intBitsToFloat(0x00800000): true
System.out.println("除以 2（变成非规格化数）: " + (Float.MIN_NORMAL / 2));
// => 除以 2（变成非规格化数）: 5.877472E-39
System.out.println("除以 2 仍大于 0: " + (Float.MIN_NORMAL / 2 > 0));
// => 除以 2 仍大于 0: true
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.lang.Float#MIN_NORMAL}}

## 参见

- {{Jref java.lang.Float#MIN_VALUE}}：最小的正非零值（非规格化）
- {{Jref java.lang.Float#MIN_EXPONENT}}：规格化数的最小指数
- {{Jref java.lang.Float#MAX_VALUE}}：最大的正有限值
- [`Float`](../index.md) —— 这个类型的全部成员
