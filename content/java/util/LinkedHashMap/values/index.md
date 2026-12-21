---
title: values()
compat: java.util.LinkedHashMap#values
---

# values()

```java
public Collection<V> values()
```

## 描述

`LinkedHashMap` 的 **`values`** 返回这个 map 中所含值的 `Collection` 视图，值的迭代顺序与 map 一致（插入顺序或访问顺序），且可能包含重复值。

这个集合由 map 支撑，视图与 map 双向联动：map 的增删改会反映到集合里，通过集合删除元素也会删除 map 中对应的映射。集合支持用 `Iterator.remove`、`Collection.remove`、`removeAll`、`retainAll`、`clear` 删除元素（按值匹配到某个映射后把该映射从 map 中移除），但不支持 `add` 和 `addAll` 操作，因为向值视图里添加元素没有对应的键。前面的元素被删掉时，值视图里重复出现的值也会相应减少。

如果在迭代进行期间 map 被结构性修改（迭代器自身的 `remove` 操作除外），迭代结果是未定义的，通常会抛出 `ConcurrentModificationException`。它的 `Spliterator` 在顺序遍历上通常比 `HashMap` 更快，但并行性能要差得多。

## 返回值

返回 `Collection<V>`：此 map 中所有值的视图，不是副本。视图始终反映 map 的当前内容，元素按 map 的迭代顺序排列。

## 异常

| 情况 | 抛出的异常 |
|---|---|
| 对返回的集合调用 `add` 或 `addAll` | `UnsupportedOperationException` |
| 遍历期间 map 被结构性修改（迭代器自己的 `remove` 除外） | `ConcurrentModificationException` |

## 示例

**值视图的顺序、联动删除与不支持的操作**

<!-- doctest java/util/LinkedHashMap/LinkedHashMapJob069.java#values-basic -->
```java
{
    LinkedHashMap<String, Integer> map = new LinkedHashMap<String, Integer>();
    map.put("b", 2);
    map.put("a", 1);
    map.put("c", 2);
    Collection<Integer> values = map.values();
    System.out.println("values 顺序 -> " + values);
// => values 顺序 -> [2, 1, 2]
    System.out.println("contains(2) -> " + values.contains(2));
// => contains(2) -> true
    values.remove(2);
    System.out.println("values.remove(2) 后 map -> " + map);
// => values.remove(2) 后 map -> {a=1, c=2}
    map.put("d", 4);
    System.out.println("map 新增 d 后 values -> " + values);
// => map 新增 d 后 values -> [1, 2, 4]
    System.out.println("转成列表 -> " + new ArrayList<Integer>(values));
// => 转成列表 -> [1, 2, 4]
    try {
        values.add(5);
    } catch (UnsupportedOperationException ex) {
        System.out.println("values.add -> " + ex.getClass().getSimpleName());
// => values.add -> UnsupportedOperationException
    }
}
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.LinkedHashMap#values}}

## 参见

- {{Jref java.util.LinkedHashMap#keySet}}：键的集合视图
- {{Jref java.util.LinkedHashMap#entrySet}}：键值对的集合视图
- {{Jref java.util.LinkedHashMap#containsValue}}：按值查找
- [`LinkedHashMap`](../index.md)：这个类型的全部成员
