---
title: equals()
compat: java.util.EnumMap#equals
---

# equals()

```java
public boolean equals(Object object)
```

## 描述

`EnumMap` 的 **`equals`** 按 `Map.equals` 的约定比较映射内容：对方也是 map 且两张 map 表示相同的键值映射时返回 `true`。

比较只看映射内容，不看具体实现类，所以与内容相同的 `HashMap` 也相等。键用引用相等（枚举常量本身）匹配，值用 `equals` 比较；键显式映射为 `null` 与键不存在是两种不同状态，需要对方也把同一个键映射为 `null` 才相等。有一个特例：两张键类型不同的 `EnumMap` 都为空时，也视为相等。

## 参数

<dl class="api-list">
<dt><code>object</code></dt>
<dd>要与这张 map 比较相等性的对象；不是 <code>Map</code> 或为 <code>null</code> 时返回 <code>false</code>。</dd>
</dl>

## 返回值

如果指定对象与这张 map 表示相同的映射则返回 `true`，否则返回 `false`；同一个对象与自身比较总是返回 `true`。

## 示例

<!-- doctest java/util/EnumMap/EnumMapBasics.java#equals-basic -->
```java
EnumMap<Day, String> a = new EnumMap<Day, String>(Day.class);
a.put(Day.MON, "写代码");
EnumMap<Day, String> b = new EnumMap<Day, String>(Day.class);
b.put(Day.MON, "写代码");
Map<Day, String> hashMap = new HashMap<Day, String>();
hashMap.put(Day.MON, "写代码");
System.out.println("a.equals(b) = " + a.equals(b));
// => a.equals(b) = true
System.out.println("a.equals(hashMap) = " + a.equals(hashMap));
// => a.equals(hashMap) = true
b.put(Day.MON, "开会");
System.out.println("值不同后 a.equals(b) = " + a.equals(b));
// => 值不同后 a.equals(b) = false
System.out.println("a.equals(null) = " + a.equals(null));
// => a.equals(null) = false
System.out.println("a.equals(\"不是 map\") = " + a.equals("不是 map"));
// => a.equals("不是 map") = false
EnumMap<Color, String> emptyColor = new EnumMap<Color, String>(Color.class);
EnumMap<Day, String> emptyDay = new EnumMap<Day, String>(Day.class);
System.out.println("不同类型的空 EnumMap 相等 = " + emptyColor.equals(emptyDay));
// => 不同类型的空 EnumMap 相等 = true
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.EnumMap#equals}}

## 参见

- {{Jref java.util.EnumMap#hashCode}} —— 与 `equals` 配套的哈希值
- {{Jref java.util.Map#equals}} —— 通用的 map 相等约定
- [`EnumMap`](../index.md) —— 这个类型的全部成员
