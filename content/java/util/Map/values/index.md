---
title: values()
compat: java.util.Map#values
---

# values()

```java
public abstract Collection<V> values()
```

## 描述

`Map` 的 **`values()`** 返回一个包含当前映射所有值的 `Collection` 视图。它不是一份副本：对映射的修改会反映到视图里，通过视图删除元素也会删掉映射中对应的条目。不同键可以映射到相同的值，所以视图里允许重复元素。

视图由原映射支撑，保持关联：`put` 新键、覆盖值、删除键后，视图立刻反映最新内容；反过来，通过视图删除值也会移除映射里对应的映射条目。

- 值可重复：多个键映射到相同的值时，集合里会出现多个相同的元素。
- 支持删除操作：`Iterator.remove`、`Collection.remove`、`removeAll`、`retainAll`、`clear`。
- 不支持添加操作：`add`、`addAll` 调用会抛 `UnsupportedOperationException`。
- 如果在遍历视图期间修改了映射（除了迭代器自己的 `remove` 操作），迭代结果未定义。

## 返回值

返回 `Collection<V>`，是映射所有值的**视图**，不是拷贝；视图由原映射支撑，元素对应映射当前的所有值，允许重复。

## 异常

| 情况 | 抛出的异常 | 说明 |
|---|---|---|
| 调用 `values().add(...)` 或 `values().addAll(...)` | `UnsupportedOperationException` | 值视图不允许添加元素；要增加映射请用 `put` |

## 示例

**视图随映射同步变化**

<!-- doctest java/util/Map/MapJob045.java#values-view-backed -->
```java
Map<String, Integer> stockView = new LinkedHashMap<>();
stockView.put("苹果", 3);
stockView.put("香蕉", 5);
Collection<Integer> view = stockView.values();
System.out.println("values() 初始内容 = " + view);
// => values() 初始内容 = [3, 5]
stockView.put("梨", 2);
System.out.println("put 新键后视图同步 = " + view);
// => put 新键后视图同步 = [3, 5, 2]
stockView.put("苹果", 10);
System.out.println("修改已有值后视图同步 = " + view);
// => 修改已有值后视图同步 = [10, 5, 2]
System.out.println("视图包含 5 = " + view.contains(5));
// => 视图包含 5 = true
```
<!-- /doctest -->

**通过视图删除映射**

<!-- doctest java/util/Map/MapJob045.java#values-remove -->
```java
Map<String, Integer> stock = new LinkedHashMap<>();
stock.put("苹果", 3);
stock.put("香蕉", 5);
Collection<Integer> values = stock.values();
boolean removed = values.remove(5);
System.out.println("values().remove(5) 返回 " + removed + "，映射剩余 = " + stock);
// => values().remove(5) 返回 true，映射剩余 = {苹果=3}
values.clear();
System.out.println("values().clear() 后映射 = " + stock + "，size = " + stock.size());
// => values().clear() 后映射 = {}，size = 0
```
<!-- /doctest -->

**值可以重复**

<!-- doctest java/util/Map/MapJob045.java#values-duplicates -->
```java
Map<String, Integer> dup = new LinkedHashMap<>();
dup.put("a", 1);
dup.put("b", 1);
dup.put("c", 2);
List<Integer> list = new ArrayList<>(dup.values());
System.out.println("值可重复 = " + list + "，size = " + dup.size());
// => 值可重复 = [1, 1, 2]，size = 3
```
<!-- /doctest -->

**不支持添加操作**

<!-- doctest java/util/Map/MapJob045.java#values-add-unsupported -->
```java
Map<String, String> map = new LinkedHashMap<>();
map.put("x", "一");
try {
    map.values().add("二");
} catch (UnsupportedOperationException e) {
    System.out.println("values().add 抛 " + e.getClass().getSimpleName());
// => values().add 抛 UnsupportedOperationException
}
try {
    map.values().addAll(Collections.singletonList("三"));
} catch (UnsupportedOperationException e) {
    System.out.println("values().addAll 抛 " + e.getClass().getSimpleName());
// => values().addAll 抛 UnsupportedOperationException
}
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.Map#values}}

## 参见

- {{Jref java.util.Map#keySet}}：所有键的集合视图
- {{Jref java.util.Map#entrySet}}：所有键值对的集合视图
- {{Jref java.util.Map#size}}：映射条目数
- [`Map`](../index.md)：这个类型的全部成员
