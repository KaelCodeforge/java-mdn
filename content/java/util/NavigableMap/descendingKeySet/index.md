---
title: descendingKeySet()
compat: java.util.NavigableMap#descendingKeySet
---

# descendingKeySet()

```java
public abstract NavigableSet<K> descendingKeySet()
```

## 描述

`NavigableMap` 的 **`descendingKeySet`** 返回一个按降序迭代键的 `NavigableSet` 视图。

视图由 map 支撑：修改 map 会反映到集合，修改集合也会反映到 map。集合支持通过 `Iterator.remove`、`Set.remove`、`removeAll`、`retainAll`、`clear` 删除元素（会同时删除 map 中对应映射）；**不支持** `add` 与 `addAll`，调用会抛 `UnsupportedOperationException`。若在遍历该集合期间修改 map（迭代器自身的 `remove` 除外），遍历结果未定义。

## 返回值

返回 map 中键的逆序 `NavigableSet<K>` 视图。

## 示例

<!-- doctest java/util/NavigableMap/NavigableMapJob059.java#descendingKeySet -->
```java
NavigableMap<Integer, String> mapDescKeySet = sample();
NavigableSet<Integer> descKeys = mapDescKeySet.descendingKeySet();
System.out.println("descendingKeySet() -> " + descKeys);
// => descendingKeySet() -> [40, 30, 20, 10]
System.out.println("descKeys.remove(20) -> " + descKeys.remove(20));
// => descKeys.remove(20) -> true
System.out.println("删除后原 map -> " + mapDescKeySet);
// => 删除后原 map -> {10=a, 30=c, 40=d}
try {
    descKeys.add(50);
} catch (UnsupportedOperationException ex) {
    System.out.println("descendingKeySet 不支持 add -> " + ex.getClass().getSimpleName());
// => descendingKeySet 不支持 add -> UnsupportedOperationException
}
```
<!-- /doctest -->

返回的集合有序且可导航（如示例中的 `ceiling`），但只能删不能增；要正序遍历键用 {{Jref java.util.NavigableMap#navigableKeySet}}。

## 版本兼容性

{{Compat java.util.NavigableMap#descendingKeySet}}

## 参见

- {{Jref java.util.NavigableMap#navigableKeySet}}：正序的键集合视图
- {{Jref java.util.NavigableMap#descendingMap}}：整个 map 的逆序视图
- {{Jref java.util.SortedMap#keySet}}：`SortedMap` 定义的正序键集合视图
- [`NavigableMap`](../index.md) —— 这个接口的全部成员
