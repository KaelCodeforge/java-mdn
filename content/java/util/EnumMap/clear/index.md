---
title: clear()
compat: java.util.EnumMap#clear
---

# clear()

```java
public void clear()
```

## 描述

`EnumMap` 的 **`clear`** 删除这张 map 中的全部映射，调用后大小为 `0`。

内部把存放值的数组整体清空，并把记录的空间计数归零，因此清空整张表的代价与容量（枚举常量总数）成正比，而不是与已有条目数成正比。清空后仍可继续用同一个键类型放入新映射。

## 返回值

没有返回值。

## 示例

<!-- doctest java/util/EnumMap/EnumMapBasics.java#clear -->
```java
EnumMap<Day, String> clearMap = new EnumMap<Day, String>(Day.class);
clearMap.put(Day.MON, "写代码");
clearMap.put(Day.TUE, "开会");
System.out.println("clear 前 size = " + clearMap.size());
// => clear 前 size = 2
clearMap.clear();
System.out.println("clear 后 size = " + clearMap.size());
// => clear 后 size = 0
System.out.println("clear 后 get(MON) = " + clearMap.get(Day.MON));
// => clear 后 get(MON) = null
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.EnumMap#clear}}

## 参见

- {{Jref java.util.EnumMap#remove}} —— 只删除一个键的映射
- {{Jref java.util.EnumMap#size}} —— 查看清空后的条目数
- [`EnumMap`](../index.md) —— 这个类型的全部成员
