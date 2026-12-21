---
title: previousSetBit()
compat: java.util.BitSet#previousSetBit
---

# previousSetBit()

```java
public int previousSetBit(int fromIndex)
```

## 描述

`BitSet` 的 **`previousSetBit`** 返回从指定下标开始**向前**（包含该下标）遇到的最近的为 `true` 的位的下标。如果不存在这样的位，或者传入的起始下标是 `-1`，返回 `-1`。

要从高位到低位遍历位集中所有为 `true` 的位，可以按下面的循环写：

```java
for (int i = bs.length(); (i = bs.previousSetBit(i - 1)) >= 0; ) {
    // operate on index i here
}
```

## 参数

<dl class="api-list">
<dt><code>fromIndex</code></dt>
<dd>开始检查的下标（包含）；可以是 <code>-1</code>（此时直接返回 <code>-1</code>），但不能小于 <code>-1</code>。</dd>
</dl>

## 返回值

返回小于等于 `fromIndex` 的最近一个 `true` 位的下标（`int`）；不存在或 `fromIndex` 为 `-1` 时返回 `-1`。

## 异常

| 情况 | 抛出的异常 |
|---|---|
| `fromIndex` 小于 `-1` | `IndexOutOfBoundsException` |

## 示例

从已置位、未置位、超出范围、`0` 和 `-1` 开始查找，以及小于 `-1` 时的异常：

<!-- doctest java/util/BitSet/BitSetJob040.java#previousSetBit-basic -->
```java
BitSet ps = of(0, 1, 2, 5);
System.out.println("{0,1,2,5} previousSetBit(5) -> " + ps.previousSetBit(5));
// => {0,1,2,5} previousSetBit(5) -> 5
System.out.println("previousSetBit(4) -> " + ps.previousSetBit(4));
// => previousSetBit(4) -> 2
System.out.println("previousSetBit(100) -> " + ps.previousSetBit(100));
// => previousSetBit(100) -> 5
System.out.println("previousSetBit(0) -> " + ps.previousSetBit(0));
// => previousSetBit(0) -> 0
System.out.println("previousSetBit(-1) -> " + ps.previousSetBit(-1));
// => previousSetBit(-1) -> -1
try {
    ps.previousSetBit(-2);
} catch (IndexOutOfBoundsException e) {
    System.out.println("previousSetBit(-2) 抛: " + e.getClass().getSimpleName() + "，消息 " + e.getMessage());
// => previousSetBit(-2) 抛: IndexOutOfBoundsException，消息 fromIndex < -1: -2
}
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.BitSet#previousSetBit}}

## 参见

- {{Jref java.util.BitSet#nextSetBit}} —— 向后找下一个 `true` 位
- {{Jref java.util.BitSet#previousClearBit}} —— 向前找最近的 `false` 位
- {{Jref java.util.BitSet#length}} —— 从末尾开始遍历时常用的起点
- [`BitSet`](../index.md) —— 这个类型的全部成员
