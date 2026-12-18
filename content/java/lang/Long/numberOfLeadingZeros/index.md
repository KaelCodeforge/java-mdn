---
title: numberOfLeadingZeros()
compat: java.lang.Long#numberOfLeadingZeros
---

# numberOfLeadingZeros()

```java
public static int numberOfLeadingZeros(long value)
```

## 描述

返回指定 `long` 的二进制补码表示中，最高位（最左侧）的 1 之前有多少个 0。`value` 为 0 时没有 1，返回 64。

这个方法与以 2 为底的对数关系密切。对正数 `x`：

- `floor(log2(x)) = 63 - numberOfLeadingZeros(x)`
- `ceil(log2(x)) = 64 - numberOfLeadingZeros(x - 1)`

常配合 `Long.highestOneBit`、`bitCount` 等位操作使用，也可用来估算需要多少位、多少个十六进制字符才能表示这个数。

## 参数

<dl class="api-list">
<dt><code>value</code></dt>
<dd>要计算前导零个数的值。</dd>
</dl>

## 返回值

返回 `int`，范围 0 到 64：最高位 1 之前零位的个数；`value` 为 0 时返回 64。负数（含 `Long.MIN_VALUE`）的最高位是符号位 1，因此结果总是 0。

## 示例

<!-- doctest java/lang/Long/LongExtrasBits.java#leading-zeros -->
```java
System.out.println("numberOfLeadingZeros(1) = " + Long.numberOfLeadingZeros(1L));
// => numberOfLeadingZeros(1) = 63
System.out.println("numberOfLeadingZeros(0) = " + Long.numberOfLeadingZeros(0L));
// => numberOfLeadingZeros(0) = 64
System.out.println("numberOfLeadingZeros(-1) = " + Long.numberOfLeadingZeros(-1L));
// => numberOfLeadingZeros(-1) = 0
System.out.println("numberOfLeadingZeros(Long.MIN_VALUE) = " + Long.numberOfLeadingZeros(Long.MIN_VALUE));
// => numberOfLeadingZeros(Long.MIN_VALUE) = 0
System.out.println("numberOfLeadingZeros(1L << 40) = " + Long.numberOfLeadingZeros(1L << 40));
// => numberOfLeadingZeros(1L << 40) = 23
System.out.println("由此算 floor(log2(1024)) = " + (63 - Long.numberOfLeadingZeros(1024L)));
// => 由此算 floor(log2(1024)) = 10
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.lang.Long#numberOfLeadingZeros}}

## 参见

- {{Jref java.lang.Long#numberOfTrailingZeros}}：末尾零的个数
- {{Jref java.lang.Long#bitCount}}：1 的个数
- {{Jref java.lang.Long#highestOneBit}}：最高位 1 对应的值
- [`Long`](../index.md) —— 这个类型的全部成员
