---
title: offer()
compat: java.util.PriorityQueue#offer
---

# offer()

```java
public boolean offer(E element)
```

## 描述

`PriorityQueue` 的 **`offer`** 把指定元素插入优先队列，插入后维护堆序并返回 `true`；它的行为与 `add` 完全相同。

因为优先队列是无界的，合法元素的插入不会失败，所以返回值总是 `true`。新元素会沿着堆向上调整到合适的位置，使队首仍是最小元素。

## 参数

<dl class="api-list">
<dt><code>element</code></dt>
<dd>要插入优先队列的元素。不能为 <code>null</code>，且必须能与队列中现有元素按队列的排序规则比较。</dd>
</dl>

## 返回值

总是返回 `true`（与 `Queue.offer` 的规定一致）：队列无界，元素插入不会失败。

## 异常

| 情况 | 抛出的异常 |
|---|---|
| 元素无法与队列中现有元素按该优先队列的排序规则比较 | `ClassCastException` |
| 元素为 `null` | `NullPointerException` |

## 示例

**入队与空值检查**

<!-- doctest java/util/PriorityQueue/PriorityQueueJob065.java#offer-basic -->
```java
PriorityQueue<Integer> offered = new PriorityQueue<>();
System.out.println("offer(3) -> " + offered.offer(3));
// => offer(3) -> true
System.out.println("offer(1) -> " + offered.offer(1));
// => offer(1) -> true
System.out.println("offer 后队首 -> " + offered.peek());
// => offer 后队首 -> 1
try {
    offered.offer(null);
} catch (NullPointerException e) {
    System.out.println("offer(null) 抛: " + e.getClass().getSimpleName());
// => offer(null) 抛: NullPointerException
}
```
<!-- /doctest -->

插入较小元素后队首随之改变；`null` 不被允许，直接抛 `NullPointerException`。

## 版本兼容性

{{Compat java.util.PriorityQueue#offer}}

## 参见

- {{Jref java.util.PriorityQueue#add}} —— 与 `offer` 等效的入队方法
- {{Jref java.util.PriorityQueue#poll}} —— 取出并移除队首元素
- [`PriorityQueue`](../index.md) —— 这个类型的全部成员
