---
title: descendingIterator()
compat: java.util.NavigableSet#descendingIterator
---

# descendingIterator()

```java
public abstract Iterator<E> descendingIterator()
```

## 描述

`NavigableSet` 的 **`descendingIterator`** 返回一个按**降序**遍历本集合元素的迭代器。

效果上等价于 `descendingSet().iterator()`：不改动集合，只是遍历方向相反。

## 返回值

返回按降序遍历集合元素的 `Iterator<E>`。遍历的是本集合当前的内容，不产生副本。

## 示例

**降序遍历**

<!-- doctest java/util/NavigableSet/NavigableSetJob067.java#descendingIterator-descending -->
```java
NavigableSet<Integer> descIterSet = setOf(30, 10, 40, 20);
StringBuilder descIterOrder = new StringBuilder();
for (Iterator<Integer> it = descIterSet.descendingIterator(); it.hasNext(); ) {
    descIterOrder.append(it.next()).append(' ');
}
System.out.println("descendingIterator 顺序 -> " + descIterOrder.toString().trim());
// => descendingIterator 顺序 -> 40 30 20 10
System.out.println("与 descendingSet().iterator() 一致 -> "
        + descIterSet.descendingSet().iterator().next().equals(40));
// => 与 descendingSet().iterator() 一致 -> true
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.NavigableSet#descendingIterator}}

## 参见

- {{Jref java.util.NavigableSet#iterator}} —— 升序迭代器
- {{Jref java.util.NavigableSet#descendingSet}} —— 逆序视图，可以继续使用导航方法
- [`NavigableSet`](../index.md) —— 这个接口的全部成员
