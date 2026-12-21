---
title: keySet()
compat: java.util.LinkedHashMap#keySet
---

# keySet()

```java
public Set<K> keySet()
```

## 描述

`LinkedHashMap` 的 **`keySet`** 返回这个 map 中所含键的 `Set` 视图，集合的迭代顺序与 map 一致（插入顺序或访问顺序）。

这个集合由 map 支撑，视图与 map 双向联动：map 中增删键会立即反映到集合里，通过集合删除元素也会删除 map 中对应的映射。集合支持用 `Iterator.remove`、`Set.remove`、`removeAll`、`retainAll`、`clear` 删除元素，但不支持 `add` 和 `addAll` 操作，调用会抛出 `UnsupportedOperationException`。

如果在迭代进行期间 map 被结构性修改（迭代器自身的 `remove` 操作除外），迭代结果是未定义的，通常会抛出 `ConcurrentModificationException`。对 `keySet` 视图的操作不会改变访问顺序 map 的迭代顺序。它的 `Spliterator` 在顺序遍历上通常比 `HashMap` 更快，但并行性能要差得多。

## 返回值

返回 `Set<K>`：此 map 中所含键的集合视图，不是副本。每个键只出现一次，顺序就是 map 的迭代顺序。

## 异常

| 情况 | 抛出的异常 |
|---|---|
| 对返回的集合调用 `add` 或 `addAll` | `UnsupportedOperationException` |
| 遍历期间 map 被结构性修改（迭代器自己的 `remove` 除外） | `ConcurrentModificationException` |

## 示例

**顺序、视图联动与删除**

<!-- doctest java/util/LinkedHashMap/LinkedHashMapJob069.java#keySet-basic -->
```java
{
    LinkedHashMap<String, Integer> map = new LinkedHashMap<String, Integer>();
    map.put("c", 3);
    map.put("a", 1);
    map.put("b", 2);
    Set<String> keys = map.keySet();
    System.out.println("keySet 顺序 -> " + keys);
// => keySet 顺序 -> [c, a, b]
    map.put("d", 4);
    System.out.println("map 新增 d 后 -> " + keys);
// => map 新增 d 后 -> [c, a, b, d]
    System.out.println("keys.remove(\"a\") -> " + keys.remove("a") + ", map -> " + map);
// => keys.remove("a") -> true, map -> {c=3, b=2, d=4}
    try {
        keys.add("z");
    } catch (UnsupportedOperationException ex) {
        System.out.println("keySet.add -> " + ex.getClass().getSimpleName());
// => keySet.add -> UnsupportedOperationException
    }
}
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.LinkedHashMap#keySet}}

## 参见

- {{Jref java.util.LinkedHashMap#values}}：值的集合视图
- {{Jref java.util.LinkedHashMap#entrySet}}：键值对的集合视图
- {{Jref java.util.LinkedHashMap#containsValue}}：按值查找
- [`LinkedHashMap`](../index.md)：这个类型的全部成员
