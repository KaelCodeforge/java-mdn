---
title: SimpleEntry
compat: java.util.AbstractMap#SimpleEntry
---

# SimpleEntry

`AbstractMap.SimpleEntry` 是一个**可变的键值对条目**：维护一个键和一个值，值可以通过 `setValue` 方法修改。它实现了 `Map.Entry`，方便在编写自定义 map 时直接用它保存映射，或者把 `Map.entrySet().toArray()` 的结果返回为 `SimpleEntry` 数组。

## 语法

```java
public static class SimpleEntry<K, V> implements java.util.Map.Entry<K, V>, java.io.Serializable
```

## 描述

`Map.Entry` 只规定按键值对读写，不提供具体实现；`SimpleEntry` 是 `AbstractMap` 附带的现成实现之一，与不可变的 {{Jref java.util.AbstractMap#SimpleImmutableEntry}} 一一对应。两者的差别在于：

| | `SimpleEntry` | `SimpleImmutableEntry` |
|---|---|---|
| 值的可变性 | 可用 `setValue` 修改 | 不可修改，`setValue` 抛 `UnsupportedOperationException` |
| 适用场景 | 自定义 map 内部的条目存储、需要临时改值的键值对 | 方法返回线程安全的键值对快照 |

`SimpleEntry` 提供的成员：

- **构造器**：`SimpleEntry(K key, V value)` 直接指定键和值；`SimpleEntry(Map.Entry<? extends K, ? extends V> entry)` 复制另一个条目的键和值（此后两者互不影响）。
- **读取**：`getKey()` 返回键，`getValue()` 返回值。
- **修改**：`setValue(V value)` 用新值替换当前值，并返回**旧值**。它只修改当前条目自身字段，不会写回任何 map；把条目存进 map 后，应通过 map 的操作或迭代器获得的条目去修改，才能保证 map 的内部状态一致。
- **相等性**：`equals(Object o)` 在对方也是 `Map.Entry` 且键和值分别相等（`null` 安全）时返回 `true`，因此可以和任意 `Map.Entry` 实现比较；`hashCode()` 按 `(key == null ? 0 : key.hashCode()) ^ (value == null ? 0 : value.hashCode())` 计算；`toString()` 返回 `key + "=" + value`。

`SimpleEntry` 实现了 `Serializable`，但键和值是否可序列化取决于实际存放的对象。

## 示例

**构造、读写与 `setValue`**

<!-- doctest java/util/AbstractMap/AbstractMapEntries.java#SimpleEntry-basic -->
```java
SimpleEntry<String, Integer> entry = new SimpleEntry<String, Integer>("a", 1);
System.out.println("key=" + entry.getKey() + "，value=" + entry.getValue());
// => key=a，value=1
System.out.println("setValue 返回旧值: " + entry.setValue(2) + "，新值: " + entry.getValue());
// => setValue 返回旧值: 1，新值: 2
System.out.println("toString: " + entry);
// => toString: a=2
```
<!-- /doctest -->

**复制构造、相等性与哈希码**

<!-- doctest java/util/AbstractMap/AbstractMapEntries.java#SimpleEntry-copy-and-compare -->
```java
Map<String, Integer> map = new LinkedHashMap<String, Integer>();
map.put("x", 10);
Map.Entry<String, Integer> original = map.entrySet().iterator().next();
SimpleEntry<String, Integer> copied = new SimpleEntry<String, Integer>(original);
System.out.println("复制构造: " + copied + "，与原始条目 equals: " + copied.equals(original));
// => 复制构造: x=10，与原始条目 equals: true
SimpleEntry<String, Integer> same = new SimpleEntry<String, Integer>("x", 10);
System.out.println("equals: " + copied.equals(same) + "，hashCode 相同: " + (copied.hashCode() == same.hashCode()));
// => equals: true，hashCode 相同: true
System.out.println("hashCode 公式: " + ("x".hashCode() ^ Integer.valueOf(10).hashCode()));
// => hashCode 公式: 114
SimpleEntry<String, Integer> nulls = new SimpleEntry<String, Integer>(null, null);
System.out.println("null 键值 hashCode: " + nulls.hashCode() + "，toString: " + nulls);
// => null 键值 hashCode: 0，toString: null=null
System.out.println("与非 Entry 比较: " + copied.equals("x=10"));
// => 与非 Entry 比较: false
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.AbstractMap#SimpleEntry}}

## 参见

- {{Jref java.util.AbstractMap#SimpleImmutableEntry}} —— 不可变的同类条目
- [`Map.Entry`](../../Map/Entry/index.md) —— 条目接口的完整约定
- [`AbstractMap`](../index.md) —— 这个类型的全部成员
