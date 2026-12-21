---
title: element()
compat: java.util.AbstractQueue#element
---

# element()

```java
public E element()
```

## 描述

检索但不移除此队列的队头。与 {{Jref java.util.Queue#peek}} 的差别只在于：队列为空时本方法抛出异常，而 `peek` 返回 `null`。

`AbstractQueue` 的实现调用 {{Jref java.util.Queue#peek}}：`peek` 返回非 `null` 就返回它，返回 `null`（说明队列为空）则抛出 `NoSuchElementException`。它不会改变队列的内容，连续调用返回的始终是同一个队头，直到有元素被移除。

## 返回值

返回 `E`：队列的队头元素，元素仍留在队列中，没有被移除。队列为空时不返回，抛出 `NoSuchElementException`。

## 异常

| 情况 | 抛出的异常 |
|---|---|
| 此队列为空 | `NoSuchElementException` |

## 示例

<!-- doctest java/util/AbstractQueue/AbstractQueueBasics.java#element -->
```java
BoundedQueue<String> peeked = new BoundedQueue<String>(3);
peeked.add("a");
peeked.add("b");
System.out.println("element 不移除队头: " + peeked.element() + "，队列仍为 " + peeked);
// => element 不移除队头: a，队列仍为 [a, b]
System.out.println("连续调用返回同一队头: " + peeked.element().equals(peeked.element()));
// => 连续调用返回同一队头: true
peeked.remove();
System.out.println("remove 后再 element: " + peeked.element());
// => remove 后再 element: b
peeked.remove();
try {
    peeked.element();
} catch (NoSuchElementException e) {
    System.out.println("空队列 element: " + e.getClass().getSimpleName());
// => 空队列 element: NoSuchElementException
}
```
<!-- /doctest -->

队列为 `[a, b]` 时 `element()` 返回 `a`，队列内容保持不变；连续两次调用返回同一个队头。`remove()` 取走 `a` 后 `element()` 变成 `b`；队列被取空后再调用 `element()` 抛出 `NoSuchElementException`。

## 版本兼容性

{{Compat java.util.AbstractQueue#element}}

## 参见

- {{Jref java.util.Queue#peek}} —— 队列为空时返回 `null` 的不抛异常版本
- {{Jref java.util.AbstractQueue#remove}} —— 读取并移除队头，空队列同样抛异常
- [`AbstractQueue`](../index.md) —— 这个类型的全部成员
