---
title: bitCount()
compat: java.lang.Long#bitCount
---

# bitCount()

```java
public static int bitCount(long value)
```

## 描述

静态工具：数一个 `long` 值的二进制补码表示里**有多少个 1**，也叫 population count。负数按其 64 位补码计数。

## 参数

<dl class="api-list">
<dt><code>value</code></dt>
<dd>待统计 1 的个数的 <code>long</code> 值。</dd>
</dl>

## 返回值

返回 `int`，范围 `0` 到 `64`：`value` 的 64 位补码中值为 1 的位的个数。`0` 返回 `0`，`-1` 的 64 位全是 1，返回 `64`。

## 示例

<!-- doctest java/lang/Long/LongJob24.java#bitCount-basic -->
```java
System.out.println("bitCount(0L) = " + Long.bitCount(0L));
// => bitCount(0L) = 0
System.out.println("bitCount(0xFFL) = " + Long.bitCount(0xFFL));
// => bitCount(0xFFL) = 8
System.out.println("bitCount(-1L) = " + Long.bitCount(-1L));
// => bitCount(-1L) = 64
System.out.println("bitCount(Long.MAX_VALUE) = " + Long.bitCount(Long.MAX_VALUE));
// => bitCount(Long.MAX_VALUE) = 63
System.out.println("bitCount(Long.MIN_VALUE) = " + Long.bitCount(Long.MIN_VALUE));
// => bitCount(Long.MIN_VALUE) = 1
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.lang.Long#bitCount}}

## 参见

- {{Jref java.lang.Long#highestOneBit}}：取最高位的 1
- {{Jref java.lang.Long#lowestOneBit}}：取最低位的 1
- [`Long`](../index.md)：这个类型的全部成员
