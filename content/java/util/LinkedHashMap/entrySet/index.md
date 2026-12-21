---
title: entrySet()
compat: java.util.LinkedHashMap#entrySet
---

# entrySet()

```java
public Set<Map.Entry<K, V>> entrySet()
```

## 描述

`LinkedHashMap` 的 **`entrySet`** 返回这个 map 中所含映射的 `Set` 视图，集合中的每个元素都是一个 `Map.Entry<K, V>`，迭代顺序与 map 一致（插入顺序或访问顺序）。

这个集合由 map 支撑，视图与 map 双向联动：map 的增删改会反映到集合里，通过集合的迭代器、`Set.remove` 或集合中条目的 `setValue` 做的修改也会写回 map。集合支持用 `Iterator.remove`、`Set.remove`、`removeAll`、`retainAll`、`clear` 删除元素（会移除 map 中对应的映射），但不支持 `add` 和 `addAll` 操作。

如果在迭代进行期间 map 被修改（除了通过迭代器自己的 `remove` 操作，或者对迭代器返回的条目调用 `setValue`），迭代结果是未定义的，通常会抛出 `ConcurrentModificationException`。它的 `Spliterator` 在顺序遍历上通常比 `HashMap` 更快，但并行性能要差得多。

## 返回值

返回 `Set<Map.Entry<K, V>>`：此 map 中映射的集合视图，不是副本。视图始终反映 map 的当前内容，集合中条目的顺序就是 map 的迭代顺序。

## 异常

| 情况 | 抛出的异常 |
|---|---|
| 对返回的集合调用 `add` 或 `addAll` | `UnsupportedOperationException` |
| 遍历期间 map 被结构性修改（迭代器自己的 `remove` 或条目的 `setValue` 除外） | `ConcurrentModificationException` |

## 示例

**按顺序遍历、修改值与删除**

<!-- doctest java/util/LinkedHashMap/LinkedHashMapJob069.java#entrySet-basic -->
```java
{
    LinkedHashMap<String, Integer> map = new LinkedHashMap<String, Integer>();
    map.put("b", 2);
    map.put("a", 1);
    map.put("c", 3);
    Set<Map.Entry<String, Integer>> entries = map.entrySet();
    System.out.println("entrySet 顺序 -> " + entries);
// => entrySet 顺序 -> [b=2, a=1, c=3]
    for (Map.Entry<String, Integer> entry : entries) {
        if ("a".equals(entry.getKey())) {
            entry.setValue(10);
        }
    }
    System.out.println("setValue 后 map -> " + map);
// => setValue 后 map -> {b=2, a=10, c=3}
    map.put("d", 4);
    System.out.println("map 新增后视图 size -> " + entries.size());
// => map 新增后视图 size -> 4
    Iterator<Map.Entry<String, Integer>> it = entries.iterator();
    while (it.hasNext()) {
        if ("b".equals(it.next().getKey())) {
            it.remove();
        }
    }
    System.out.println("经迭代器删除 b 后 -> " + map);
// => 经迭代器删除 b 后 -> {a=10, c=3, d=4}
    try {
        entries.add(new AbstractMap.SimpleEntry<String, Integer>("x", 9));
    } catch (UnsupportedOperationException ex) {
        System.out.println("entrySet.add -> " + ex.getClass().getSimpleName());
// => entrySet.add -> UnsupportedOperationException
    }
}
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.LinkedHashMap#entrySet}}

## 参见

- {{Jref java.util.LinkedHashMap#keySet}}：键的集合视图
- {{Jref java.util.LinkedHashMap#values}}：值的集合视图
- {{Jref java.util.LinkedHashMap#forEach}}：按顺序遍历每个条目
- [`LinkedHashMap`](../index.md)：这个类型的全部成员
