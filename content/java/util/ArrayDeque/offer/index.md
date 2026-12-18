---
title: offer()
compat: java.util.ArrayDeque#offer
---

# offer()

```java
public boolean offer(E element)
```

## 描述

`ArrayDeque` 的 **`offer`** 把指定元素插入双端队列的末尾（队尾），等价于 `offerLast`。它是 `Queue` 接口约定的「尝试插入」方法：插入成功返回 `true`，失败返回 `false`（对于有容量限制的队列）。

`ArrayDeque` 容量不受限制，只要有元素就能插入，所以成功时总是返回 `true`，不会走「队列已满返回 `false`」的分支；唯一会失败的情况是传入 `null`，此时抛出 `NullPointerException`。

## 参数

<dl class="api-list">
<dt><code>element</code></dt>
<dd>要插入到队尾的元素，不能为 <code>null</code>。</dd>
</dl>

## 返回值

返回 `boolean`：元素成功插入时返回 `true`（按 `Queue.offer` 约定）；`ArrayDeque` 无容量限制，因此每次都返回 `true`。返回的是成功标志，不是元素。

## 异常

| 情况 | 抛出的异常 |
|---|---|
| `element` 为 `null` | `NullPointerException` |

## 示例

<!-- doctest java/util/ArrayDeque/ArrayDequeJob034.java#offer-basic -->
```java
{
ArrayDeque<String> deque = new ArrayDeque<>();
System.out.println("offer(a) -> " + deque.offer("a"));
// => offer(a) -> true
System.out.println("offer(b) -> " + deque.offer("b"));
// => offer(b) -> true
System.out.println("结果 -> " + deque);
// => 结果 -> [a, b]
try {
    deque.offer(null);
} catch (NullPointerException ex) {
    System.out.println("offer(null) -> " + ex.getClass().getName());
// => offer(null) -> java.lang.NullPointerException
}

}
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.ArrayDeque#offer}}

## 参见

- {{Jref java.util.ArrayDeque#offerLast}}：等价的队尾插入
- {{Jref java.util.ArrayDeque#offerFirst}}：插入队头
- {{Jref java.util.ArrayDeque#add}}：可能抛异常的尾部插入
- [`ArrayDeque`](../index.md)：这个类型的全部成员
