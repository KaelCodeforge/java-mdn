---
title: set()
compat: java.util.BitSet#set
---

# set()

```java
public void set(int bitIndex)
public void set(int bitIndex, boolean value)
public void set(int fromIndex, int toIndex)
public void set(int fromIndex, int toIndex, boolean value)
```

## 描述

`BitSet` 的 **`set`** 把一个或一段位设为 `true`（或指定的布尔值），共有四个重载：设单个位、设单个位并指定值、设一个区间为 `true`、设一个区间并指定值。

- **`set(int bitIndex)`**：把下标为 `bitIndex` 的位设为 `true`。
- **`set(int bitIndex, boolean value)`**：把下标为 `bitIndex` 的位设为 `value`；`value` 为 `false` 时等价于清除该位。
- **`set(int fromIndex, int toIndex)`**：把 `fromIndex`（含）到 `toIndex`（不含）之间的位设为 `true`。
- **`set(int fromIndex, int toIndex, boolean value)`**：把区间内的位设为 `value`；`value` 为 `false` 时等价于清除该区间。

四个重载都原地修改当前位集。区间为空（`fromIndex == toIndex`）时什么也不做；设置超出当前长度的位会按需扩展位集。

## 参数

<dl class="api-list">
<dt><code>bitIndex</code></dt>
<dd>要设置的单个位的下标，不能为负。</dd>
<dt><code>value</code></dt>
<dd>要写入的布尔值：<code>true</code> 置位，<code>false</code> 清零。</dd>
<dt><code>fromIndex</code></dt>
<dd>要设置的第一个位的下标（包含），不能为负。</dd>
<dt><code>toIndex</code></dt>
<dd>要设置的最后一个位之后的下标（不包含），不能为负，且不能小于 <code>fromIndex</code>。</dd>
</dl>

## 返回值

没有返回值。

## 异常

| 情况 | 抛出的异常 |
|---|---|
| 单下标重载的 `bitIndex` 小于 0 | `IndexOutOfBoundsException` |
| 区间重载中 `fromIndex` 为负、`toIndex` 为负，或 `fromIndex` 大于 `toIndex` | `IndexOutOfBoundsException` |

## 示例

**设置单个位、指定值以及设置区间**

<!-- doctest java/util/BitSet/BitSetJob040.java#set-basic -->
```java
BitSet set = new BitSet();
set.set(3);
System.out.println("set(3) -> " + set);
// => set(3) -> {3}
set.set(3, false);
System.out.println("set(3, false) -> " + set);
// => set(3, false) -> {}
set.set(5, true);
System.out.println("set(5, true) -> " + set);
// => set(5, true) -> {5}
set.set(1, 4);
System.out.println("set(1, 4) -> " + set);
// => set(1, 4) -> {1, 2, 3, 5}
set.set(0, 6, false);
System.out.println("set(0, 6, false) -> " + set);
// => set(0, 6, false) -> {}
set.set(2, 2);
System.out.println("set(2, 2) 空区间不变 -> " + set);
// => set(2, 2) 空区间不变 -> {}
```
<!-- /doctest -->

**越界下标与非法区间**

<!-- doctest java/util/BitSet/BitSetJob040.java#set-exceptions -->
```java
BitSet setEx = new BitSet();
try {
    setEx.set(-1);
} catch (IndexOutOfBoundsException e) {
    System.out.println("set(-1) 抛: " + e.getClass().getSimpleName() + "，消息 " + e.getMessage());
// => set(-1) 抛: IndexOutOfBoundsException，消息 bitIndex < 0: -1
}
try {
    setEx.set(3, 1);
} catch (IndexOutOfBoundsException e) {
    System.out.println("set(3, 1) 抛: " + e.getClass().getSimpleName() + "，消息 " + e.getMessage());
// => set(3, 1) 抛: IndexOutOfBoundsException，消息 fromIndex: 3 > toIndex: 1
}
try {
    setEx.set(1, -2, true);
} catch (IndexOutOfBoundsException e) {
    System.out.println("set(1, -2, true) 抛: " + e.getClass().getSimpleName() + "，消息 " + e.getMessage());
// => set(1, -2, true) 抛: IndexOutOfBoundsException，消息 toIndex < 0: -2
}
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.BitSet#set-int, java.util.BitSet#set-int-boolean, java.util.BitSet#set-int-int, java.util.BitSet#set-int-int-boolean}}

## 参见

- {{Jref java.util.BitSet#clear-int}} —— 把位设为 `false`
- {{Jref java.util.BitSet#flip-int}} —— 取反
- {{Jref java.util.BitSet#get-int}} —— 读取位的值
- [`BitSet`](../index.md) —— 这个类型的全部成员
