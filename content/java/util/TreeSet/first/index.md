---
title: first()
compat: java.util.TreeSet#first
---

# first()

```java
public E first()
```

## 描述

`TreeSet` 的 **`first`** 返回集合中当前的第一个（最小）元素（按自然顺序或构造时传入的比较器）。它只读取，不移除元素。

## 返回值

返回集合中的第一个（最小）元素；集合非空时返回的就是集合中已有的那个元素对象。集合为空时抛 `NoSuchElementException`。如果只是想取出并同时移除最小元素、且能接受空集合返回 `null`，用 `pollFirst`。

## 异常

| 情况 | 抛出的异常 |
|---|---|
| 集合为空 | `NoSuchElementException` |

## 示例

**取最小元素与空集合异常**

<!-- doctest java/util/TreeSet/TreeSetJob043.java#first-basic -->
```java
TreeSet<String> firstSet = new TreeSet<>();
firstSet.add("b");
firstSet.add("a");
firstSet.add("c");
System.out.println("first() -> " + firstSet.first());
// => first() -> a
try {
    new TreeSet<String>().first();
} catch (NoSuchElementException ex) {
    System.out.println("空集合 first() -> " + ex.getClass().getSimpleName());
// => 空集合 first() -> NoSuchElementException
}
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.TreeSet#first}}

## 参见

- {{Jref java.util.TreeSet#last}} —— 最大元素
- {{Jref java.util.TreeSet#pollFirst}} —— 取出并移除最小元素
- {{Jref java.util.TreeSet#isEmpty}} —— 判断是否为空
- [`TreeSet`](../index.md) —— 这个类型的全部成员
