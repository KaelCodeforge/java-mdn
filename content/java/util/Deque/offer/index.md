---
title: offer()
compat: java.util.Deque#offer
---

# offer()

```java
public abstract boolean offer(E element)
```

## 描述

`Deque` 的 **`offer`** 把一个元素插入这个双端队列所表示的队列的尾部（即在双端队列末尾），等价于 {{Jref java.util.Deque#offerLast}}。只要不违反容量限制就立即插入并返回 `true`；没有空间时返回 `false`，**不抛异常**。

## 参数

<dl class="api-list">
<dt><code>element</code></dt>
<dd>要加入队列尾部的元素；实现不允许 <code>null</code> 时不能传 <code>null</code>。</dd>
</dl>

## 返回值

插入成功返回 `true`；因容量限制放不下时返回 `false`。容量受限的双端队列用 `offer` 比 {{Jref java.util.Deque#add}} 更合适，因为后者失败时抛异常。

## 异常

| 情况 | 抛出的异常 |
|---|---|
| 元素的类型不允许加入这个双端队列 | `ClassCastException` |
| 元素为 `null` 且该实现不允许 `null` | `NullPointerException` |
| 元素的某个属性不允许加入 | `IllegalArgumentException` |

## 示例

插入返回 `true`；实现禁止 `null` 时的行为：

<!-- doctest java/util/Deque/DequeJob041.java#offer-basic -->
```java
{
Deque<String> d = new ArrayDeque<>();
System.out.println("offer(a) -> " + d.offer("a"));
// => offer(a) -> true
System.out.println("offer(b) -> " + d.offer("b"));
// => offer(b) -> true
System.out.println("结果 -> " + d + "（加到尾部，等价 offerLast）");
// => 结果 -> [a, b]（加到尾部，等价 offerLast）
try {
    d.offer(null);
} catch (NullPointerException ex) {
    System.out.println("offer(null) -> " + ex.getClass().getName() + "（ArrayDeque 不允许 null）");
// => offer(null) -> java.lang.NullPointerException（ArrayDeque 不允许 null）
}
}
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.Deque#offer}}

## 参见

- {{Jref java.util.Deque#offerLast}}：等价的方法，名字直接点明插到尾部
- {{Jref java.util.Deque#add}}：失败时抛 `IllegalStateException` 的版本
- {{Jref java.util.Deque#offerFirst}}：插到头部
- [`Deque`](../index.md)：这个类型的全部成员
