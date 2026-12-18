---
title: removeLast()
compat: java.util.LinkedList#removeLast
---

# removeLast()

```java
public E removeLast()
```

## 描述

移除并返回列表的最后一个元素。与 `pollLast()` 不同，**列表为空时它抛异常**而不是返回 `null`。

它实现 `Deque.removeLast` 的语义。如果需要空列表时安全返回 `null`，改用 `pollLast()`。

## 返回值

返回被移除的最后一个元素。

## 异常

| 情况 | 抛出的异常 |
|---|---|
| 列表为空 | `NoSuchElementException` |

## 示例

<!-- doctest java/util/LinkedList/LinkedListJob31.java#removeLast-basic -->
```java
LinkedList<String> list8 = new LinkedList<>(Arrays.asList("a", "b", "c"));
System.out.println("removeLast() = " + list8.removeLast());
// => removeLast() = c
System.out.println("之后 = " + list8);
// => 之后 = [a, b]
```
<!-- /doctest -->

空列表时：

<!-- doctest java/util/LinkedList/LinkedListJob31.java#removeLast-empty -->
```java
LinkedList<String> empty4 = new LinkedList<>();
try {
    empty4.removeLast();
} catch (NoSuchElementException e) {
    System.out.println("空列表 removeLast() -> " + e.getClass().getName() + ": " + e.getMessage());
// => 空列表 removeLast() -> java.util.NoSuchElementException: null
}
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.LinkedList#removeLast}}

## 参见

- {{Jref java.util.LinkedList#removeFirst}}：移除并返回第一个元素
- {{Jref java.util.LinkedList#pollLast}}：空列表时返回 `null`
- {{Jref java.util.LinkedList#getLast}}：只读取最后一个元素，不删除
- [`LinkedList`](../index.md) —— 这个类型的全部成员
