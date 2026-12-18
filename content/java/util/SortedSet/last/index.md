---
title: last()
compat: java.util.SortedSet#last
---

# last()

```java
public abstract E last()
```

## 描述

返回集合中当前的最后一个（最大、最高的）元素。

自然顺序下是最大值，逆序比较器下是最小值。

集合为空时没有末元素，抛出 `NoSuchElementException`。

## 返回值

返回按本集合排序规则排在**最后面**的元素，类型为 `E`。

## 异常

| 情况 | 抛出的异常 |
|---|---|
| 集合为空 | `NoSuchElementException` |

## 示例

<!-- doctest java/util/SortedSet/SortedSetJob081.java#last-basic -->
```java
SortedSet<Integer> lastScores = new TreeSet<>(Arrays.asList(30, 10, 20));
System.out.println("last() -> " + lastScores.last());
// => last() -> 30
SortedSet<Integer> lastReversed = new TreeSet<>(Collections.reverseOrder());
lastReversed.addAll(Arrays.asList(10, 20, 30));
System.out.println("逆序集 last() -> " + lastReversed.last());
// => 逆序集 last() -> 10
try {
    new TreeSet<Integer>().last();
} catch (NoSuchElementException ex) {
    System.out.println("空集 last() -> " + ex.getClass().getName());
// => 空集 last() -> java.util.NoSuchElementException
}
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.SortedSet#last}}

## 参见

- {{Jref java.util.SortedSet#first}} —— 取第一个（最小）元素
- {{Jref java.util.SortedSet#headSet}} —— 取严格小于某个值的元素视图
- [`SortedSet`](../index.md) —— 这个接口的全部成员
