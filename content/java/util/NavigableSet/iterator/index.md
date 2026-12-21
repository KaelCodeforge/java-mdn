---
title: iterator()
compat: java.util.NavigableSet#iterator
---

# iterator()

```java
public abstract Iterator<E> iterator()
```

## 描述

`NavigableSet` 的 **`iterator`** 返回一个按**升序**遍历本集合元素的迭代器。

它覆盖了 `Set` 的 `iterator`，把遍历顺序明确为升序；需要降序遍历时用 {{Jref java.util.NavigableSet#descendingIterator}}。

## 返回值

返回按升序遍历集合元素的 `Iterator<E>`。遍历的是本集合当前的内容，不产生副本。

## 示例

**升序遍历**

<!-- doctest java/util/NavigableSet/NavigableSetJob067.java#iterator-ascending -->
```java
NavigableSet<Integer> iterSet = setOf(30, 10, 40, 20);
StringBuilder iterOrder = new StringBuilder();
for (Iterator<Integer> it = iterSet.iterator(); it.hasNext(); ) {
    iterOrder.append(it.next()).append(' ');
}
System.out.println("iterator 顺序 -> " + iterOrder.toString().trim());
// => iterator 顺序 -> 10 20 30 40
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.NavigableSet#iterator}}

## 参见

- {{Jref java.util.NavigableSet#descendingIterator}} —— 降序迭代器
- {{Jref java.util.NavigableSet#descendingSet}} —— 逆序视图
- [`NavigableSet`](../index.md) —— 这个接口的全部成员
