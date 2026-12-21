---
title: size()
compat: java.util.Vector#size
---

# size()

```java
public int size()
```

## 描述

返回这个 `Vector` 中当前元素的个数。

它是逻辑大小，不等同于底层数组的容量 `capacity()`：容量是分配的空间，可能大于 `size()`。有效下标范围是 `0` 到 `size() - 1`。

## 返回值

返回 `int`，即当前元素数量，总是大于等于 `0`；向量为空时返回 `0`。

## 示例

<!-- doctest java/util/Vector/VectorOps.java#size-basic -->
```java
Vector<String> v22 = new Vector<>();
System.out.println("初始 size: " + v22.size());
// => 初始 size: 0
v22.add("a");
v22.add("b");
System.out.println("添加两个后 size: " + v22.size());
// => 添加两个后 size: 2
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.Vector#size}}

## 参见

- {{Jref java.util.Vector#isEmpty}} —— 等价于判断 `size() == 0`
- {{Jref java.util.Vector#capacity}} —— 底层数组的容量
- {{Jref java.util.Vector#setSize}} —— 直接修改大小
- [`Vector`](../index.md) —— 这个类型的全部成员
