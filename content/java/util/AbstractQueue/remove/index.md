---
title: remove()
compat: java.util.AbstractQueue#remove
---

# remove()

```java
public E remove()
```

## 描述

检索并移除此队列的队头。与 {{Jref java.util.Queue#poll}} 的差别只在于：队列为空时本方法抛出异常，而 `poll` 返回 `null`。

`AbstractQueue` 的实现调用 {{Jref java.util.Queue#poll}}：`poll` 返回非 `null` 就把该元素作为结果返回，返回 `null`（说明队列为空）则抛出 `NoSuchElementException`。这也是 `AbstractQueue` 要求子类队列不允许 `null` 元素的原因之一：`null` 被保留用来表示「没有元素」。

## 返回值

返回 `E`：被移除的队头元素。队列为空时不返回，抛出 `NoSuchElementException`。

## 异常

| 情况 | 抛出的异常 |
|---|---|
| 此队列为空 | `NoSuchElementException` |

## 示例

<!-- doctest java/util/AbstractQueue/AbstractQueueBasics.java#remove -->
```java
BoundedQueue<String> drained = new BoundedQueue<String>(3);
drained.add("a");
drained.add("b");
System.out.println("第一次 remove: " + drained.remove() + "，剩余 " + drained);
// => 第一次 remove: a，剩余 [b]
System.out.println("第二次 remove: " + drained.remove() + "，isEmpty=" + drained.isEmpty());
// => 第二次 remove: b，isEmpty=true
try {
    drained.remove();
} catch (NoSuchElementException e) {
    System.out.println("空队列 remove: " + e.getClass().getSimpleName());
// => 空队列 remove: NoSuchElementException
}
```
<!-- /doctest -->

队列里依次有 `a`、`b`，两次 `remove` 按先进先出顺序取出 `a` 然后 `b`，取完后 `isEmpty()` 为 `true`；对空队列再调用 `remove` 抛出 `NoSuchElementException`。

## 版本兼容性

{{Compat java.util.AbstractQueue#remove}}

## 参见

- {{Jref java.util.Queue#poll}} —— 队列为空时返回 `null` 的不抛异常版本
- {{Jref java.util.AbstractQueue#element}} —— 只读取队头不移除，空队列同样抛异常
- {{Jref java.util.AbstractQueue#clear}} —— 反复调用 `poll` 清空队列
- [`AbstractQueue`](../index.md) —— 这个类型的全部成员
