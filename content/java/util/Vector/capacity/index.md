---
title: capacity()
compat: java.util.Vector#capacity
---

# capacity()

```java
public int capacity()
```

## 描述

`Vector.capacity()` 返回这个 `Vector` 当前的容量，也就是内部数据数组 `elementData` 的长度。

容量是底层数组能装多少元素的「天花板」，`size()` 是实际装了几个元素。容量总是大于或等于 `size()`；往表里加元素使大小超过容量时，容量会按 `capacityIncrement` 增长（增量为 0 或负数时翻倍）。

## 返回值

返回 `int`：当前容量，即内部数据数组的长度。刚用无参构造器创建的 `Vector` 容量是 `10`，即使里面一个元素也没有；`new Vector<>(3)` 的容量是 `3`。容量不会自己缩小，删除元素后它保持不变。

## 示例

<!-- doctest java/util/Vector/VectorJob017.java#capacity -->
```java
Vector<String> cap = new Vector<String>(5);
System.out.println("初始 capacity=" + cap.capacity() + "，size=" + cap.size());
// => 初始 capacity=5，size=0
for (int i = 1; i <= 6; i++) {
    cap.add("项" + i);
}
System.out.println("加了 6 个后: size=" + cap.size() + "，capacity=" + cap.capacity());
// => 加了 6 个后: size=6，capacity=10
Vector<String> fixed = new Vector<String>(1, 3);
for (int i = 1; i <= 4; i++) {
    fixed.add("项" + i);
}
System.out.println("初始 1、增量 3，放 4 个后: capacity=" + fixed.capacity());
// => 初始 1、增量 3，放 4 个后: capacity=4
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.Vector#capacity}}

## 参见

- {{Jref java.util.Vector#ensureCapacity}} —— 提前把容量撑到至少指定值
- {{Jref java.util.Vector#trimToSize}} —— 把容量缩到与 size 相等
- {{Jref java.util.Vector#size}} —— 实际元素个数
- {{Jref java.util.Vector#elementData}} —— 容量就是它的长度
- [`Vector`](../index.md) —— 这个类型的全部成员
