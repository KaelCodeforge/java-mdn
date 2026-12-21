---
title: peek()
compat: java.util.Queue#peek
---

# peek()

```java
public abstract E peek()
```

## 描述

`peek()` 查看队列的队头但**不移除**它；如果队列为空，则返回 `null`。

它与 {{Jref java.util.Queue#element}} 的唯一区别在于队列为空时的行为：`peek()` 不抛异常，而是返回 `null`。

## 返回值

返回 `E`：队列非空时返回队头元素，队列内容保持不变；队列为空时返回 `null`。

## 示例

<!-- doctest java/util/Queue/QueueJob083.java#peek-basic -->
```java
Queue<String> queue = new LinkedList<String>();
System.out.println("空队列 peek: " + queue.peek());
// => 空队列 peek: null
queue.offer("甲");
queue.offer("乙");
System.out.println("peek 返回: " + queue.peek() + "，队列不变: " + queue);
// => peek 返回: 甲，队列不变: [甲, 乙]
System.out.println("peek 不取出队头，poll 才取出: " + queue.poll());
// => peek 不取出队头，poll 才取出: 甲
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.Queue#peek}}

## 参见

- {{Jref java.util.Queue#element}}：队列为空时抛出 `NoSuchElementException`
- {{Jref java.util.Queue#poll}}：取出并移除队头
- [`Queue`](../index.md) —— 这个类型的全部成员
