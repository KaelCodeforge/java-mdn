---
title: size()
compat: java.util.TreeSet#size
---

# size()

```java
public int size()
```

## 描述

`TreeSet` 的 **`size`** 返回集合中元素的个数（基数）。

## 返回值

返回当前集合包含的元素个数（`int`）。新建的空集合返回 0；重复添加已存在的元素不会让计数增加；移除或清空后计数相应减少。判断是否为空用 `isEmpty()` 语义更直接。

## 示例

**元素计数**

<!-- doctest java/util/TreeSet/TreeSetJob043.java#size-basic -->
```java
TreeSet<String> sized = new TreeSet<>();
System.out.println("初始 size -> " + sized.size());
// => 初始 size -> 0
sized.add("a");
sized.add("b");
sized.add("a");
System.out.println("加 3 次（1 次重复）后 size -> " + sized.size());
// => 加 3 次（1 次重复）后 size -> 2
sized.remove("a");
System.out.println("移除 1 个后 size -> " + sized.size());
// => 移除 1 个后 size -> 1
sized.clear();
System.out.println("清空后 size -> " + sized.size());
// => 清空后 size -> 0
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.TreeSet#size}}

## 参见

- {{Jref java.util.TreeSet#isEmpty}} —— 是否为空
- {{Jref java.util.TreeSet#add}} —— 加入元素后计数变化
- {{Jref java.util.TreeSet#clear}} —— 清空集合
- [`TreeSet`](../index.md) —— 这个类型的全部成员
