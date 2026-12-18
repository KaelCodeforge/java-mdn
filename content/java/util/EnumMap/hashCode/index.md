---
title: hashCode()
compat: java.util.EnumMap#hashCode
---

# hashCode()

```java
public int hashCode()
```

## 描述

`EnumMap` 的 **`hashCode`** 返回这张 map 的哈希码，定义为所有条目哈希码之和。

单个条目的哈希码是「键的 `hashCode` 与值的 `hashCode` 异或」，所有条目的结果累加即得整张 map 的哈希值。这个定义与 `Map.hashCode` 的通用约定一致，所以内容相等的 `EnumMap`、`HashMap` 等得到相同的哈希码。空 map 的哈希码为 `0`。由于枚举常量的 `hashCode` 继承自 `Object`，同一个枚举常量在同一次运行中哈希值稳定，但不同运行之间不保证相同。

## 返回值

返回一个 `int`，等于 map 中各条目哈希码之和；没有条目时返回 `0`。

## 示例

<!-- doctest java/util/EnumMap/EnumMapBasics.java#hashCode-basic -->
```java
EnumMap<Day, String> h1 = new EnumMap<Day, String>(Day.class);
h1.put(Day.MON, "写代码");
EnumMap<Day, String> h2 = new EnumMap<Day, String>(Day.class);
h2.put(Day.MON, "写代码");
System.out.println("相等的 map 哈希相同 = " + (h1.hashCode() == h2.hashCode()));
// => 相等的 map 哈希相同 = true
System.out.println("空 map 的哈希 = " + new EnumMap<Day, String>(Day.class).hashCode());
// => 空 map 的哈希 = 0
h1.put(Day.TUE, "开会");
int expected = (Day.MON.hashCode() ^ "写代码".hashCode()) + (Day.TUE.hashCode() ^ "开会".hashCode());
System.out.println("等于各条目键值哈希异或之和 = " + (h1.hashCode() == expected));
// => 等于各条目键值哈希异或之和 = true
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.EnumMap#hashCode}}

## 参见

- {{Jref java.util.EnumMap#equals}} —— 映射内容是否相等
- [`EnumMap`](../index.md) —— 这个类型的全部成员
