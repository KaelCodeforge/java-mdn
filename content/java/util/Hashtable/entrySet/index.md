---
title: entrySet()
compat: java.util.Hashtable#entrySet
---

# entrySet()

```java
public Set<Map.Entry<K, V>> entrySet()
```

## 描述

`Hashtable` 的 **`entrySet()`** 方法返回此映射中全部映射关系的 `Set` 视图。这个集合由哈希表本身支持：对表的修改会反映到集合中，反之亦然。

如果在迭代集合的过程中修改映射（除非通过迭代器自己的 `remove` 方法，或通过迭代器返回的映射条目的 `setValue` 方法），迭代结果是未定义的。集合支持通过 `Iterator.remove`、`Set.remove`、`removeAll`、`retainAll` 和 `clear` 删除元素，这些操作会删除对应的映射；不支持 `add` 或 `addAll` 操作。

## 返回值

返回此哈希表中全部映射的 `Set<Map.Entry<K, V>>` 视图，从不返回 `null`。视图共享表的数据，元素的遍历顺序未指定。

## 示例

**遍历映射并观察视图同步**

<!-- doctest java/util/Hashtable/HashtableJob036Members.java#entrySet-view -->
```java
Hashtable<String, Integer> table16 = new Hashtable<String, Integer>();
table16.put("b", 2);
table16.put("a", 1);
TreeMap<String, Integer> sorted = new TreeMap<String, Integer>();
for (Map.Entry<String, Integer> e : table16.entrySet()) {
    sorted.put(e.getKey(), e.getValue());
}
System.out.println("entrySet 排序后 -> " + sorted);
// => entrySet 排序后 -> {a=1, b=2}
table16.put("c", 3);
System.out.println("对 map 新增后 entrySet.size() 同步变为 -> " + table16.entrySet().size());
// => 对 map 新增后 entrySet.size() 同步变为 -> 3
```
<!-- /doctest -->

**通过条目修改和删除映射**

<!-- doctest java/util/Hashtable/HashtableJob036Members.java#entrySet-modify -->
```java
Hashtable<String, Integer> table17 = new Hashtable<String, Integer>();
table17.put("a", 1);
table17.put("b", 2);
for (Map.Entry<String, Integer> e : table17.entrySet()) {
    if (e.getKey().equals("a")) {
        e.setValue(100);
    }
}
System.out.println("entrySet 里 setValue 后 table.get(\"a\") -> " + table17.get("a"));
// => entrySet 里 setValue 后 table.get("a") -> 100
table17.entrySet().remove(new java.util.AbstractMap.SimpleEntry<String, Integer>("b", 2));
System.out.println("从 entrySet 删除后 containsKey(\"b\") -> " + table17.containsKey("b"));
// => 从 entrySet 删除后 containsKey("b") -> false
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.Hashtable#entrySet}}

## 参见

- {{Jref java.util.Hashtable#keySet}} —— 键的集合视图
- {{Jref java.util.Hashtable#values}} —— 值的集合视图
- {{Jref java.util.Hashtable#forEach}} —— 对每个映射执行操作
- {{Jref java.util.Hashtable#size}} —— 映射数量
- [`Hashtable`](../index.md) —— 这个类型的全部成员
