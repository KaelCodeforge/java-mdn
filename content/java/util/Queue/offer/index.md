---
title: offer()
compat: java.util.Queue#offer
---

# offer()

```java
public abstract boolean offer(E element)
```

## 描述

`offer()` 在**不违反容量限制**的前提下立即把元素插入队列：插入成功返回 `true`，插入失败（例如有界队列已满）返回 `false`。

使用容量受限的队列时，这个方法通常比 {{Jref java.util.Queue#add}} 更可取，因为 `add` 只能通过抛出异常来表示插入失败。在大多数没有容量限制的实现中，`offer` 不会失败。

## 参数

<dl class="api-list">
<dt><code>element</code></dt>
<dd>要加入队列的元素。</dd>
</dl>

## 返回值

返回 `boolean`。元素成功加入队列时返回 `true`，否则返回 `false`（例如有界队列已满）。

## 异常

| 情况 | 抛出的异常 |
|---|---|
| 指定元素的类型不允许加入此队列 | `ClassCastException` |
| 指定元素为 `null` 且此队列不允许 `null` 元素 | `NullPointerException` |
| 指定元素的某个属性不允许加入此队列 | `IllegalArgumentException` |

后三项是否真的抛出取决于具体队列的实现；容量不足不抛异常，而是返回 `false`。

## 示例

**成功入队**

<!-- doctest java/util/Queue/QueueJob083.java#offer-success -->
```java
Queue<String> queue = new LinkedList<String>();
System.out.println("offer 返回: " + queue.offer("甲"));
// => offer 返回: true
System.out.println("队列内容: " + queue);
// => 队列内容: [甲]
```
<!-- /doctest -->

**有界队列已满时返回 `false`**

<!-- doctest java/util/Queue/QueueJob083.java#offer-full -->
```java
Queue<String> bounded = new ArrayBlockingQueue<String>(1);
System.out.println("第一次 offer: " + bounded.offer("甲"));
// => 第一次 offer: true
System.out.println("满时 offer: " + bounded.offer("乙"));
// => 满时 offer: false
System.out.println("队列内容: " + bounded);
// => 队列内容: [甲]
```
<!-- /doctest -->

**不允许 `null` 的队列拒绝 `null`**

<!-- doctest java/util/Queue/QueueJob083.java#offer-null -->
```java
Queue<String> deque = new ArrayDeque<String>();
try {
    deque.offer(null);
} catch (NullPointerException e) {
    System.out.println("不接受 null 的队列 offer(null) 抛: " + e.getClass().getSimpleName());
// => 不接受 null 的队列 offer(null) 抛: NullPointerException
}
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.Queue#offer}}

## 参见

- {{Jref java.util.Queue#add}}：插不进去时抛出 `IllegalStateException`
- {{Jref java.util.Queue#poll}}：与 `offer` 对应的「返回特殊值」取出操作
- [`Queue`](../index.md) —— 这个类型的全部成员
