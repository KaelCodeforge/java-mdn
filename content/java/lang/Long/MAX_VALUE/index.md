---
title: MAX_VALUE
compat: java.lang.Long#MAX_VALUE
---

# MAX_VALUE

```java
public static final long MAX_VALUE
```

## 描述

`Long.MAX_VALUE` 是 `long` 能表示的最大值，即 2 的 63 次方减 1：`9223372036854775807`。补码表示下再加 1 会回绕成 `MIN_VALUE`，不会抛异常。

「最大值 + 1」在 `long` 上回绕为最小值；求平均值之类可能越界的运算要避免直接相加，或者先转成更宽的表示。

## 字段值

类型为 `long` 的类常量，十进制值 `9223372036854775807`，十六进制字面量写作 `0x7fffffffffffffffL`。它是最高位为 0、其余 63 位全为 1 的数。

## 示例

<!-- doctest java/lang/Long/LongJob24.java#field-max -->
```java
System.out.println("Long.MAX_VALUE = " + Long.MAX_VALUE);
// => Long.MAX_VALUE = 9223372036854775807
System.out.println("Long.MAX_VALUE + 1 = " + (Long.MAX_VALUE + 1));
// => Long.MAX_VALUE + 1 = -9223372036854775808
System.out.println("等于 parseLong(\"9223372036854775807\"): " + (Long.MAX_VALUE == Long.parseLong("9223372036854775807")));
// => 等于 parseLong("9223372036854775807"): true
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.lang.Long#MAX_VALUE}}

## 参见

- {{Jref java.lang.Long#MIN_VALUE}}：最小值
- {{Jref java.lang.Long#SIZE}}：位数 `64`
- {{Jref java.lang.Long#compare}}：安全的比较方式
- [`Long`](../index.md)：这个类型的全部成员
