---
title: lowestOneBit()
compat: java.lang.Long#lowestOneBit
---

# lowestOneBit()

```java
public static long lowestOneBit(long value)
```

## 描述

静态工具：返回一个最多只有一个 1 的 `long`，这个 1 位于参数二进制补码表示中**最低位（最右）的那个 1** 的位置，也就是能整除该参数的最大 2 的幂。参数为 0 时返回 0。

## 参数

<dl class="api-list">
<dt><code>value</code></dt>
<dd>要计算其最低位 1 的 <code>long</code> 值。</dd>
</dl>

## 返回值

返回 `long`：若 `value` 不为 0，结果是 `2^k`，其中 `k` 是最低位 1 的下标；若 `value` 为 0，返回 `0`。例如 `100`（`1100100`）返回 `4`，`96`（`1100000`）返回 `32`，`-1`（全是 1）返回 `1`。实现就是 `value & -value`。

## 示例

<!-- doctest java/lang/Long/LongJob24.java#lowestOneBit-basic -->
```java
System.out.println("lowestOneBit(100) = " + Long.lowestOneBit(100L));
// => lowestOneBit(100) = 4
System.out.println("lowestOneBit(96) = " + Long.lowestOneBit(96L));
// => lowestOneBit(96) = 32
System.out.println("lowestOneBit(0) = " + Long.lowestOneBit(0L));
// => lowestOneBit(0) = 0
System.out.println("lowestOneBit(-1) = " + Long.lowestOneBit(-1L));
// => lowestOneBit(-1) = 1
System.out.println("lowestOneBit(8) 的二进制 = " + Long.toBinaryString(Long.lowestOneBit(8L)));
// => lowestOneBit(8) 的二进制 = 1000
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.lang.Long#lowestOneBit}}

## 参见

- {{Jref java.lang.Long#highestOneBit}}：取最高位的 1
- {{Jref java.lang.Long#bitCount}}：统计 1 的个数
- {{Jref java.lang.Long#numberOfTrailingZeros}}：末尾零的个数
- [`Long`](../index.md)：这个类型的全部成员
