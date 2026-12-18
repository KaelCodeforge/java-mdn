---
title: keySet()
compat: java.util.EnumMap#keySet
---

# keySet()

```java
public Set<K> keySet()
```

## 描述

`EnumMap` 的 **`keySet`** 返回这张 map 中键的 `Set` 视图，遵守 `Map.keySet` 的通用约定。

返回集合的迭代器按键的自然顺序（枚举常量声明的顺序）遍历键，与插入顺序无关。视图与 map 双向联动：从集合中删除键会同时删除 map 里的映射，清空集合等同于清空 map；集合不支持添加操作，调用 `add` 会抛 `UnsupportedOperationException`。视图本身不含状态，所以多次调用返回同一个实例。

## 返回值

返回一个 `Set<K>` 视图，包含当前有映射的键（映射到 `null` 的键也在内）。

## 示例

<!-- doctest java/util/EnumMap/EnumMapBasics.java#keySet-basic -->
```java
EnumMap<Day, String> ks = new EnumMap<Day, String>(Day.class);
ks.put(Day.FRI, "发布");
ks.put(Day.MON, "写代码");
ks.put(Day.WED, "评审");
System.out.println("keySet = " + ks.keySet());
// => keySet = [MON, WED, FRI]
ks.keySet().remove(Day.WED);
System.out.println("从 keySet 删 WED 后 containsKey(WED) = " + ks.containsKey(Day.WED));
// => 从 keySet 删 WED 后 containsKey(WED) = false
System.out.println("删后 keySet = " + ks.keySet());
// => 删后 keySet = [MON, FRI]
try {
    ks.keySet().add(Day.THU);
} catch (UnsupportedOperationException e) {
    System.out.println("keySet 不支持 add: " + e.getClass().getSimpleName());
// => keySet 不支持 add: UnsupportedOperationException
}
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.EnumMap#keySet}}

## 参见

- {{Jref java.util.EnumMap#values}} —— 值的视图
- {{Jref java.util.EnumMap#entrySet}} —— 键值对的视图
- [`EnumMap`](../index.md) —— 这个类型的全部成员
