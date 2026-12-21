---
title: element()
compat: java.util.Queue#element
---

# element()

```java
public abstract E element()
```

## 描述

`element()` 查看队列的队头但**不移除**它。它与 {{Jref java.util.Queue#peek}} 的唯一区别在于队列为空时的行为：队列为空时 `element()` 抛出 `NoSuchElementException`。

## 返回值

返回 `E`，队列的队头元素，队列内容保持不变。队列为空时不返回，直接抛出 `NoSuchElementException`。

## 异常

| 情况 | 抛出的异常 |
|---|---|
| 队列为空 | `NoSuchElementException` |

## 示例

<!-- doctest java/util/Queue/QueueJob083.java#element-basic -->
```java
Queue<String> queue = new LinkedList<String>();
queue.offer("甲");
queue.offer("乙");
System.out.println("element 返回: " + queue.element() + "，队列不变: " + queue);
// => element 返回: 甲，队列不变: [甲, 乙]
System.out.println("连续 element 相同: " + queue.element().equals(queue.element()));
// => 连续 element 相同: true
queue.clear();
try {
    queue.element();
} catch (NoSuchElementException e) {
    System.out.println("空队列 element 抛: " + e.getClass().getSimpleName());
// => 空队列 element 抛: NoSuchElementException
}
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.Queue#element}}

## 参见

- {{Jref java.util.Queue#peek}}：队列为空时返回 `null` 而不是抛异常
- {{Jref java.util.Queue#remove}}：取出并移除队头
- [`Queue`](../index.md) —— 这个类型的全部成员
