---
title: values()
compat: java.util.HashMap#values
---

# values()

```java
public Collection<V> values()
```

## 描述

`HashMap` 的 **`values()`** 返回一个包含此映射中所有值的 `Collection` **视图**；这个集合由映射支撑，与映射双向联动。

- 对映射的修改会反映到集合上，通过集合做的删除也会反映到映射上；
- 集合支持删除元素：通过 `Iterator.remove`、`Collection.remove`、`removeAll`、`retainAll`、`clear` 删除值，都会把对应的键值映射从映射里一并删掉；
- 集合**不支持** `add` 和 `addAll`（向值视图里添加元素没有对应的键，因此会抛 `UnsupportedOperationException`）；
- 如果遍历集合的过程中修改了映射（除了通过迭代器自己的 `remove`），遍历结果是未定义的；常见实现会抛 `ConcurrentModificationException`。

`HashMap` 不保证任何特定顺序，需要有序结果时需要自行排序或改用 `LinkedHashMap`、`TreeMap` 等实现。

## 返回值

返回 `Collection<V>`：此映射中所有值的视图，不是拷贝。值按映射的遍历顺序出现，但 `HashMap` 不保证任何特定顺序。返回值可能包含重复值（不同的键可以映射到相同的值）。

## 异常

| 情况 | 抛出的异常 |
|---|---|
| 对返回的集合调用 `add` 或 `addAll` | `UnsupportedOperationException` |
| 遍历期间映射被结构性修改（迭代器自己的 `remove` 除外） | `ConcurrentModificationException` |

## 示例

**基本读取与排序**

<!-- doctest java/util/HashMap/HashMapValuesJob048.java#values-basic -->
```java
Map<String, Integer> map = new HashMap<String, Integer>();
map.put("apple", 1);
map.put("banana", 2);
map.put("cherry", 3);
Collection<Integer> values = map.values();
System.out.println("values().size() -> " + values.size());
// => values().size() -> 3
System.out.println("values().contains(2) -> " + values.contains(2));
// => values().contains(2) -> true
List<Integer> sorted = new ArrayList<Integer>(values);
Collections.sort(sorted);
System.out.println("排序后的值 -> " + sorted);
// => 排序后的值 -> [1, 2, 3]
```
<!-- /doctest -->

**与 map 双向联动**

<!-- doctest java/util/HashMap/HashMapValuesJob048.java#values-backed-by-map -->
```java
Map<String, Integer> backed = new HashMap<String, Integer>();
backed.put("a", 1);
Collection<Integer> backedValues = backed.values();
backed.put("b", 2);
System.out.println("往 map 新增 b 后 values.size() -> " + backedValues.size());
// => 往 map 新增 b 后 values.size() -> 2
System.out.println("values.contains(2) -> " + backedValues.contains(2));
// => values.contains(2) -> true
backed.remove("a");
System.out.println("从 map 删除 a 后 values.contains(1) -> " + backedValues.contains(1));
// => 从 map 删除 a 后 values.contains(1) -> false
System.out.println("values.size() -> " + backedValues.size());
// => values.size() -> 1
```
<!-- /doctest -->

**通过视图删除值会删掉对应的映射**

<!-- doctest java/util/HashMap/HashMapValuesJob048.java#values-remove -->
```java
Map<String, Integer> removable = new HashMap<String, Integer>();
removable.put("apple", 1);
removable.put("banana", 2);
Collection<Integer> removableValues = removable.values();
boolean removed = removableValues.remove(Integer.valueOf(2));
System.out.println("values.remove(2) 返回 -> " + removed);
// => values.remove(2) 返回 -> true
System.out.println("对应的映射 banana 还在吗 -> " + removable.containsKey("banana"));
// => 对应的映射 banana 还在吗 -> false
System.out.println("map.size() -> " + removable.size());
// => map.size() -> 1
```
<!-- /doctest -->

**不支持 add / addAll**

<!-- doctest java/util/HashMap/HashMapValuesJob048.java#values-add-unsupported -->
```java
Map<String, Integer> readOnlyValuesMap = new HashMap<String, Integer>();
readOnlyValuesMap.put("a", 1);
Collection<Integer> readOnlyValues = readOnlyValuesMap.values();
try {
    readOnlyValues.add(99);
} catch (UnsupportedOperationException ex) {
    System.out.println("values.add(99) -> " + ex.getClass().getSimpleName());
// => values.add(99) -> UnsupportedOperationException
}
try {
    readOnlyValues.addAll(Arrays.asList(98, 99));
} catch (UnsupportedOperationException ex) {
    System.out.println("values.addAll([98, 99]) -> " + ex.getClass().getSimpleName());
// => values.addAll([98, 99]) -> UnsupportedOperationException
}
```
<!-- /doctest -->

**迭代中通过迭代器删除**

<!-- doctest java/util/HashMap/HashMapValuesJob048.java#values-iterator-remove -->
```java
Map<String, Integer> iterMap = new HashMap<String, Integer>();
iterMap.put("a", 1);
iterMap.put("b", 2);
iterMap.put("c", 3);
Collection<Integer> iterValues = iterMap.values();
Iterator<Integer> it = iterValues.iterator();
while (it.hasNext()) {
    if (it.next() % 2 == 1) {
        it.remove();
    }
}
System.out.println("迭代中删掉奇数对应的映射后 map.size() -> " + iterMap.size());
// => 迭代中删掉奇数对应的映射后 map.size() -> 1
System.out.println("剩下的值 -> " + iterValues);
// => 剩下的值 -> [2]
```
<!-- /doctest -->

**clear 会清空映射**

<!-- doctest java/util/HashMap/HashMapValuesJob048.java#values-clear -->
```java
Map<String, Integer> clearMap = new HashMap<String, Integer>();
clearMap.put("x", 10);
clearMap.put("y", 20);
Collection<Integer> clearValues = clearMap.values();
clearValues.clear();
System.out.println("values.clear() 后 map.isEmpty() -> " + clearMap.isEmpty());
// => values.clear() 后 map.isEmpty() -> true
System.out.println("values.isEmpty() -> " + clearValues.isEmpty());
// => values.isEmpty() -> true
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.HashMap#values}}

## 参见

- {{Jref java.util.HashMap#keySet}} —— 返回键的 `Set` 视图
- {{Jref java.util.HashMap#entrySet}} —— 返回键值对的 `Set` 视图
- {{Jref java.util.HashMap#remove-Object}} —— 按值删除映射时先找到对应的键
- [`HashMap`](../index.md) —— 这个类型的全部成员
