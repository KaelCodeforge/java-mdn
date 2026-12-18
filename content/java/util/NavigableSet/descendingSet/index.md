---
title: descendingSet()
compat: java.util.NavigableSet#descendingSet
---

# descendingSet()

`NavigableSet` 的 **`descendingSet`** 返回本集合元素的一个**逆序视图**：所有关系方法和方向方法的含义都被反转，例如视图的 `first()` 是本集合的最大元素。

返回的是**视图**而不是副本：逆序集合由本集合支撑，对任一边的修改都会反映到另一边。连续调用两次逆序会得到一个与原集合基本等价的视图，即 `s.descendingSet().descendingSet()`。

```java
public abstract NavigableSet<E> descendingSet()
```

## 返回值

返回本集合的逆序视图，类型为 `NavigableSet<E>`。它与本集合共享底层数据：

- 对本集合的修改会体现在逆序视图中，反之亦然；
- 如果在遍历其中任何一个集合期间修改了另一个集合（除了通过迭代器自己的 `remove` 操作），遍历结果是未定义的；
- 返回视图的排序等价于 `Collections.reverseOrder(comparator())`；
- `s.descendingSet().descendingSet()` 返回的视图与原集合 `s` 基本等价。

## 示例

**逆序视图与双向同步**

<!-- doctest java/util/NavigableSet/NavigableSetJob067.java#descendingSet-view -->
```java
NavigableSet<Integer> descBase = setOf(10, 20, 30);
NavigableSet<Integer> descView = descBase.descendingSet();
System.out.println("descendingSet() -> " + descView);
// => descendingSet() -> [30, 20, 10]
descView.add(15);
System.out.println("向逆序视图加 15 后原集合 -> " + descBase);
// => 向逆序视图加 15 后原集合 -> [10, 15, 20, 30]
descBase.remove(20);
System.out.println("原集合删 20 后逆序视图 -> " + descView);
// => 原集合删 20 后逆序视图 -> [30, 15, 10]
System.out.println("逆序视图的 first() -> " + descView.first());
// => 逆序视图的 first() -> 30
System.out.println("descendingSet().descendingSet() 与 s 相等 -> "
        + descBase.descendingSet().descendingSet().equals(descBase));
// => descendingSet().descendingSet() 与 s 相等 -> true
NavigableSet<String> descByLength = new TreeSet<>(Comparator.comparingInt(String::length));
descByLength.add("aa");
descByLength.add("bbbb");
System.out.println("自定义比较器的逆序视图 -> " + descByLength.descendingSet());
// => 自定义比较器的逆序视图 -> [bbbb, aa]
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.NavigableSet#descendingSet}}

## 参见

- {{Jref java.util.NavigableSet#descendingIterator}} —— 等价的降序迭代器
- {{Jref java.util.NavigableSet#iterator}} —— 升序迭代器
- [`NavigableSet`](../index.md) —— 这个接口的全部成员
