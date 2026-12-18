---
title: previousClearBit()
compat: java.util.BitSet#previousClearBit
---

# previousClearBit()

```java
public int previousClearBit(int fromIndex)
```

## 描述

`BitSet` 的 **`previousClearBit`** 返回从指定下标开始**向前**（包含该下标）遇到的最近的为 `false` 的位的下标。如果不存在这样的位，或者传入的起始下标是 `-1`，返回 `-1`。

如果 `fromIndex` 处的位是 `false`，直接返回 `fromIndex`；否则向更小的下标查找。下标 `0` 之前没有位，因此当 `0` 到 `fromIndex` 之间的位全部是 `true` 时返回 `-1`。`fromIndex` 超过当前长度时，该位置本身视为 `false`，直接返回 `fromIndex`。

## 参数

<dl class="api-list">
<dt><code>fromIndex</code></dt>
<dd>开始检查的下标（包含）；可以是 <code>-1</code>（此时直接返回 <code>-1</code>），但不能小于 <code>-1</code>。</dd>
</dl>

## 返回值

返回小于等于 `fromIndex` 的最近一个 `false` 位的下标（`int`）；不存在或 `fromIndex` 为 `-1` 时返回 `-1`。

## 异常

| 情况 | 抛出的异常 |
|---|---|
| `fromIndex` 小于 `-1` | `IndexOutOfBoundsException` |

## 示例

从已置位、未置位、超出范围和 `-1` 开始查找，以及小于 `-1` 时的异常：

<!-- doctest java/util/BitSet/BitSetJob040.java#previousClearBit-basic -->
```java
BitSet pc = of(0, 1, 2, 5);
System.out.println("{0,1,2,5} previousClearBit(5) -> " + pc.previousClearBit(5));
// => {0,1,2,5} previousClearBit(5) -> 4
System.out.println("previousClearBit(9) -> " + pc.previousClearBit(9));
// => previousClearBit(9) -> 9
System.out.println("previousClearBit(2) 前面没有 0 -> " + pc.previousClearBit(2));
// => previousClearBit(2) 前面没有 0 -> -1
System.out.println("previousClearBit(-1) -> " + pc.previousClearBit(-1));
// => previousClearBit(-1) -> -1
try {
    pc.previousClearBit(-2);
} catch (IndexOutOfBoundsException e) {
    System.out.println("previousClearBit(-2) 抛: " + e.getClass().getSimpleName() + "，消息 " + e.getMessage());
// => previousClearBit(-2) 抛: IndexOutOfBoundsException，消息 fromIndex < -1: -2
}
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.BitSet#previousClearBit}}

## 参见

- {{Jref java.util.BitSet#previousSetBit}} —— 向前找最近的 `true` 位
- {{Jref java.util.BitSet#nextClearBit}} —— 向后找下一个 `false` 位
- [`BitSet`](../index.md) —— 这个类型的全部成员
