---
title: descendingSet()
compat: java.util.TreeSet#descendingSet
---

# descendingSet()

```java
public NavigableSet<E> descendingSet()
```

## 描述

`TreeSet` 的 **`descendingSet`** 返回一个包含本集合中全部元素的**逆序视图**（reverse order view）。视图由原集合支撑（backed by this set），两边共用同一份数据：改动其中一边，另一边立刻可见。视图的顺序等价于 `Collections.reverseOrder(comparator())`：原来最小变最大。因为视图与原集合互相反映修改，迭代任一集合期间修改另一个集合（通过迭代器自己的 `remove` 除外）结果未定义。表达式 `s.descendingSet().descendingSet()` 返回的视图基本等价于 `s` 本身。

## 返回值

返回此集合的逆序视图 `NavigableSet<E>`（a reverse order view of this set），**不是拷贝**。返回的新视图对象与原集合不是同一个对象，但底层共享数据。

## 示例

**逆序视图与原集合双向同步**

<!-- doctest java/util/TreeSet/TreeSetJob043.java#descendingSet-basic -->
```java
TreeSet<Integer> descOrigSet = new TreeSet<>();
descOrigSet.addAll(Arrays.asList(1, 2, 3, 4));
NavigableSet<Integer> descView = descOrigSet.descendingSet();
System.out.println("descendingSet() -> " + descView);
// => descendingSet() -> [4, 3, 2, 1]
System.out.println("first() 是最大值 -> " + descView.first());
// => first() 是最大值 -> 4
descView.add(0);
System.out.println("向降序视图加 0 后原集合 -> " + descOrigSet);
// => 向降序视图加 0 后原集合 -> [0, 1, 2, 3, 4]
descOrigSet.remove(4);
System.out.println("原集合删 4 后视图 -> " + descView);
// => 原集合删 4 后视图 -> [3, 2, 1, 0]
System.out.println("两次反转回到原顺序 -> " + descView.descendingSet());
// => 两次反转回到原顺序 -> [0, 1, 2, 3]
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.TreeSet#descendingSet}}

## 参见

- {{Jref java.util.TreeSet#descendingIterator}} —— 直接按降序迭代
- {{Jref java.util.TreeSet#comparator}} —— 原集合的比较器
- [`TreeSet`](../index.md) —— 这个类型的全部成员
