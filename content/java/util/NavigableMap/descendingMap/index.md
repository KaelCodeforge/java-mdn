---
title: descendingMap()
compat: java.util.NavigableMap#descendingMap
---

# descendingMap()

```java
public abstract NavigableMap<K, V> descendingMap()
```

## 描述

`NavigableMap` 的 **`descendingMap`** 返回一个键按逆序排列的视图，其中所有关系方法（`lower`、`floor`、`ceiling`、`higher`）和方向方法的方向都与原 map 相反。

视图**由原 map 支撑**：对原 map 的修改会反映到视图里，对视图的修改也会反映到原 map 里（示例中在视图里 `put(35, "e")`，原 map 立刻可见）。

视图的排序等价于 `Collections.reverseOrder(comparator())`；`m.descendingMap().descendingMap()` 得到一个本质上与原 map 等价的视图。若在遍历任一 map 的集合视图期间修改了 map（迭代器自身的 `remove` 除外），遍历结果未定义。

升序操作和视图的性能通常优于降序操作。

## 返回值

返回原 map 的逆序 `NavigableMap<K, V>` 视图。

## 示例

<!-- doctest java/util/NavigableMap/NavigableMapJob059.java#descendingMap -->
```java
NavigableMap<Integer, String> mapDescending = sample();
NavigableMap<Integer, String> descending = mapDescending.descendingMap();
System.out.println("descendingMap() -> " + descending);
// => descendingMap() -> {40=d, 30=c, 20=b, 10=a}
descending.put(35, "e");
System.out.println("在逆序视图里 put(35, e) 后原 map -> " + mapDescending);
// => 在逆序视图里 put(35, e) 后原 map -> {10=a, 20=b, 30=c, 35=e, 40=d}
System.out.println("连续两次 descendingMap() -> " + mapDescending.descendingMap().descendingMap());
// => 连续两次 descendingMap() -> {10=a, 20=b, 30=c, 35=e, 40=d}
```
<!-- /doctest -->

逆序视图是**活视图**，不是拷贝；在它上面调用 `ceilingEntry` 等方法时，比较方向与原 map 相反。

## 版本兼容性

{{Compat java.util.NavigableMap#descendingMap}}

## 参见

- {{Jref java.util.NavigableMap#descendingKeySet}}：只有键的逆序导航集合视图
- {{Jref java.util.NavigableMap#navigableKeySet}}：正序的键集合视图
- {{Jref java.util.NavigableMap#headMap}} / {{Jref java.util.NavigableMap#tailMap}}：范围视图
- [`NavigableMap`](../index.md) —— 这个接口的全部成员
