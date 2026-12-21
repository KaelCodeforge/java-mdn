---
title: navigableKeySet()
compat: java.util.NavigableMap#navigableKeySet
---

# navigableKeySet()

```java
public abstract NavigableSet<K> navigableKeySet()
```

## 描述

`NavigableMap` 的 **`navigableKeySet`** 返回一个按升序迭代键的 `NavigableSet` 视图。

视图由 map 支撑：修改 map 会反映到集合，修改集合也会反映到 map。集合支持通过 `Iterator.remove`、`Set.remove`、`removeAll`、`retainAll`、`clear` 删除元素（会同时删除 map 中对应映射）；**不支持** `add` 与 `addAll`，调用会抛 `UnsupportedOperationException`。若在遍历该集合期间修改 map（迭代器自身的 `remove` 除外），遍历结果未定义。

## 返回值

返回 map 中键的正序 `NavigableSet<K>` 视图。

## 示例

<!-- doctest java/util/NavigableMap/NavigableMapJob059.java#navigableKeySet -->
```java
NavigableMap<Integer, String> mapKeySet = sample();
NavigableSet<Integer> keys = mapKeySet.navigableKeySet();
System.out.println("navigableKeySet() -> " + keys);
// => navigableKeySet() -> [10, 20, 30, 40]
System.out.println("keys.ceiling(25) -> " + keys.ceiling(25));
// => keys.ceiling(25) -> 30
System.out.println("keys.remove(20) -> " + keys.remove(20));
// => keys.remove(20) -> true
System.out.println("删除后原 map -> " + mapKeySet);
// => 删除后原 map -> {10=a, 30=c, 40=d}
try {
    keys.add(50);
} catch (UnsupportedOperationException ex) {
    System.out.println("navigableKeySet 不支持 add -> " + ex.getClass().getSimpleName());
// => navigableKeySet 不支持 add -> UnsupportedOperationException
}
```
<!-- /doctest -->

与 `keySet()` 相比，返回类型是 `NavigableSet<K>`（接口鼓励实现覆盖 `keySet()` 也返回 `NavigableSet`），因此可以直接用 `ceiling`、`floor`、`descendingSet` 等导航操作。

## 版本兼容性

{{Compat java.util.NavigableMap#navigableKeySet}}

## 参见

- {{Jref java.util.NavigableMap#descendingKeySet}}：逆序的键集合视图
- {{Jref java.util.SortedMap#keySet}}：`SortedMap` 定义的键集合视图
- {{Jref java.util.NavigableMap#descendingMap}}：整个 map 的逆序视图
- [`NavigableMap`](../index.md) —— 这个接口的全部成员
