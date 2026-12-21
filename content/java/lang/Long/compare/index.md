---
title: compare()
compat: java.lang.Long#compare
---

# compare()

```java
public static int compare(long value, long other)
```

## 描述

静态工具：数值比较两个 `long`，返回 `-1`、`0` 或 `1`。返回值与 `Long.valueOf(x).compareTo(Long.valueOf(y))` 完全一致。

## 参数

<dl class="api-list">
<dt><code>value</code></dt>
<dd>要比较的第一个 <code>long</code> 值。</dd>
<dt><code>other</code></dt>
<dd>要比较的第二个 <code>long</code> 值。</dd>
</dl>

## 返回值

返回 `int`：`value == other` 时为 `0`；`value < other` 时小于 `0`；`value > other` 时大于 `0`。实现直接比较大小而不是做减法，所以跨越大半个取值范围也不会溢出，`compare(Long.MIN_VALUE, Long.MAX_VALUE)` 稳定返回 `-1`。

## 示例

<!-- doctest java/lang/Long/LongJob24.java#compare-basic -->
```java
System.out.println("compare(1L, 2L) = " + Long.compare(1L, 2L));
// => compare(1L, 2L) = -1
System.out.println("compare(2L, 2L) = " + Long.compare(2L, 2L));
// => compare(2L, 2L) = 0
System.out.println("compare(3L, 2L) = " + Long.compare(3L, 2L));
// => compare(3L, 2L) = 1
System.out.println("compare(MIN_VALUE, MAX_VALUE) = " + Long.compare(Long.MIN_VALUE, Long.MAX_VALUE));
// => compare(MIN_VALUE, MAX_VALUE) = -1
System.out.println("与 compareTo 结果一致: " + (Long.compare(1L, 2L) == Long.valueOf(1L).compareTo(2L)));
// => 与 compareTo 结果一致: true
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.lang.Long#compare}}

## 参见

- {{Jref java.lang.Long#compareUnsigned}}：按无符号数比较
- {{Jref java.lang.Long#compareTo}}：实例方法版本
- {{Jref java.lang.Long#equals}}：判断是否相等
- [`Long`](../index.md)：这个类型的全部成员
