---
title: size()
compat: java.util.EnumMap#size
---

# size()

```java
public int size()
```

## 描述

`EnumMap` 的 **`size`** 返回这张 map 中键值映射的数量。

只有真正存在映射的键才计入大小：映射到 `null` 的键也算一条映射；用 `put` 覆盖已有键不会改变大小，只有新增键才会加一，`remove` 或 `clear` 会减少。该操作是常数时间。

## 返回值

返回当前键值映射的数量 `int`，空 map 返回 `0`。

## 示例

<!-- doctest java/util/EnumMap/EnumMapBasics.java#size-basic -->
```java
EnumMap<Day, Integer> s = new EnumMap<Day, Integer>(Day.class);
System.out.println("初始 size = " + s.size());
// => 初始 size = 0
s.put(Day.MON, 1);
s.put(Day.TUE, 2);
System.out.println("放两个键后 size = " + s.size());
// => 放两个键后 size = 2
s.put(Day.MON, 100);
System.out.println("覆盖已有键后 size = " + s.size());
// => 覆盖已有键后 size = 2
s.remove(Day.TUE);
System.out.println("删除一个键后 size = " + s.size());
// => 删除一个键后 size = 1
s.clear();
System.out.println("clear 后 size = " + s.size());
// => clear 后 size = 0
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.EnumMap#size}}

## 参见

- {{Jref java.util.EnumMap#clear}} —— 清空全部映射
- {{Jref java.util.EnumMap#remove}} —— 删除单个映射
- [`EnumMap`](../index.md) —— 这个类型的全部成员
