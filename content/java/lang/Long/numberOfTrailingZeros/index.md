---
title: numberOfTrailingZeros()
compat: java.lang.Long#numberOfTrailingZeros
---

# numberOfTrailingZeros()

```java
public static int numberOfTrailingZeros(long value)
```

## 描述

返回指定 `long` 的二进制补码表示中，最低位（最右侧）的 1 之后有多少个 0，也就是末尾连续 0 的个数。`value` 为 0 时没有 1，返回 64。

对正整数来说，它就等于“能整除该数的 2 的最大幂的指数”：例如 8 是 2 的 3 次幂，返回 3；12 = 4 × 3，返回 2。

## 参数

<dl class="api-list">
<dt><code>value</code></dt>
<dd>要计算末尾零个数的值。</dd>
</dl>

## 返回值

返回 `int`，范围 0 到 64：最低位 1 之后零位的个数；`value` 为 0 时返回 64；奇数返回 0；`Long.MIN_VALUE` 只有最高位是 1，返回 63。

## 示例

<!-- doctest java/lang/Long/LongExtrasBits.java#trailing-zeros -->
```java
System.out.println("numberOfTrailingZeros(8) = " + Long.numberOfTrailingZeros(8L));
// => numberOfTrailingZeros(8) = 3
System.out.println("numberOfTrailingZeros(0) = " + Long.numberOfTrailingZeros(0L));
// => numberOfTrailingZeros(0) = 64
System.out.println("numberOfTrailingZeros(-1) = " + Long.numberOfTrailingZeros(-1L));
// => numberOfTrailingZeros(-1) = 0
System.out.println("numberOfTrailingZeros(Long.MIN_VALUE) = " + Long.numberOfTrailingZeros(Long.MIN_VALUE));
// => numberOfTrailingZeros(Long.MIN_VALUE) = 63
System.out.println("numberOfTrailingZeros(1L << 40) = " + Long.numberOfTrailingZeros(1L << 40));
// => numberOfTrailingZeros(1L << 40) = 40
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.lang.Long#numberOfTrailingZeros}}

## 参见

- {{Jref java.lang.Long#numberOfLeadingZeros}}：前导零的个数
- {{Jref java.lang.Long#lowestOneBit}}：最低位 1 对应的值
- {{Jref java.lang.Long#bitCount}}：1 的个数
- [`Long`](../index.md) —— 这个类型的全部成员
