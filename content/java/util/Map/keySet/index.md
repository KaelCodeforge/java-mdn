---
title: keySet()
compat: java.util.Map#keySet
---

# keySet()

```java
public abstract Set<K> keySet()
```

## 描述

`Map` 的 **`keySet`** 返回这个 map 中包含的键的集合视图，只想遍历键或者按集合方式处理键时用它。

返回的集合**由 map 支撑**：修改 map 会反映到集合里，修改集合也会反映到 map 里。如果在遍历这个集合的过程中修改了 map（通过迭代器自己的 `remove` 除外），遍历结果未定义。

集合支持删除元素，删除键会移除 map 中对应的映射，可以通过 `Iterator.remove`、`Set.remove`、`removeAll`、`retainAll` 和 `clear` 完成；它**不支持** `add` 和 `addAll`。

## 返回值

返回 map 中键的集合视图 `Set<K>`。它是由 map 支撑的视图，不是拷贝：删除视图中的元素会删除 map 中的对应映射。

## 示例

**视图同步与通过视图删除**

<!-- doctest java/util/Map/MapJob044.java#keySet-basic -->
```java
Map<String, Integer> keyMap = new LinkedHashMap<>();
keyMap.put("b", 2);
keyMap.put("a", 1);
Set<String> keys = keyMap.keySet();
System.out.println("keySet -> " + keys);
// => keySet -> [b, a]
keyMap.put("c", 3);
System.out.println("新增后视图同步 -> " + keys);
// => 新增后视图同步 -> [b, a, c]
System.out.println("通过视图删除 a -> " + keys.remove("a"));
// => 通过视图删除 a -> true
System.out.println("删除后原 map -> " + keyMap);
// => 删除后原 map -> {b=2, c=3}
```
<!-- /doctest -->

**不支持添加元素**

<!-- doctest java/util/Map/MapJob044.java#keySet-errors -->
```java
Map<String, Integer> ksErr = new HashMap<>();
ksErr.put("a", 1);
try {
    ksErr.keySet().add("b");
} catch (UnsupportedOperationException ex) {
    System.out.println("keySet 不支持 add -> " + ex.getClass().getSimpleName());
// => keySet 不支持 add -> UnsupportedOperationException
}
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.Map#keySet}}

## 参见

- {{Jref java.util.Map#values}} —— 值的集合视图
- {{Jref java.util.Map#entrySet}} —— 键值对的集合视图
- {{Jref java.util.Map#containsKey}} —— 判断某个键是否存在
- [`Map`](../index.md) —— 这个接口的全部成员
