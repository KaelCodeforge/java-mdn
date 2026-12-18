---
title: add()
compat: java.util.Queue#add
---

# add()

```java
public abstract boolean add(E element)
```

## 描述

`add()` 在**不违反容量限制**的前提下立即把元素插入队列：成功时返回 `true`；如果当前没有可用空间，则抛出 `IllegalStateException`。

这是「失败时抛异常」的插入形式；在容量受限的队列中，如果队列满属于正常情况，应改用 {{Jref java.util.Queue#offer}}，它在插不进去时返回 `false`。

## 参数

<dl class="api-list">
<dt><code>element</code></dt>
<dd>要加入队列的元素。</dd>
</dl>

## 返回值

返回 `boolean`。按 `Collection.add` 的约定，元素成功加入队列时返回 `true`。因容量限制当前无法加入时不会返回 `false`，而是抛出 `IllegalStateException`。

## 异常

| 情况 | 抛出的异常 |
|---|---|
| 因容量限制当前无法添加该元素（例如有界队列已满） | `IllegalStateException` |
| 指定元素的类型不允许加入此队列 | `ClassCastException` |
| 指定元素为 `null` 且此队列不允许 `null` 元素 | `NullPointerException` |
| 指定元素的某个属性不允许加入此队列 | `IllegalArgumentException` |

后三项是否真的抛出取决于具体队列的实现。

## 示例

**成功入队**

<!-- doctest java/util/Queue/QueueJob083.java#add-success -->
```java
Queue<String> queue = new LinkedList<String>();
System.out.println("add 返回: " + queue.add("甲"));
// => add 返回: true
System.out.println("队列内容: " + queue);
// => 队列内容: [甲]
```
<!-- /doctest -->

**有界队列已满时抛出 `IllegalStateException`**

<!-- doctest java/util/Queue/QueueJob083.java#add-capacity-full -->
```java
Queue<String> bounded = new ArrayBlockingQueue<String>(1);
bounded.add("甲");
try {
    bounded.add("乙");
} catch (IllegalStateException e) {
    System.out.println("容量已满 add 抛: " + e.getClass().getSimpleName() + ": " + e.getMessage());
// => 容量已满 add 抛: IllegalStateException: Queue full
}
System.out.println("队列仍为: " + bounded);
// => 队列仍为: [甲]
```
<!-- /doctest -->

**不允许 `null` 的队列拒绝 `null`**

<!-- doctest java/util/Queue/QueueJob083.java#add-null -->
```java
Queue<String> deque = new ArrayDeque<String>();
try {
    deque.add(null);
} catch (NullPointerException e) {
    System.out.println("不接受 null 的队列 add(null) 抛: " + e.getClass().getSimpleName());
// => 不接受 null 的队列 add(null) 抛: NullPointerException
}
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.Queue#add}}

## 参见

- {{Jref java.util.Queue#offer}}：插不进去时返回 `false`，有界队列的常用形式
- {{Jref java.util.Queue#remove}}：取出队头
- [`Queue`](../index.md) —— 这个类型的全部成员
