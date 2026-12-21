---
title: clear()
compat: java.util.BitSet#clear
---

# clear()

```java
public void clear()
public void clear(int bitIndex)
public void clear(int fromIndex, int toIndex)
```

## 描述

`BitSet` 的 **`clear`** 把一个或多个位设为 `false`，共有三个重载：清空全部、清单个位、清一个区间。

- **`clear()`**：把当前位集中的所有位设为 `false`。调用后 `isEmpty()` 为 `true`，`length()` 为 0；已经分配的存储空间不一定会缩小，所以 `size()` 可能保持不变。
- **`clear(int bitIndex)`**：把下标为 `bitIndex` 的位设为 `false`。这个位本来没有置位，或者下标超出了当前已分配的存储范围时，调用不会产生任何变化。
- **`clear(int fromIndex, int toIndex)`**：把 `fromIndex`（含）到 `toIndex`（不含）之间的位设为 `false`。区间为空（`fromIndex == toIndex`）时什么也不做；`toIndex` 超过当前长度也是允许的，只会清掉实际存在的置位。

## 参数

<dl class="api-list">
<dt><code>bitIndex</code></dt>
<dd>要清除的单个位的下标，不能为负。</dd>
<dt><code>fromIndex</code></dt>
<dd>要清除的第一个位的下标（包含），不能为负。</dd>
<dt><code>toIndex</code></dt>
<dd>要清除的最后一个位之后的下标（不包含），不能为负，且不能小于 <code>fromIndex</code>。</dd>
</dl>

## 返回值

没有返回值。

## 异常

| 情况 | 抛出的异常 |
|---|---|
| `clear(int bitIndex)` 的 `bitIndex` 小于 0 | `IndexOutOfBoundsException` |
| `clear(int fromIndex, int toIndex)` 中 `fromIndex` 为负、`toIndex` 为负，或 `fromIndex` 大于 `toIndex` | `IndexOutOfBoundsException` |

## 示例

**清单个位、清区间、清空全部**

<!-- doctest java/util/BitSet/BitSetJob040.java#clear-basic -->
```java
BitSet c1 = of(0, 1, 2, 5);
c1.clear(1);
System.out.println("clear(1) -> " + c1);
// => clear(1) -> {0, 2, 5}
c1.clear(1);
System.out.println("再次 clear(1) 不变 -> " + c1);
// => 再次 clear(1) 不变 -> {0, 2, 5}
c1.clear(2, 6);
System.out.println("clear(2, 6) -> " + c1);
// => clear(2, 6) -> {0}
c1.set(100);
c1.clear(50, 200);
System.out.println("clear(50, 200) 越过末尾 -> " + c1);
// => clear(50, 200) 越过末尾 -> {0}
c1.clear();
System.out.println("clear() -> " + c1 + "，isEmpty=" + c1.isEmpty() + "，size=" + c1.size());
// => clear() -> {}，isEmpty=true，size=128
```
<!-- /doctest -->

**越界与非法区间**

<!-- doctest java/util/BitSet/BitSetJob040.java#clear-exceptions -->
```java
BitSet cEx = of(0, 1, 2);
try {
    cEx.clear(-1);
} catch (IndexOutOfBoundsException e) {
    System.out.println("clear(-1) 抛: " + e.getClass().getSimpleName() + "，消息 " + e.getMessage());
// => clear(-1) 抛: IndexOutOfBoundsException，消息 bitIndex < 0: -1
}
try {
    cEx.clear(3, 1);
} catch (IndexOutOfBoundsException e) {
    System.out.println("clear(3, 1) 抛: " + e.getClass().getSimpleName() + "，消息 " + e.getMessage());
// => clear(3, 1) 抛: IndexOutOfBoundsException，消息 fromIndex: 3 > toIndex: 1
}
try {
    cEx.clear(1, -2);
} catch (IndexOutOfBoundsException e) {
    System.out.println("clear(1, -2) 抛: " + e.getClass().getSimpleName() + "，消息 " + e.getMessage());
// => clear(1, -2) 抛: IndexOutOfBoundsException，消息 toIndex < 0: -2
}
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.BitSet#clear, java.util.BitSet#clear-int, java.util.BitSet#clear-int-int}}

## 参见

- {{Jref java.util.BitSet#set-int}} —— 把位设为 `true`
- {{Jref java.util.BitSet#flip-int}} —— 取反一个位
- {{Jref java.util.BitSet#andNot}} —— 用另一个位集做掩码清除
- [`BitSet`](../index.md) —— 这个类型的全部成员
