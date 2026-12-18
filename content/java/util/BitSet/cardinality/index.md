---
title: cardinality()
compat: java.util.BitSet#cardinality
---

# cardinality()

```java
public int cardinality()
```

## 描述

`BitSet` 的 **`cardinality`** 返回这个位集中被置为 `true` 的位的个数。

它统计的是"有多少位是 `true`"，与位的位置无关。空位集返回 0；调用 `set` / `clear` / `flip` 改变置位后，结果随之变化。

## 返回值

返回被置为 `true` 的位数（`int`）。位集为空时返回 `0`；最大值不会超过位集当前能表示的位数。

## 示例

空位集、多个置位以及清除一位之后的计数：

<!-- doctest java/util/BitSet/BitSetJob040.java#cardinality-basic -->
```java
System.out.println("空 BitSet cardinality -> " + new BitSet().cardinality());
// => 空 BitSet cardinality -> 0
BitSet card = of(0, 2, 5, 63);
System.out.println("{0,2,5,63} cardinality -> " + card.cardinality());
// => {0,2,5,63} cardinality -> 4
card.clear(2);
System.out.println("clear(2) 之后 cardinality -> " + card.cardinality());
// => clear(2) 之后 cardinality -> 3
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.BitSet#cardinality}}

## 参见

- {{Jref java.util.BitSet#isEmpty}} —— 只关心是否一个位都没有置位
- {{Jref java.util.BitSet#length}} —— 最高的置位下标加一
- {{Jref java.util.BitSet#stream}} —— 流的大小同样等于 `cardinality()`
- [`BitSet`](../index.md) —— 这个类型的全部成员
