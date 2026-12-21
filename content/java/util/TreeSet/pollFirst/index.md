---
title: pollFirst()
compat: java.util.TreeSet#pollFirst
---

# pollFirst()

```java
public E pollFirst()
```

## 描述

`TreeSet` 的 **`pollFirst`** 取出并移除集合中第一个（最小）元素；如果集合为空，返回 `null` 而不抛异常。它适合把有序集合当作优先队列逐个取出使用。

## 返回值

返回被移除的最小元素；集合为空时返回 `null`，此时集合保持不变。它和 `first()` 的区别是：`first()` 只读不移除，空集合时抛 `NoSuchElementException`。

## 示例

**逐个取出最小元素**

<!-- doctest java/util/TreeSet/TreeSetJob043.java#pollFirst-basic -->
```java
TreeSet<Integer> pollFirstSet = new TreeSet<>();
pollFirstSet.addAll(Arrays.asList(3, 1, 2));
System.out.println("pollFirst() -> " + pollFirstSet.pollFirst());
// => pollFirst() -> 1
System.out.println("移除后 -> " + pollFirstSet);
// => 移除后 -> [2, 3]
System.out.println("pollFirst() -> " + pollFirstSet.pollFirst());
// => pollFirst() -> 2
System.out.println("pollFirst() -> " + pollFirstSet.pollFirst());
// => pollFirst() -> 3
System.out.println("空集合 pollFirst() -> " + pollFirstSet.pollFirst());
// => 空集合 pollFirst() -> null
System.out.println("仍为空 -> " + pollFirstSet.isEmpty());
// => 仍为空 -> true
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.TreeSet#pollFirst}}

## 参见

- {{Jref java.util.TreeSet#pollLast}} —— 取出并移除最大元素
- {{Jref java.util.TreeSet#first}} —— 只读取最小元素
- {{Jref java.util.TreeSet#remove}} —— 移除指定元素
- [`TreeSet`](../index.md) —— 这个类型的全部成员
