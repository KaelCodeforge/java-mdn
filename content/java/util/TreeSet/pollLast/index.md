---
title: pollLast()
compat: java.util.TreeSet#pollLast
---

# pollLast()

```java
public E pollLast()
```

## 描述

`TreeSet` 的 **`pollLast`** 取出并移除集合中最后一个（最大）元素；如果集合为空，返回 `null` 而不抛异常。

## 返回值

返回被移除的最大元素；集合为空时返回 `null`，此时集合保持不变。它和 `last()` 的区别是：`last()` 只读不移除，空集合时抛 `NoSuchElementException`。

## 示例

**逐个取出最大元素**

<!-- doctest java/util/TreeSet/TreeSetJob043.java#pollLast-basic -->
```java
TreeSet<Integer> pollLastSet = new TreeSet<>();
pollLastSet.addAll(Arrays.asList(3, 1, 2));
System.out.println("pollLast() -> " + pollLastSet.pollLast());
// => pollLast() -> 3
System.out.println("移除后 -> " + pollLastSet);
// => 移除后 -> [1, 2]
System.out.println("pollLast() -> " + pollLastSet.pollLast());
// => pollLast() -> 2
System.out.println("pollLast() -> " + pollLastSet.pollLast());
// => pollLast() -> 1
System.out.println("空集合 pollLast() -> " + pollLastSet.pollLast());
// => 空集合 pollLast() -> null
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.TreeSet#pollLast}}

## 参见

- {{Jref java.util.TreeSet#pollFirst}} —— 取出并移除最小元素
- {{Jref java.util.TreeSet#last}} —— 只读取最大元素
- {{Jref java.util.TreeSet#remove}} —— 移除指定元素
- [`TreeSet`](../index.md) —— 这个类型的全部成员
