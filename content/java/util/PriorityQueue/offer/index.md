---
title: offer()
compat: java.util.PriorityQueue#offer
generated: true
---

# offer()

`PriorityQueue` 的 `offer` 是实例方法，接收 1 个参数，返回 `boolean`。

```java
public boolean offer(E element)
```

> 规范原文：Inserts the specified element into this priority queue

## 参数

*参数名取自 JDK 源码；javadoc 没写每个参数的说明。*

<dl class="api-list">
<dt><code>element</code></dt>
<dd>javadoc 里没有这个参数的说明。</dd>
</dl>

## 返回值

true (as specified by Queue#offer)

## 异常

| 情况 | 抛出的异常 |
|---|---|
| if the specified element cannot be compared with elements currently in… | `ClassCastException` |
| if the specified element is null | `NullPointerException` |

## 示例

<!-- 示例待补 -->

这个成员还没有手写示例；签名、参数与规范原文已经能查清事实，示例等写它的时候补。

## 版本兼容性

{{Compat java.util.PriorityQueue#offer}}

## 参见

- {{Jref java.util.PriorityQueue#add}} —— 同类的方法，放在一起看更清楚
- {{Jref java.util.PriorityQueue#clear}} —— 同类的方法，放在一起看更清楚
- [`PriorityQueue`](../index.md) —— 这个类型的全部成员