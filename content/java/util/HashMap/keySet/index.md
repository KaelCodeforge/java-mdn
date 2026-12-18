---
title: keySet()
compat: java.util.HashMap#keySet
---

# keySet()

```java
public Set<K> keySet()
```

## 描述

`HashMap` 的 **`keySet`** 返回这个 map 中所含键的 `Set` 视图。

这个集合由 map 支撑，视图与 map 双向联动：map 中增删键会立即反映到集合里，通过集合删除元素也会删除 map 中对应的映射。集合支持用 `Iterator.remove`、`Set.remove`、`removeAll`、`retainAll`、`clear` 删除元素；但不支持 `add` 和 `addAll` 操作（调用会抛出 `UnsupportedOperationException`）。

如果在迭代进行期间 map 被结构性地修改（迭代器自身的 `remove` 操作除外），迭代的结果是未定义的。`HashMap` 不保证这个集合的迭代顺序。

## 返回值

返回这个 map 中所含键的集合视图，类型为 `Set<K>`。这是视图而不是副本：每个键在集合中只出现一次，对 map 的修改会体现在同一个集合对象上。

## 异常

| 情况 | 抛出的异常 |
|---|---|
| 对返回的集合调用 `add` 或 `addAll` | `UnsupportedOperationException` |

## 示例

**查看键、通过视图删除与不支持的操作**

<!-- doctest java/util/HashMap/HashMapJob047.java#keySet-basic -->
```java
HashMap<String, Integer> ks = new HashMap<String, Integer>();
ks.put("a", 1);
ks.put("b", 2);
Set<String> keys = ks.keySet();
System.out.println("keySet 排序后 -> " + new TreeSet<String>(keys));
// => keySet 排序后 -> [a, b]
ks.put("c", 3);
System.out.println("map 新增键后视图 size -> " + keys.size());
// => map 新增键后视图 size -> 3
System.out.println("keys.remove(\"b\") -> " + keys.remove("b") + "，map 剩余 size -> " + ks.size());
// => keys.remove("b") -> true，map 剩余 size -> 2
System.out.println("被删键在 map 中 -> " + ks.containsKey("b"));
// => 被删键在 map 中 -> false
try {
    keys.add("x");
} catch (UnsupportedOperationException ex) {
    System.out.println("keySet.add -> " + ex.getClass().getSimpleName());
// => keySet.add -> UnsupportedOperationException
}
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.HashMap#keySet}}

## 参见

- {{Jref java.util.HashMap#entrySet}} —— 键值对的集合视图
- {{Jref java.util.HashMap#values}} —— 值的集合视图
- {{Jref java.util.HashMap#containsKey}} —— 判断某个键是否存在
- {{Jref java.util.HashMap#remove}} —— 删除指定键的映射
- {{Jref java.util.Map#keySet}} —— `Map` 接口上的通用约定
- [`HashMap`](../index.md) —— 这个类型的全部成员
