---
title: EnumMap(...)
compat: java.util.EnumMap#constructors
---

# EnumMap(...)

```java
public EnumMap(Class<K> keyType)
public EnumMap(java.util.EnumMap<K, ? extends V> map)
public EnumMap(java.util.Map<K, ? extends V> map)
```

## 描述

`EnumMap` 有三个构造器，用来新建一张空表、从另一张 `EnumMap` 复制，或者从普通 `Map` 推断键类型后复制。

键类型在创建时就必须确定：要么直接传枚举类的 `Class` 对象，要么由已有映射里的键推断出来。`EnumMap` 内部用数组按枚举常量的序号存放值，所以键类型一经确定就不能再换。

## 参数

<dl class="api-list">
<dt><code>keyType</code></dt>
<dd>键的枚举类型的 <code>Class</code> 对象，例如 <code>Day.class</code>。不能为 <code>null</code>。</dd>
<dt><code>map</code></dt>
<dd>要复制的映射。传入 <code>EnumMap</code> 时沿用它的键类型并复制全部映射（包括值为 <code>null</code> 的映射）；传入普通 <code>Map</code> 时必须至少含一个映射，用第一个键的声明枚举类型作为键类型，再逐个复制条目。两种情况下 <code>map</code> 都不能为 <code>null</code>。</dd>
</dl>

## 返回值

没有返回值。

## 异常

| 情况 | 抛出的异常 |
|---|---|
| `keyType` 为 `null` | `NullPointerException` |
| 从普通 `Map` 构造，但该 `Map` 没有任何映射 | `IllegalArgumentException`（消息 `Specified map is empty`） |
| 传入的 `EnumMap` 或 `Map` 为 `null` | `NullPointerException` |

## 示例

<!-- doctest java/util/EnumMap/EnumMapBasics.java#constructors -->
```java
EnumMap<Day, String> empty = new EnumMap<Day, String>(Day.class);
System.out.println("按 keyType 新建, size = " + empty.size());
// => 按 keyType 新建, size = 0
EnumMap<Day, String> source = new EnumMap<Day, String>(Day.class);
source.put(Day.MON, "写代码");
EnumMap<Day, String> copied = new EnumMap<Day, String>(source);
System.out.println("从 EnumMap 复制, size = " + copied.size() + ", get(MON) = " + copied.get(Day.MON));
// => 从 EnumMap 复制, size = 1, get(MON) = 写代码
Map<Day, String> plain = new HashMap<Day, String>();
plain.put(Day.MON, "写代码");
plain.put(Day.TUE, "开会");
EnumMap<Day, String> fromMap = new EnumMap<Day, String>(plain);
System.out.println("从 Map 复制, size = " + fromMap.size() + ", get(TUE) = " + fromMap.get(Day.TUE));
// => 从 Map 复制, size = 2, get(TUE) = 开会
try {
    new EnumMap<Day, String>(new HashMap<Day, String>());
} catch (IllegalArgumentException e) {
    System.out.println("空 Map 构造抛 " + e.getClass().getSimpleName() + ": " + e.getMessage());
// => 空 Map 构造抛 IllegalArgumentException: Specified map is empty
}
try {
    new EnumMap<Day, String>((Class<Day>) null);
} catch (NullPointerException e) {
    System.out.println("keyType 为 null 抛 " + e.getClass().getSimpleName());
// => keyType 为 null 抛 NullPointerException
}
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.EnumMap#EnumMap-Class, java.util.EnumMap#EnumMap-EnumMapK-extendsV, java.util.EnumMap#EnumMap-MapK-extendsV}}

## 参见

- {{Jref java.util.EnumMap#put}} —— 向新表写入映射
- {{Jref java.util.EnumMap#putAll}} —— 批量复制映射
- [`EnumMap`](../index.md) —— 这个类型的全部成员
