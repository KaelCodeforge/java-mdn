---
title: Entry
compat: java.util.Map#Entry
---

# Entry

`Map.Entry` 是 `Map` 里声明的嵌套接口，代表一个**键值对映射**：`entrySet()` 返回的集合视图里，每个元素都是 `Map.Entry`。

## 语法

```java
public static interface Entry<K, V>
```

## 描述

`Map.entrySet` 方法返回这个映射的集合视图，其元素类型就是 `Map.Entry<K, V>`。获得单个 `Map.Entry` 引用的**唯一**途径，是遍历 `entrySet()` 视图的迭代器。

这些 `Map.Entry` 对象**只在迭代期间有效**：更严格地说，如果迭代器返回某个条目之后底层 map 被修改（通过该条目自己的 `setValue` 修改除外），则这个条目的行为是未定义的。

每个条目提供三个核心操作：`getKey` 取键，`getValue` 取值，`setValue` 替换当前条目的值并**写回底层 map**。`equals` 与 `hashCode` 按“键和值分别相等”定义，因此不同 `Map` 实现产生的条目可以正确比较；条目 `e` 的哈希值定义为 `(e.getKey()==null ? 0 : e.getKey().hashCode()) ^ (e.getValue()==null ? 0 : e.getValue().hashCode())`。

接口还提供了四个静态工厂方法，用来生成按条目比较的比较器，配合排序使用：`comparingByKey()` 按键的自然顺序，`comparingByValue()` 按值的自然顺序，`comparingByKey(Comparator)` 和 `comparingByValue(Comparator)` 按给定的比较器。前两个在遇到 `null` 键或值时抛出 `NullPointerException`；后两个返回的比较器在原比较器可序列化时也可序列化。

## 示例

<!-- doctest java/util/Map/MapJob044.java#Entry-basic -->
```java
Map<String, Integer> scores = new LinkedHashMap<>();
scores.put("alice", 90);
scores.put("bob", 80);
StringBuilder listing = new StringBuilder();
for (Map.Entry<String, Integer> entry : scores.entrySet()) {
    if (listing.length() > 0) {
        listing.append(", ");
    }
    listing.append(entry.getKey()).append("=").append(entry.getValue());
}
System.out.println("entrySet -> " + listing);
// => entrySet -> alice=90, bob=80
Map.Entry<String, Integer> first = scores.entrySet().iterator().next();
System.out.println("setValue 返回旧值 -> " + first.setValue(95));
// => setValue 返回旧值 -> 90
System.out.println("写回 map -> " + scores.get("alice"));
// => 写回 map -> 95
List<Map.Entry<String, Integer>> byValue = new ArrayList<>(scores.entrySet());
byValue.sort(Map.Entry.comparingByValue());
System.out.println("按值升序第一个 -> " + byValue.get(0).getKey());
// => 按值升序第一个 -> bob
List<Map.Entry<String, Integer>> byKeyDesc = new ArrayList<>(scores.entrySet());
byKeyDesc.sort(Map.Entry.comparingByKey(Collections.reverseOrder()));
System.out.println("按键降序第一个 -> " + byKeyDesc.get(0).getKey());
// => 按键降序第一个 -> bob
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.Map#Entry}}

## 参见

- {{Jref java.util.Map#entrySet}} —— 取得全部键值对的集合视图
- {{Jref java.util.Map#forEach}} —— 用 lambda 直接消费每个键值对
- {{Jref java.util.Map#keySet}} —— 只遍历键的集合视图
- [`Map`](../index.md) —— 这个接口的全部成员
