---
title: MIN_VALUE
compat: java.lang.Float#MIN_VALUE
---

# MIN_VALUE

```java
public static final float MIN_VALUE
```

## 描述

`Float.MIN_VALUE` 是 `float` 类型能表示的**最小正非零值**，等于 `2^-149`，十进制约为 `1.4E-45`。

它等于十六进制浮点字面量 `0x0.000002P-126f`，也等于 `Float.intBitsToFloat(0x1)`。名字容易让人误以为是「最负的数」，实际上它是最小的**正**数，而且是**非规格化数**（小于 `Float.MIN_NORMAL`）。再除以 2 就会下溢为 `0.0`；要表示负数的最小量级，用 `-Float.MIN_VALUE`。

## 字段值

类型 `float`，`static final`，值为 `1.4E-45`（`0x0.000002P-126f`，位模式 `0x00000001`）。

## 示例

<!-- doctest java/lang/Float/FloatJob32.java#field-MIN_VALUE -->
```java
System.out.println("Float.MIN_VALUE = " + Float.MIN_VALUE);
// => Float.MIN_VALUE = 1.4E-45
System.out.println("等于 0x0.000002P-126f: " + (Float.MIN_VALUE == 0x0.000002P-126f));
// => 等于 0x0.000002P-126f: true
System.out.println("等于 intBitsToFloat(0x1): " + (Float.MIN_VALUE == Float.intBitsToFloat(0x1)));
// => 等于 intBitsToFloat(0x1): true
System.out.println("大于 0: " + (Float.MIN_VALUE > 0));
// => 大于 0: true
System.out.println("除以 2 = " + (Float.MIN_VALUE / 2));
// => 除以 2 = 0.0
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.lang.Float#MIN_VALUE}}

## 参见

- {{Jref java.lang.Float#MIN_NORMAL}}：最小的正规格化值
- {{Jref java.lang.Float#MAX_VALUE}}：最大的正有限值
- {{Jref java.lang.Float#intBitsToFloat}}：按位模式还原浮点数
- [`Float`](../index.md) —— 这个类型的全部成员
