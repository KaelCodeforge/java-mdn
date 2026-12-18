---
title: nextClearBit()
compat: java.util.BitSet#nextClearBit
---

# nextClearBit()

```java
public int nextClearBit(int fromIndex)
```

## 描述

`BitSet` 的 **`nextClearBit`** 返回从指定下标开始（包含该下标）向后遇到的第一个**为 `false`** 的位的下标。

如果 `fromIndex` 处的位本来就是 `false`，直接返回 `fromIndex`；如果它是 `true`，就继续向更高位查找。超出当前已分配范围的位置都视为 `false`，所以总能找到一个结果，不会返回表示"没有"的哨兵值。

## 参数

<dl class="api-list">
<dt><code>fromIndex</code></dt>
<dd>开始检查的下标（包含），不能为负。</dd>
</dl>

## 返回值

返回大于等于 `fromIndex` 的第一个 `false` 位的下标（`int`）。对于空位集，`nextClearBit(n)` 直接返回 `n`。

## 异常

| 情况 | 抛出的异常 |
|---|---|
| `fromIndex` 小于 0 | `IndexOutOfBoundsException` |

## 示例

从已置位、未置位以及超出范围的下标开始查找，以及负数下标的异常：

<!-- doctest java/util/BitSet/BitSetJob040.java#nextClearBit-basic -->
```java
BitSet nc = of(0, 1, 2, 5);
System.out.println("{0,1,2,5} nextClearBit(0) -> " + nc.nextClearBit(0));
// => {0,1,2,5} nextClearBit(0) -> 3
System.out.println("nextClearBit(3) -> " + nc.nextClearBit(3));
// => nextClearBit(3) -> 3
System.out.println("nextClearBit(5) -> " + nc.nextClearBit(5));
// => nextClearBit(5) -> 6
System.out.println("空 BitSet nextClearBit(7) -> " + new BitSet().nextClearBit(7));
// => 空 BitSet nextClearBit(7) -> 7
try {
    nc.nextClearBit(-1);
} catch (IndexOutOfBoundsException e) {
    System.out.println("nextClearBit(-1) 抛: " + e.getClass().getSimpleName() + "，消息 " + e.getMessage());
// => nextClearBit(-1) 抛: IndexOutOfBoundsException，消息 fromIndex < 0: -1
}
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.BitSet#nextClearBit}}

## 参见

- {{Jref java.util.BitSet#nextSetBit}} —— 找下一个为 `true` 的位
- {{Jref java.util.BitSet#previousClearBit}} —— 向前找上一个为 `false` 的位
- [`BitSet`](../index.md) —— 这个类型的全部成员
