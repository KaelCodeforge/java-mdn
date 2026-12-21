---
title: first()
compat: java.util.SortedSet#first
---

# first()

```java
public abstract E first()
```

## 描述

返回集合中当前的第一个（最小、最低的）元素。

"第一个"由排序方式决定，不是最早插入的元素：自然顺序下是最小值，逆序比较器下则是最大值。

集合为空时没有首元素，抛出 `NoSuchElementException`。

## 返回值

返回按本集合排序规则排在**最前面**的元素，类型为 `E`。

## 异常

| 情况 | 抛出的异常 |
|---|---|
| 集合为空 | `NoSuchElementException` |

## 示例

<!-- doctest java/util/SortedSet/SortedSetJob081.java#first-basic -->
```java
SortedSet<Integer> firstScores = new TreeSet<>(Arrays.asList(30, 10, 20));
System.out.println("first() -> " + firstScores.first());
// => first() -> 10
SortedSet<Integer> firstReversed = new TreeSet<>(Collections.reverseOrder());
firstReversed.addAll(Arrays.asList(10, 20, 30));
System.out.println("逆序集 first() -> " + firstReversed.first());
// => 逆序集 first() -> 30
try {
    new TreeSet<Integer>().first();
} catch (NoSuchElementException ex) {
    System.out.println("空集 first() -> " + ex.getClass().getName());
// => 空集 first() -> java.util.NoSuchElementException
}
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.SortedSet#first}}

## 参见

- {{Jref java.util.SortedSet#last}} —— 取最后一个（最大）元素
- {{Jref java.util.SortedSet#comparator}} —— 决定"最小"的是哪个比较器
- [`SortedSet`](../index.md) —— 这个接口的全部成员
