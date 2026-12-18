---
title: entrySet()
compat: java.util.Map#entrySet
---

# entrySet()

```java
public abstract Set<Map.Entry<K, V>> entrySet()
```

## 描述

`Map` 的 **`entrySet`** 返回这个 map 中包含的映射的集合视图，元素是 `Map.Entry<K, V>`，同时访问键和值时用它。

返回的集合**由 map 支撑**：修改 map 会反映到集合里，修改集合也会反映到 map 里。如果在遍历这个集合的过程中修改了 map（通过迭代器自己的 `remove`，或通过迭代器返回的条目的 `setValue` 除外），遍历结果未定义。

集合支持通过 `Iterator.remove`、`Set.remove`、`removeAll`、`retainAll` 和 `clear` 删除元素，删除元素会移除 map 中对应的映射；它**不支持** `add` 和 `addAll`。

## 返回值

返回 map 中映射的集合视图 `Set<Map.Entry<K, V>>`。它不是一个独立的拷贝，而是与 map 共享底层数据的视图；对视图的删除操作作用于 map，对 map 的修改也立即可见。

## 示例

**视图同步与遍历时修改**

<!-- doctest java/util/Map/MapJob044.java#entrySet-basic -->
```java
Map<String, Integer> viewMap = new LinkedHashMap<>();
viewMap.put("a", 1);
viewMap.put("b", 2);
Set<Map.Entry<String, Integer>> view = viewMap.entrySet();
System.out.println("视图内容 -> " + view);
// => 视图内容 -> [a=1, b=2]
viewMap.put("c", 3);
System.out.println("改原 map 后视图同步 -> " + view);
// => 改原 map 后视图同步 -> [a=1, b=2, c=3]
Iterator<Map.Entry<String, Integer>> it = view.iterator();
while (it.hasNext()) {
    if (it.next().getKey().equals("b")) {
        it.remove();
    }
}
System.out.println("通过视图迭代器删除 b 后原 map -> " + viewMap);
// => 通过视图迭代器删除 b 后原 map -> {a=1, c=3}
```
<!-- /doctest -->

**不支持添加元素**

<!-- doctest java/util/Map/MapJob044.java#entrySet-errors -->
```java
Map<String, Integer> esErr = new HashMap<>();
esErr.put("a", 1);
try {
    esErr.entrySet().add(new AbstractMap.SimpleEntry<>("b", 2));
} catch (UnsupportedOperationException ex) {
    System.out.println("entrySet 视图不支持 add -> " + ex.getClass().getSimpleName());
// => entrySet 视图不支持 add -> UnsupportedOperationException
}
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.Map#entrySet}}

## 参见

- [`Entry`](../Entry/index.md) —— 集合里每个元素的类型
- {{Jref java.util.Map#keySet}} —— 只包含键的集合视图
- {{Jref java.util.Map#values}} —— 只包含值的集合视图
- {{Jref java.util.Map#forEach}} —— 用 lambda 消费每个条目
- [`Map`](../index.md) —— 这个接口的全部成员
