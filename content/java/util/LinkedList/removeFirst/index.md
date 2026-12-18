---
title: removeFirst()
compat: java.util.LinkedList#removeFirst
---

# removeFirst()

```java
public E removeFirst()
```

## 描述

移除并返回列表的第一个元素。与 `poll()` / `pollFirst()` 不同，**列表为空时它抛异常**而不是返回 `null`。

它实现 `Deque.removeFirst` 的语义，`pop()` 和无参的 `remove()` 最终都调用它。如果需要空列表时安全返回 `null`，改用 `poll()` 或 `pollFirst()`。

## 返回值

返回被移除的第一个元素。

## 异常

| 情况 | 抛出的异常 |
|---|---|
| 列表为空 | `NoSuchElementException` |

## 示例

<!-- doctest java/util/LinkedList/LinkedListJob31.java#removeFirst-basic -->
```java
LinkedList<String> list6 = new LinkedList<>(Arrays.asList("a", "b", "c"));
System.out.println("removeFirst() = " + list6.removeFirst());
// => removeFirst() = a
System.out.println("之后 = " + list6);
// => 之后 = [b, c]
```
<!-- /doctest -->

空列表时：

<!-- doctest java/util/LinkedList/LinkedListJob31.java#removeFirst-empty -->
```java
LinkedList<String> empty3 = new LinkedList<>();
try {
    empty3.removeFirst();
} catch (NoSuchElementException e) {
    System.out.println("空列表 removeFirst() -> " + e.getClass().getName() + ": " + e.getMessage());
// => 空列表 removeFirst() -> java.util.NoSuchElementException: null
}
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.LinkedList#removeFirst}}

## 参见

- {{Jref java.util.LinkedList#removeLast}}：移除并返回最后一个元素
- {{Jref java.util.LinkedList#pop}}：栈操作，等价于 `removeFirst()`
- {{Jref java.util.LinkedList#pollFirst}}：空列表时返回 `null`
- {{Jref java.util.LinkedList#getFirst}}：只读取第一个元素，不删除
- [`LinkedList`](../index.md) —— 这个类型的全部成员
