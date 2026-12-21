---
title: flip()
compat: java.util.BitSet#flip
---

# flip()

```java
public void flip(int bitIndex)
public void flip(int fromIndex, int toIndex)
```

## 描述

`BitSet` 的 **`flip`** 把指定位置的位取反：原来是 `true` 变 `false`，原来是 `false`（包括尚未分配、视为 `false` 的位）变 `true`。共有两个重载：单个位与一个区间。

- **`flip(int bitIndex)`**：把下标为 `bitIndex` 的位设为它当前值的补。
- **`flip(int fromIndex, int toIndex)`**：把 `fromIndex`（含）到 `toIndex`（不含）之间的每一位都取反。区间为空（`fromIndex == toIndex`）时什么也不做。

两个重载都原地修改当前位集。

## 参数

<dl class="api-list">
<dt><code>bitIndex</code></dt>
<dd>要取反的单个位的下标，不能为负。</dd>
<dt><code>fromIndex</code></dt>
<dd>要取反的第一个位的下标（包含），不能为负。</dd>
<dt><code>toIndex</code></dt>
<dd>要取反的最后一个位之后的下标（不包含），不能为负，且不能小于 <code>fromIndex</code>。</dd>
</dl>

## 返回值

没有返回值。

## 异常

| 情况 | 抛出的异常 |
|---|---|
| `flip(int bitIndex)` 的 `bitIndex` 小于 0 | `IndexOutOfBoundsException` |
| `flip(int fromIndex, int toIndex)` 中 `fromIndex` 为负、`toIndex` 为负，或 `fromIndex` 大于 `toIndex` | `IndexOutOfBoundsException` |

## 示例

**翻转单个位（无论原来是否置位）与翻转区间**

<!-- doctest java/util/BitSet/BitSetJob040.java#flip-basic -->
```java
BitSet flip = of(0, 2);
flip.flip(0);
System.out.println("{0,2} flip(0) -> " + flip);
// => {0,2} flip(0) -> {2}
flip.flip(3);
System.out.println("再 flip(3)（原本未设置）-> " + flip);
// => 再 flip(3)（原本未设置）-> {2, 3}
BitSet rangeFlip = of(0, 1, 5);
rangeFlip.flip(1, 4);
System.out.println("{0,1,5} flip(1, 4) -> " + rangeFlip);
// => {0,1,5} flip(1, 4) -> {0, 2, 3, 5}
rangeFlip.flip(2, 2);
System.out.println("flip(2, 2) 空区间不变 -> " + rangeFlip);
// => flip(2, 2) 空区间不变 -> {0, 2, 3, 5}
```
<!-- /doctest -->

**越界与非法区间**

<!-- doctest java/util/BitSet/BitSetJob040.java#flip-exceptions -->
```java
BitSet flipEx = of(0);
try {
    flipEx.flip(-1);
} catch (IndexOutOfBoundsException e) {
    System.out.println("flip(-1) 抛: " + e.getClass().getSimpleName() + "，消息 " + e.getMessage());
// => flip(-1) 抛: IndexOutOfBoundsException，消息 bitIndex < 0: -1
}
try {
    flipEx.flip(4, 2);
} catch (IndexOutOfBoundsException e) {
    System.out.println("flip(4, 2) 抛: " + e.getClass().getSimpleName() + "，消息 " + e.getMessage());
// => flip(4, 2) 抛: IndexOutOfBoundsException，消息 fromIndex: 4 > toIndex: 2
}
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.BitSet#flip-int, java.util.BitSet#flip-int-int}}

## 参见

- {{Jref java.util.BitSet#set-int}} —— 把位设成固定值
- {{Jref java.util.BitSet#clear-int}} —— 把位清零
- {{Jref java.util.BitSet#get-int}} —— 读取某一位的当前值
- [`BitSet`](../index.md) —— 这个类型的全部成员
