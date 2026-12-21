---
title: values()
compat: java.util.WeakHashMap#values
---

# values()

```java
public Collection<V> values()
```

## 描述

返回本 map 中值的 `Collection` 视图。这个集合由 map 支撑（backed by the map）：对 map 的修改会反映到集合中，反之亦然。如果在遍历集合的过程中修改了 map（迭代器自身的 `remove` 操作除外），遍历结果未定义。

集合支持通过 `Iterator.remove`、`Collection.remove`、`removeAll`、`retainAll` 和 `clear` 删除元素，对应的操作会删除 map 中的相应映射；**不支持** `add` 和 `addAll`，调用会抛 `UnsupportedOperationException`。不同的键可以映射到相同的值，所以视图里允许重复元素；`contains(null)` 在存在值显式为 `null` 的映射时为 `true`。由于键是弱引用，某个键被回收后，它对应的值也会从视图中消失。

## 返回值

返回 `Collection<V>`：值的集合视图，**不是快照也不是独立副本**，其内容随 map 实时变化，可能包含重复值。

## 示例

<!-- doctest java/util/WeakHashMap/WeakHashMapBasics.java#values-view -->
```java
WeakHashMap<String, Integer> map = new WeakHashMap<String, Integer>();
map.put("甲", 1);
map.put("乙", 2);
Collection<Integer> values = map.values();
System.out.println("values size: " + values.size() + "，contains(1): " + values.contains(1));
// => values size: 2，contains(1): true
map.put("丙", 3);
System.out.println("map 新增后 values.contains(3): " + values.contains(3));
// => map 新增后 values.contains(3): true
System.out.println("values.remove(1) 返回: " + values.remove(1) + "，map.containsKey(甲): " + map.containsKey("甲"));
// => values.remove(1) 返回: true，map.containsKey(甲): false
try {
    values.add(9);
} catch (UnsupportedOperationException e) {
    System.out.println("values.add 抛: " + e.getClass().getSimpleName());
// => values.add 抛: UnsupportedOperationException
}
map.put("空", null);
System.out.println("显式 null 值时 values.contains(null): " + values.contains(null));
// => 显式 null 值时 values.contains(null): true
List<Integer> sorted = new ArrayList<Integer>();
for (Integer v : values) {
    if (v != null) {
        sorted.add(v);
    }
}
Collections.sort(sorted);
System.out.println("非 null 值排序: " + sorted);
// => 非 null 值排序: [2, 3]
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.WeakHashMap#values}}

## 参见

- {{Jref java.util.WeakHashMap#keySet}}：键的集合视图
- {{Jref java.util.WeakHashMap#entrySet}}：键值映射的集合视图
- {{Jref java.util.WeakHashMap#containsValue}}：判断某个值是否存在
- [`WeakHashMap`](../index.md)：这个类型的全部成员
