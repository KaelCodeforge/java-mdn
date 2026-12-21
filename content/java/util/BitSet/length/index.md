---
title: length()
compat: java.util.BitSet#length
---

# length()

```java
public int length()
```

## 描述

`BitSet` 的 **`length`** 返回这个位集的"逻辑大小"：最高置位下标加一。位集中没有任何置位时返回 0。

`length()` 关心的是**最高的那个 `true` 位在哪里**，与实现当前分配了多少空间无关；`size()` 才反映实际分配的空间大小，所以 `length()` 通常小于或等于 `size()`。清除最高位之后，`length()` 会回落到新的最高置位下标加一。

## 返回值

返回逻辑大小（`int`）：最高置位的下标加一；位集中没有置位时返回 `0`。

## 示例

空位集、多个置位、清除最高位以及清空全部后的逻辑长度：

<!-- doctest java/util/BitSet/BitSetJob040.java#length-basic -->
```java
System.out.println("空 BitSet length -> " + new BitSet().length());
// => 空 BitSet length -> 0
BitSet len = of(0, 5, 9);
System.out.println("{0,5,9} length -> " + len.length() + "，size -> " + len.size());
// => {0,5,9} length -> 10，size -> 64
len.clear(9);
System.out.println("clear(9) 后 length -> " + len.length());
// => clear(9) 后 length -> 6
len.clear();
System.out.println("clear() 后 length -> " + len.length());
// => clear() 后 length -> 0
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.BitSet#length}}

## 参见

- {{Jref java.util.BitSet#size}} —— 实际分配的位数，与逻辑长度不同
- {{Jref java.util.BitSet#cardinality}} —— 置位的个数
- {{Jref java.util.BitSet#previousSetBit}} —— 从末尾向前遍历置位
- [`BitSet`](../index.md) —— 这个类型的全部成员
