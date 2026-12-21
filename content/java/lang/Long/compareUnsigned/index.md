---
title: compareUnsigned()
compat: java.lang.Long#compareUnsigned
---

# compareUnsigned()

```java
public static int compareUnsigned(long value, long other)
```

## 描述

静态工具：把两个 `long` 的 64 位模式**当作无符号数**比较大小。`long` 本身只有有符号类型，负数（最高位为 1）在无符号视角下反而比所有非负数都大。

例如 `compareUnsigned(-1L, 1L)` 为正（`-1L` 的位模式是全 1，是最大的无符号 64 位数），`compareUnsigned(Long.MIN_VALUE, Long.MAX_VALUE)` 也为正（`Long.MIN_VALUE` 的位模式是 `0x8000000000000000`，大于 `0x7fffffffffffffff`）。实现等价于 `compare(value + MIN_VALUE, other + MIN_VALUE)`。

## 参数

<dl class="api-list">
<dt><code>value</code></dt>
<dd>要比较的第一个 <code>long</code> 值，按无符号解释。</dd>
<dt><code>other</code></dt>
<dd>要比较的第二个 <code>long</code> 值，按无符号解释。</dd>
</dl>

## 返回值

返回 `int`：按无符号数值比较，相等返回 `0`，`value` 较小返回负数，`value` 较大返回正数。

## 示例

<!-- doctest java/lang/Long/LongJob24.java#compareUnsigned-basic -->
```java
System.out.println("有符号 compare(-1L, 1L) = " + Long.compare(-1L, 1L));
// => 有符号 compare(-1L, 1L) = -1
System.out.println("无符号 compareUnsigned(-1L, 1L) = " + Long.compareUnsigned(-1L, 1L));
// => 无符号 compareUnsigned(-1L, 1L) = 1
System.out.println("compareUnsigned(Long.MIN_VALUE, Long.MAX_VALUE) = " + Long.compareUnsigned(Long.MIN_VALUE, Long.MAX_VALUE));
// => compareUnsigned(Long.MIN_VALUE, Long.MAX_VALUE) = 1
System.out.println("compareUnsigned(-1L, -1L) = " + Long.compareUnsigned(-1L, -1L));
// => compareUnsigned(-1L, -1L) = 0
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.lang.Long#compareUnsigned}}

## 参见

- {{Jref java.lang.Long#compare}}：有符号比较
- {{Jref java.lang.Long#divideUnsigned}}：无符号除法
- {{Jref java.lang.Long#parseUnsignedLong-String}}：按无符号解析
- [`Long`](../index.md)：这个类型的全部成员
