---
title: pollFirst()
compat: java.util.NavigableSet#pollFirst
---

# pollFirst()

```java
public abstract E pollFirst()
```

## 描述

`NavigableSet` 的 **`pollFirst`** 取出并**移除**集合中的第一个（最小）元素；集合为空时返回 `null`。

与直接取首元素不同，它是「取出即删除」：调用成功后集合里不再有这个元素。集合为空时也不抛异常，而是以 `null` 表示。

## 返回值

返回被移除的第一个（最小）元素；集合为空时返回 `null`。调用会修改集合（元素存在时集合大小减一）。

## 示例

**取出并删除最小元素**

<!-- doctest java/util/NavigableSet/NavigableSetJob067.java#pollFirst-basic -->
```java
NavigableSet<Integer> pollFirstSet = setOf(10, 20, 30);
System.out.println("pollFirst() -> " + pollFirstSet.pollFirst());
// => pollFirst() -> 10
System.out.println("剩余 -> " + pollFirstSet);
// => 剩余 -> [20, 30]
System.out.println("空集 pollFirst() -> " + new TreeSet<Integer>().pollFirst());
// => 空集 pollFirst() -> null
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.NavigableSet#pollFirst}}

## 参见

- {{Jref java.util.NavigableSet#pollLast}} —— 取出并移除最大元素
- {{Jref java.util.NavigableSet#iterator}} —— 正向遍历，不删除
- [`NavigableSet`](../index.md) —— 这个接口的全部成员
