---
title: entrySet()
compat: java.util.WeakHashMap#entrySet
---

# entrySet()

```java
public Set<Map.Entry<K, V>> entrySet()
```

## 描述

返回本 map 中映射的 `Set` 视图。这个集合由 map 支撑（backed by the map）：对 map 的修改会反映到集合中，反之亦然。如果在遍历集合的过程中修改了 map（迭代器自身的 `remove` 操作，或对迭代器返回的映射条目调用 `setValue` 除外），遍历结果未定义。

集合支持通过 `Iterator.remove`、`Set.remove`、`removeAll`、`retainAll` 和 `clear` 删除元素，对应的操作会删除 map 中的映射；**不支持** `add` 和 `addAll`，调用会抛 `UnsupportedOperationException`。集合里的 `Map.Entry` 条目其 `setValue` 会写回 map。由于键是弱引用，迭代过程中已经被回收的条目会被跳过。

## 返回值

返回 `Set<Map.Entry<K, V>>`：映射的集合视图，**不是快照也不是独立副本**，其内容随 map 实时变化。集合里的每个条目都对应 map 中的一条映射。

## 示例

**视图随 map 变化，`setValue` 写回 map**

<!-- doctest java/util/WeakHashMap/WeakHashMapBasics.java#entrySet-view -->
```java
WeakHashMap<String, Integer> map = new WeakHashMap<String, Integer>();
map.put("甲", 1);
Set<Map.Entry<String, Integer>> entries = map.entrySet();
System.out.println("entrySet size: " + entries.size());
// => entrySet size: 1
Map.Entry<String, Integer> entry = entries.iterator().next();
System.out.println("单项 key=" + entry.getKey() + ", value=" + entry.getValue());
// => 单项 key=甲, value=1
System.out.println("setValue 返回旧值: " + entry.setValue(10) + "，map.get(甲): " + map.get("甲"));
// => setValue 返回旧值: 1，map.get(甲): 10
map.put("乙", 2);
System.out.println("map 新增后 entrySet.size: " + entries.size());
// => map 新增后 entrySet.size: 2
```
<!-- /doctest -->

**通过迭代器删除**

<!-- doctest java/util/WeakHashMap/WeakHashMapBasics.java#entrySet-remove -->
```java
WeakHashMap<String, Integer> map = new WeakHashMap<String, Integer>();
map.put("甲", 1);
map.put("乙", 2);
Iterator<Map.Entry<String, Integer>> it = map.entrySet().iterator();
Map.Entry<String, Integer> first = it.next();
String removedKey = first.getKey();
it.remove();
System.out.println("迭代器移除一个后 size: " + map.size() + "，该键还在吗: " + map.containsKey(removedKey));
// => 迭代器移除一个后 size: 1，该键还在吗: false
```
<!-- /doctest -->

**不支持添加**

<!-- doctest java/util/WeakHashMap/WeakHashMapBasics.java#entrySet-add-unsupported -->
```java
WeakHashMap<String, Integer> map = new WeakHashMap<String, Integer>();
map.put("甲", 1);
try {
    map.entrySet().add(new AbstractMap.SimpleEntry<String, Integer>("乙", 2));
} catch (UnsupportedOperationException e) {
    System.out.println("entrySet().add 抛: " + e.getClass().getSimpleName());
// => entrySet().add 抛: UnsupportedOperationException
}
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.WeakHashMap#entrySet}}

## 参见

- {{Jref java.util.WeakHashMap#keySet}}：键的集合视图
- {{Jref java.util.WeakHashMap#values}}：值的集合视图
- {{Jref java.util.WeakHashMap#forEach}}：遍历条目的另一种方式
- [`WeakHashMap`](../index.md)：这个类型的全部成员
