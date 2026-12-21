---
title: entrySet()
compat: java.util.HashMap#entrySet
---

# entrySet()

```java
public Set<Map.Entry<K, V>> entrySet()
```

## 描述

`HashMap` 的 **`entrySet`** 返回这个 map 中所含映射的 `Set` 视图，集合中的每个元素都是一个 `Map.Entry<K, V>`。

这个集合由 map 支撑，视图与 map 双向联动：map 中的增删改会立即反映到集合里，通过集合（或集合的迭代器、集合中条目的 `setValue`）做的修改也会写回 map。通过迭代器调用 `Map.Entry.setValue` 修改当前条目的值时，map 中对应键的值随之改变；调用迭代器的 `remove` 或集合的 `remove`、`removeAll`、`retainAll`、`clear` 会删除 map 中对应的映射。集合不支持 `add` 和 `addAll` 操作。

如果在迭代进行期间 map 被结构性地修改（迭代器自身的 `remove` 操作或返回条目的 `setValue` 操作除外），迭代的结果是未定义的，通常会抛出 `ConcurrentModificationException`（快速失败行为只用于检测 bug，并不保证）。`HashMap` 不保证这个集合的迭代顺序，也不保证顺序随时间保持不变。

## 返回值

返回这个 map 中所含映射的集合视图，类型为 `Set<Map.Entry<K, V>>`。这是视图而不是副本：它始终反映 map 的当前内容，对 map 的改动会体现在同一个集合对象上。

## 异常

| 情况 | 抛出的异常 |
|---|---|
| 对返回的集合调用 `add` 或 `addAll` | `UnsupportedOperationException` |

## 示例

**遍历条目、修改值、删除条目与不支持的操作**

<!-- doctest java/util/HashMap/HashMapJob047.java#entrySet-basic -->
```java
HashMap<String, Integer> es = new HashMap<String, Integer>();
es.put("a", 1);
es.put("b", 2);
Set<Map.Entry<String, Integer>> entries = es.entrySet();
System.out.println("entrySet size -> " + entries.size());
// => entrySet size -> 2
for (Map.Entry<String, Integer> entry : entries) {
    if ("a".equals(entry.getKey())) {
        entry.setValue(100);
    }
}
System.out.println("setValue 后 map 变为 -> " + new TreeMap<String, Integer>(es));
// => setValue 后 map 变为 -> {a=100, b=2}
es.put("c", 3);
System.out.println("map 修改后视图 size -> " + entries.size());
// => map 修改后视图 size -> 3
Iterator<Map.Entry<String, Integer>> it = entries.iterator();
while (it.hasNext()) {
    if ("b".equals(it.next().getKey())) {
        it.remove();
    }
}
System.out.println("经迭代器删除 b 后 map -> " + new TreeMap<String, Integer>(es));
// => 经迭代器删除 b 后 map -> {a=100, c=3}
try {
    entries.add(new AbstractMap.SimpleEntry<String, Integer>("x", 9));
} catch (UnsupportedOperationException ex) {
    System.out.println("entrySet.add -> " + ex.getClass().getSimpleName());
// => entrySet.add -> UnsupportedOperationException
}
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.HashMap#entrySet}}

## 参见

- {{Jref java.util.HashMap#keySet}} —— 键的集合视图
- {{Jref java.util.HashMap#values}} —— 值的集合视图
- {{Jref java.util.HashMap#forEach}} —— 用 lambda 遍历每个条目
- {{Jref java.util.HashMap#put}} —— 向 map 写入映射
- {{Jref java.util.Map#entrySet}} —— `Map` 接口上的通用约定
- [`HashMap`](../index.md) —— 这个类型的全部成员
