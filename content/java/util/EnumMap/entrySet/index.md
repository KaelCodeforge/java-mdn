---
title: entrySet()
compat: java.util.EnumMap#entrySet
---

# entrySet()

```java
public Set<Map.Entry<K, V>> entrySet()
```

## 描述

`EnumMap` 的 **`entrySet`** 返回这张 map 所包含映射的 `Set` 视图，遵守 `Map.entrySet` 的通用约定。

返回的集合的迭代器按键的自然顺序（枚举常量声明的顺序）返回条目，与插入顺序无关。这个视图与 map 双向联动：通过条目调用 `setValue` 会写回 map，从集合中删除条目也会从 map 中删除对应映射。集合本身不支持新增条目，清空集合等同于清空 map。

## 返回值

返回一个 `Set<Map.Entry<K, V>>` 视图；多次调用返回同一个视图实例，在其中能看到 map 之后发生的修改。

## 示例

**按自然顺序遍历、改值与删条目**

<!-- doctest java/util/EnumMap/EnumMapBasics.java#entrySet-order -->
```java
EnumMap<Day, String> es = new EnumMap<Day, String>(Day.class);
es.put(Day.FRI, "发布");
es.put(Day.MON, "写代码");
es.put(Day.WED, "评审");
for (Map.Entry<Day, String> entry : es.entrySet()) {
    System.out.println("条目 " + entry.getKey() + " = " + entry.getValue());
// => 条目 MON = 写代码
}
Map.Entry<Day, String> first = es.entrySet().iterator().next();
first.setValue("新计划");
System.out.println("通过条目改值后 get(MON) = " + es.get(Day.MON));
// => 条目 WED = 评审
es.entrySet().remove(first);
System.out.println("删除条目后 size = " + es.entrySet().size() + ", containsKey(MON) = " + es.containsKey(Day.MON));
// => 条目 FRI = 发布
// => 通过条目改值后 get(MON) = 新计划
// => 删除条目后 size = 2, containsKey(MON) = false
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.EnumMap#entrySet}}

## 参见

- {{Jref java.util.EnumMap#keySet}} —— 只看键的视图
- {{Jref java.util.EnumMap#values}} —— 只看值的视图
- [`EnumMap`](../index.md) —— 这个类型的全部成员
