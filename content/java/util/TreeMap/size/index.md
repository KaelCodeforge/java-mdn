---
title: size()
compat: java.util.TreeMap#size
---

# size()

```java
public int size()
```

## 描述

`TreeMap` 的 **`size()`** 返回 map 中键值对映射的数量。每次新增一个键或删除一个键都会让计数变化；用相同的键覆盖已有值不算新增，数量不变。

## 返回值

返回类型是 `int`：当前 map 中的键值对数量；空 map 返回 `0`。map 的条目不可能超过 `Integer.MAX_VALUE`，接口约定超出时返回 `Integer.MAX_VALUE`。

## 示例

新增、覆盖、删除后的条目数：

<!-- doctest java/util/TreeMap/TreeMapNavigable.java#size-basic -->
```java
TreeMap<String, Integer> sizeMap = new TreeMap<String, Integer>();
System.out.println("新建时 size -> " + sizeMap.size());
// => 新建时 size -> 0
sizeMap.put("a", 1);
sizeMap.put("b", 2);
sizeMap.put("a", 3);
System.out.println("put 三次（其中一次覆盖已有 key）后 size -> " + sizeMap.size());
// => put 三次（其中一次覆盖已有 key）后 size -> 2
sizeMap.remove("b");
System.out.println("remove 一个后 size -> " + sizeMap.size());
// => remove 一个后 size -> 1
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.TreeMap#size}}

## 参见

- {{Jref java.util.AbstractMap#isEmpty}}：判断是否为空（`size() == 0`）
- {{Jref java.util.TreeMap#put}}：新增或覆盖映射
- {{Jref java.util.TreeMap#remove}}：删除映射
- [`TreeMap`](../index.md)：这个类型的全部成员
