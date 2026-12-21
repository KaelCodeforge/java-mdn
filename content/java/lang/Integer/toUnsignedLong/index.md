---
title: toUnsignedLong()
compat: java.lang.Integer#toUnsignedLong
---

# toUnsignedLong()

```java
public static long toUnsignedLong(int value)
```

## 描述

把 `int` 的 32 位**当无符号数**放大成 `long`（零扩展而不是符号扩展）。`-1` 因此变成 4294967295，`MIN_VALUE` 变成 `2147483648`；`long` 装得下全部 32 位无符号值。

## 参数

<dl class="api-list">
<dt><code>value</code></dt>
<dd>待转换的 <code>int</code>，其 32 位按无符号数解释（符号位当作数值的一部分）。</dd>
</dl>

## 返回值

零扩展后的 `long`，范围 `0 ~ 4294967295`，符号位当成数值的一部分。

## 示例

<!-- doctest java/lang/Integer/IntegerArith.java#unsigned-long -->
```java
System.out.println("toUnsignedLong(-1) = " + Integer.toUnsignedLong(-1));
// => toUnsignedLong(-1) = 4294967295
System.out.println("toUnsignedLong(MIN_VALUE) = " + Integer.toUnsignedLong(Integer.MIN_VALUE));
// => toUnsignedLong(MIN_VALUE) = 2147483648
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.lang.Integer#toUnsignedLong}}
