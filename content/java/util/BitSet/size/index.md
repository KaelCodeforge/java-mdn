---
title: size()
compat: java.util.BitSet#size
---

# size()

```java
public int size()
```

## 描述

`BitSet` 的 **`size`** 返回这个位集当前实际用来表示位值所占用的**位数**（空间大小）。

位集中可表示的最大下标是 `size() - 1`。这个值与具体实现有关：它是内部存储分配的位数（按存储单位向上取整），可能大于逻辑上需要的位数。需要"最高置位下标加一"时用 `length()`，不要把 `size()` 当作元素个数。随着置位下标增大，位集按需扩容，`size()` 可能变大；`clear()` 只清除置位，通常不会把已分配的容量缩回去。

## 返回值

返回当前占用的位数（`int`），即可表示的最大下标加一。

## 示例

默认构造、指定初始容量、扩容后的 `size()`，以及与 `length()` 的对比：

<!-- doctest java/util/BitSet/BitSetJob040.java#size-basic -->
```java
BitSet sz = new BitSet();
System.out.println("new BitSet() size -> " + sz.size());
// => new BitSet() size -> 64
System.out.println("new BitSet(100) size -> " + new BitSet(100).size());
// => new BitSet(100) size -> 128
sz.set(200);
System.out.println("set(200) 后 size -> " + sz.size() + "，length -> " + sz.length());
// => set(200) 后 size -> 256，length -> 201
sz.clear();
System.out.println("clear() 后 size -> " + sz.size() + "，length -> " + sz.length());
// => clear() 后 size -> 256，length -> 0
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.BitSet#size}}

## 参见

- {{Jref java.util.BitSet#length}} —— 逻辑大小，与实现无关
- {{Jref java.util.BitSet#BitSet-int}} —— 构造时指定的初始大小
- [`BitSet`](../index.md) —— 这个类型的全部成员
