---
title: MIN_VALUE
compat: java.lang.Long#MIN_VALUE
---

# MIN_VALUE

```java
public static final long MIN_VALUE
```

## 描述

`Long.MIN_VALUE` 是 `long` 能表示的最小值，即负的 2 的 63 次方：`-9223372036854775808`。它是唯一一个绝对值不能用 `long` 表示的数。

因为 `-MIN_VALUE` 会溢出回绕成它自己，`Math.abs(Long.MIN_VALUE)` 的结果仍是负数。做「取绝对值」「求差」这类运算时如果输入可能触及这个边界，需要单独处理。

## 字段值

类型为 `long` 的类常量，十进制值 `-9223372036854775808`，十六进制字面量写作 `0x8000000000000000L`（最高位为 1、其余 63 位全为 0）。

## 示例

<!-- doctest java/lang/Long/LongJob24.java#field-min -->
```java
System.out.println("Long.MIN_VALUE = " + Long.MIN_VALUE);
// => Long.MIN_VALUE = -9223372036854775808
System.out.println("十六进制: 0x" + Long.toHexString(Long.MIN_VALUE));
// => 十六进制: 0x8000000000000000
System.out.println("Long.MIN_VALUE - 1 = " + (Long.MIN_VALUE - 1));
// => Long.MIN_VALUE - 1 = 9223372036854775807
System.out.println("Math.abs(MIN_VALUE) 仍是 MIN_VALUE: " + (Math.abs(Long.MIN_VALUE) == Long.MIN_VALUE));
// => Math.abs(MIN_VALUE) 仍是 MIN_VALUE: true
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.lang.Long#MIN_VALUE}}

## 参见

- {{Jref java.lang.Long#MAX_VALUE}}：最大值
- {{Jref java.lang.Long#SIZE}}：位数 `64`
- {{Jref java.lang.Long#compare}}：安全的比较方式
- [`Long`](../index.md)：这个类型的全部成员
