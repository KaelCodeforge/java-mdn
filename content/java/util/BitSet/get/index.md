---
title: get()
compat: java.util.BitSet#get
---

# get()

```java
public boolean get(int bitIndex)
public BitSet get(int fromIndex, int toIndex)
```

## 描述

`BitSet` 的 **`get`** 读取位的值。两个重载分别返回单个位的布尔值，以及把一段位截取出来组成一个新位集。

- **`get(int bitIndex)`**：返回下标为 `bitIndex` 的位的值。该位当前已置位时返回 `true`，否则返回 `false`。下标超出当前已分配的存储范围时也返回 `false`，不会抛越界异常；只有负数下标才会抛异常。
- **`get(int fromIndex, int toIndex)`**：返回一个新的 `BitSet`，由当前位集从 `fromIndex`（含）到 `toIndex`（不含）之间的位组成。新位集中的下标 `0` 对应当前位集的 `fromIndex`，下标 `k` 对应当前位集的 `fromIndex + k`。当前位集不会被修改；区间内没有置位或区间为空时返回一个空位集。`toIndex` 超过当前长度时，超出部分本来就是 `false`，不影响结果。

## 参数

<dl class="api-list">
<dt><code>bitIndex</code></dt>
<dd>要读取的单个位的下标，不能为负。</dd>
<dt><code>fromIndex</code></dt>
<dd>要包含的第一个位的下标（包含），不能为负。</dd>
<dt><code>toIndex</code></dt>
<dd>要包含的最后一个位之后的下标（不包含），不能为负，且不能小于 <code>fromIndex</code>。</dd>
</dl>

## 返回值

- `get(int bitIndex)`：返回该位的当前值（`boolean`）；未置位或超出当前长度返回 `false`。
- `get(int fromIndex, int toIndex)`：返回一个新的 `BitSet`，包含区间内的位并左移到从下标 0 开始；原对象不变（返回的永远是新对象，即使区间为空）。

## 异常

| 情况 | 抛出的异常 |
|---|---|
| `get(int bitIndex)` 的 `bitIndex` 小于 0 | `IndexOutOfBoundsException` |
| `get(int fromIndex, int toIndex)` 中 `fromIndex` 为负、`toIndex` 为负，或 `fromIndex` 大于 `toIndex` | `IndexOutOfBoundsException` |

## 示例

**读取单个位（包括超出当前长度的下标）**

<!-- doctest java/util/BitSet/BitSetJob040.java#get-basic -->
```java
BitSet get = of(0, 2, 5);
System.out.println("{0,2,5} get(2) -> " + get.get(2));
// => {0,2,5} get(2) -> true
System.out.println("{0,2,5} get(3) -> " + get.get(3));
// => {0,2,5} get(3) -> false
System.out.println("超出当前长度的 get(100) -> " + get.get(100));
// => 超出当前长度的 get(100) -> false
try {
    get.get(-1);
} catch (IndexOutOfBoundsException e) {
    System.out.println("get(-1) 抛: " + e.getClass().getSimpleName() + "，消息 " + e.getMessage());
// => get(-1) 抛: IndexOutOfBoundsException，消息 bitIndex < 0: -1
}
```
<!-- /doctest -->

**截取一段位组成新位集**

<!-- doctest java/util/BitSet/BitSetJob040.java#get-range -->
```java
BitSet src = of(0, 1, 2, 5);
BitSet slice = src.get(1, 4);
System.out.println("{0,1,2,5} get(1, 4) -> " + slice + "（原 bit1、bit2 落到结果的 bit0、bit1）");
// => {0,1,2,5} get(1, 4) -> {0, 1}（原 bit1、bit2 落到结果的 bit0、bit1）
System.out.println("原对象不变 -> " + src + "，新对象=" + (slice != src));
// => 原对象不变 -> {0, 1, 2, 5}，新对象=true
System.out.println("get(10, 20) -> " + src.get(10, 20) + "，isEmpty=" + src.get(10, 20).isEmpty());
// => get(10, 20) -> {}，isEmpty=true
System.out.println("get(4, 100) toIndex 截断到 length -> " + src.get(4, 100));
// => get(4, 100) toIndex 截断到 length -> {1}
try {
    src.get(4, 2);
} catch (IndexOutOfBoundsException e) {
    System.out.println("get(4, 2) 抛: " + e.getClass().getSimpleName() + "，消息 " + e.getMessage());
// => get(4, 2) 抛: IndexOutOfBoundsException，消息 fromIndex: 4 > toIndex: 2
}
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.BitSet#get-int, java.util.BitSet#get-int-int}}

## 参见

- {{Jref java.util.BitSet#set-int}} —— 写入单个位
- {{Jref java.util.BitSet#nextSetBit}} —— 从某个下标开始找下一个置位
- {{Jref java.util.BitSet#clone}} —— 复制整个位集
- [`BitSet`](../index.md) —— 这个类型的全部成员
