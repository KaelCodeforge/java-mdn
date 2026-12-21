---
title: highestOneBit()
compat: java.lang.Long#highestOneBit
---

# highestOneBit()

```java
public static long highestOneBit(long value)
```

## 描述

静态工具：返回一个最多只有一个 1 的 `long`，这个 1 位于参数二进制补码表示中**最高位（最左）的那个 1** 的位置，也就是不大于参数绝对值的最大 2 的幂。参数为 0 时返回 0。

## 参数

<dl class="api-list">
<dt><code>value</code></dt>
<dd>要计算其最高位 1 的 <code>long</code> 值。</dd>
</dl>

## 返回值

返回 `long`：若 `value` 不为 0，结果是 `2^k`，其中 `k` 是最高位 1 的下标；若 `value` 为 0，返回 `0`。例如 `100`（二进制 `1100100`）返回 `64`。负数在补码中最高位（第 63 位）是 1，所以任何负数都返回 `Long.MIN_VALUE`（位模式 `0x8000000000000000`）。

## 示例

<!-- doctest java/lang/Long/LongJob24.java#highestOneBit-basic -->
```java
System.out.println("highestOneBit(100) = " + Long.highestOneBit(100L));
// => highestOneBit(100) = 64
System.out.println("highestOneBit(1) = " + Long.highestOneBit(1L));
// => highestOneBit(1) = 1
System.out.println("highestOneBit(0) = " + Long.highestOneBit(0L));
// => highestOneBit(0) = 0
System.out.println("highestOneBit(-1) = " + Long.highestOneBit(-1L));
// => highestOneBit(-1) = -9223372036854775808
System.out.println("highestOneBit(-1) 的十六进制 = 0x" + Long.toHexString(Long.highestOneBit(-1L)));
// => highestOneBit(-1) 的十六进制 = 0x8000000000000000
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.lang.Long#highestOneBit}}

## 参见

- {{Jref java.lang.Long#lowestOneBit}}：取最低位的 1
- {{Jref java.lang.Long#bitCount}}：统计 1 的个数
- {{Jref java.lang.Long#numberOfLeadingZeros}}：前导零个数
- [`Long`](../index.md)：这个类型的全部成员
