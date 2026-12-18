---
title: SimpleImmutableEntry
compat: java.util.AbstractMap#SimpleImmutableEntry
---

# SimpleImmutableEntry

`AbstractMap.SimpleImmutableEntry` 是一个**不可变的键值对条目**：键和值都在构造时确定，之后不能修改。它实现了 `Map.Entry`，但不支持 `setValue` 方法；在需要返回键值映射的**线程安全快照**的方法里特别方便。

## 语法

```java
public static class SimpleImmutableEntry<K, V> implements java.util.Map$Entry<K, V>, java.io.Serializable
```

## 描述

`SimpleImmutableEntry` 与可变的 {{Jref java.util.AbstractMap#SimpleEntry}} 是一对：两者都实现了 `Map.Entry` 并且可序列化，相等性和哈希码的算法也相同，区别在于字段是否可变：

| | `SimpleImmutableEntry` | `SimpleEntry` |
|---|---|---|
| 键和值 | 都是 `final`，创建后不变 | 键不可变，值可用 `setValue` 修改 |
| `setValue` | 总是抛 `UnsupportedOperationException` | 替换值并返回旧值 |
| 适用场景 | 对外暴露的键值快照、并发共享 | 自定义 map 内部存储、需要改值 |

`SimpleImmutableEntry` 提供的成员：

- **构造器**：`SimpleImmutableEntry(K key, V value)` 直接指定键和值；`SimpleImmutableEntry(Map.Entry<? extends K, ? extends V> entry)` 读取另一个条目的键和值做一份快照，之后原条目怎么变都不影响它。
- **读取**：`getKey()` 返回键，`getValue()` 返回值。
- **修改**：`setValue(V value)` 始终抛出 `UnsupportedOperationException`，因为它实现的是不可变条目。
- **相等性**：`equals(Object o)` 在对方也是 `Map.Entry` 且键和值分别相等（`null` 安全）时返回 `true`，可以和任意 `Map.Entry` 实现比较；`hashCode()` 按 `(key == null ? 0 : key.hashCode()) ^ (value == null ? 0 : value.hashCode())` 计算；`toString()` 返回 `key + "=" + value`。

## 示例

**构造、读取与 `setValue` 抛异常**

<!-- doctest java/util/AbstractMap/AbstractMapEntries.java#SimpleImmutableEntry-basic -->
```java
SimpleImmutableEntry<String, Integer> immutable = new SimpleImmutableEntry<String, Integer>("a", 1);
System.out.println("key=" + immutable.getKey() + "，value=" + immutable.getValue() + "，toString: " + immutable);
// => key=a，value=1，toString: a=1
try {
    immutable.setValue(2);
} catch (UnsupportedOperationException e) {
    System.out.println("setValue 抛: " + e.getClass().getSimpleName() + "，消息: " + e.getMessage());
// => setValue 抛: UnsupportedOperationException，消息: null
}
System.out.println("值保持不变: " + immutable.getValue());
// => 值保持不变: 1
```
<!-- /doctest -->

**复制构造（快照）与相等性比较**

<!-- doctest java/util/AbstractMap/AbstractMapEntries.java#SimpleImmutableEntry-copy-and-compare -->
```java
SimpleImmutableEntry<String, Integer> snapshot = new SimpleImmutableEntry<String, Integer>(
        new SimpleEntry<String, Integer>("x", 10));
System.out.println("复制构造: " + snapshot);
// => 复制构造: x=10
System.out.println("与可变条目 equals: " + snapshot.equals(new SimpleEntry<String, Integer>("x", 10)));
// => 与可变条目 equals: true
System.out.println("hashCode: " + snapshot.hashCode());
// => hashCode: 114
SimpleImmutableEntry<String, Integer> sameImmutable = new SimpleImmutableEntry<String, Integer>("x", 10);
System.out.println("不可变条目之间 equals: " + snapshot.equals(sameImmutable) + "，hashCode 相同: " + (snapshot.hashCode() == sameImmutable.hashCode()));
// => 不可变条目之间 equals: true，hashCode 相同: true
System.out.println("与非 Entry 比较: " + snapshot.equals(map));
// => 与非 Entry 比较: false
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.AbstractMap#SimpleImmutableEntry}}

## 参见

- {{Jref java.util.AbstractMap#SimpleEntry}} —— 可变的同类条目
- [`Map.Entry`](../../Map/Entry/index.md) —— 条目接口的完整约定
- [`AbstractMap`](../index.md) —— 这个类型的全部成员
