---
title: element()
compat: java.util.ArrayDeque#element
---

# element()

```java
public E element()
```

## 描述

`ArrayDeque` 的 **`element`** 取出（但不移除）队列所代表的队头元素，也就是双端队列的第一个元素；等价于 `getFirst`。它与 `peek` 的区别在于：队列为空时 `element` 会抛出异常，而不是返回 `null`。

这是 `Queue` 接口定义的方法，适合「队列按约定不可能为空」的场景；如果空队列属于正常情况，应使用返回 `null` 的 `peek` 或 `peekFirst`。

## 返回值

返回队列的**队头元素**（第一个元素），元素仍留在队列中，队列内容不变。队列为空时没有元素可返回，抛出 `NoSuchElementException`。

## 异常

| 情况 | 抛出的异常 |
|---|---|
| 双端队列为空 | `NoSuchElementException` |

## 示例

<!-- doctest java/util/ArrayDeque/ArrayDequeJob034.java#element-basic -->
```java
{
ArrayDeque<String> deque = new ArrayDeque<>(Arrays.asList("a", "b"));
System.out.println("element() -> " + deque.element() + "，队列仍为 " + deque);
// => element() -> a，队列仍为 [a, b]
deque.clear();
try {
    deque.element();
} catch (NoSuchElementException ex) {
    System.out.println("空队列 element() -> " + ex.getClass().getName());
// => 空队列 element() -> java.util.NoSuchElementException
}

}
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.ArrayDeque#element}}

## 参见

- {{Jref java.util.ArrayDeque#peek}}：队头元素，空队列返回 `null`
- {{Jref java.util.ArrayDeque#getFirst}}：等价的 `Deque` 方法
- {{Jref java.util.ArrayDeque#remove}}：取出并移除队头元素
- [`ArrayDeque`](../index.md)：这个类型的全部成员
