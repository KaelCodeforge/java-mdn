---
title: pollLast()
compat: java.util.NavigableSet#pollLast
---

# pollLast()

```java
public abstract E pollLast()
```

## 描述

`NavigableSet` 的 **`pollLast`** 取出并**移除**集合中的最后一个（最大）元素；集合为空时返回 `null`。

与直接取末元素不同，它是「取出即删除」：调用成功后集合里不再有这个元素。集合为空时也不抛异常，而是以 `null` 表示。

## 返回值

返回被移除的最后一个（最大）元素；集合为空时返回 `null`。调用会修改集合（元素存在时集合大小减一）。

## 示例

**取出并删除最大元素**

<!-- doctest java/util/NavigableSet/NavigableSetJob067.java#pollLast-basic -->
```java
NavigableSet<Integer> pollLastSet = setOf(10, 20, 30);
System.out.println("pollLast() -> " + pollLastSet.pollLast());
// => pollLast() -> 30
System.out.println("剩余 -> " + pollLastSet);
// => 剩余 -> [10, 20]
System.out.println("空集 pollLast() -> " + new TreeSet<Integer>().pollLast());
// => 空集 pollLast() -> null
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.NavigableSet#pollLast}}

## 参见

- {{Jref java.util.NavigableSet#pollFirst}} —— 取出并移除最小元素
- {{Jref java.util.NavigableSet#descendingIterator}} —— 逆序遍历，不删除
- [`NavigableSet`](../index.md) —— 这个接口的全部成员
