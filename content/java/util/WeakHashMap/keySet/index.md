---
title: keySet()
compat: java.util.WeakHashMap#keySet
---

# keySet()

```java
public Set<K> keySet()
```

## 描述

返回本 map 中键的 `Set` 视图。这个集合由 map 支撑（backed by the map）：对 map 的修改会反映到集合中，反之亦然。如果在遍历集合的过程中修改了 map（迭代器自身的 `remove` 操作除外），遍历结果未定义。

集合支持通过 `Iterator.remove`、`Set.remove`、`removeAll`、`retainAll` 和 `clear` 删除元素，对应的操作会删除 map 中的映射；**不支持** `add` 和 `addAll`，调用会抛 `UnsupportedOperationException`。由于键是弱引用，某个键不再被外部强引用后，它会随垃圾回收从视图中消失，遍历时失效条目会被跳过。

## 返回值

返回 `Set<K>`：键的集合视图，**不是快照也不是独立副本**，其内容随 map 实时变化。不同键集合之间没有顺序保证。

## 示例

<!-- doctest java/util/WeakHashMap/WeakHashMapBasics.java#keySet-view -->
```java
WeakHashMap<String, Integer> map = new WeakHashMap<String, Integer>();
map.put("甲", 1);
map.put("乙", 2);
Set<String> keys = map.keySet();
System.out.println("keySet size: " + keys.size() + "，contains(甲): " + keys.contains("甲"));
// => keySet size: 2，contains(甲): true
System.out.println("keySet.remove(甲) 返回: " + keys.remove("甲") + "，map.containsKey(甲): " + map.containsKey("甲"));
// => keySet.remove(甲) 返回: true，map.containsKey(甲): false
map.put("丙", 3);
System.out.println("map 新增后 keys.contains(丙): " + keys.contains("丙"));
// => map 新增后 keys.contains(丙): true
try {
    keys.add("丁");
} catch (UnsupportedOperationException e) {
    System.out.println("keySet.add 抛: " + e.getClass().getSimpleName());
// => keySet.add 抛: UnsupportedOperationException
}
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.WeakHashMap#keySet}}

## 参见

- {{Jref java.util.WeakHashMap#values}}：值的集合视图
- {{Jref java.util.WeakHashMap#entrySet}}：键值映射的集合视图
- {{Jref java.util.WeakHashMap#containsKey}}：判断键是否存在
- [`WeakHashMap`](../index.md)：这个类型的全部成员
