---
title: last()
compat: java.util.TreeSet#last
---

# last()

```java
public E last()
```

## 描述

`TreeSet` 的 **`last`** 返回集合中当前最大的元素（按自然顺序或构造时传入的比较器）。它只读取，不移除元素。

## 返回值

返回集合中的最后一个（最大）元素；集合非空时返回的就是集合中已有的那个元素对象。集合为空时抛 `NoSuchElementException`。如果只是想取出并同时移除最大元素、且能接受空集合返回 `null`，用 `pollLast`。

## 异常

| 情况 | 抛出的异常 |
|---|---|
| 集合为空 | `NoSuchElementException` |

## 示例

**取最大元素与空集合异常**

<!-- doctest java/util/TreeSet/TreeSetJob043.java#last-basic -->
```java
TreeSet<String> lastSet = new TreeSet<>();
lastSet.add("b");
lastSet.add("a");
lastSet.add("c");
System.out.println("last() -> " + lastSet.last());
// => last() -> c
try {
    new TreeSet<String>().last();
} catch (NoSuchElementException ex) {
    System.out.println("空集合 last() -> " + ex.getClass().getSimpleName());
// => 空集合 last() -> NoSuchElementException
}
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.TreeSet#last}}

## 参见

- {{Jref java.util.TreeSet#first}} —— 最小元素
- {{Jref java.util.TreeSet#pollLast}} —— 取出并移除最大元素
- {{Jref java.util.TreeSet#isEmpty}} —— 判断是否为空
- [`TreeSet`](../index.md) —— 这个类型的全部成员
