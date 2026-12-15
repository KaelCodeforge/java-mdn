---
title: forEachRemaining()
compat: java.util.Spliterator#forEachRemaining
generated: true
---

# forEachRemaining()

`Spliterator` 的 `forEachRemaining` 是实例方法，接收 1 个参数。

```java
public void forEachRemaining(java.util.function.Consumer<? super T> action)
```

> 规范原文：If a remaining element exists, performs the given action on it, returning true; else returns false. If this Spliterator is #ORDERED the action is performed on the next element in encounter order. Exceptions thrown by the action are relayed to the caller

## 参数

*下面的释义是 javadoc 原文。*

<dl class="api-list">
<dt><code>action</code></dt>
<dd>The action</dd>
</dl>

## 返回值

false if no remaining elements existed upon entry to this method, else true

## 异常

| 情况 | 抛出的异常 |
|---|---|
| if the specified action is null | `NullPointerException` |

## 示例

<!-- 示例待补 -->

这个成员还没有手写示例；签名、参数与规范原文已经能查清事实，示例等写它的时候补。

## 版本兼容性

{{Compat java.util.Spliterator#forEachRemaining}}

## 参见

- {{Jref java.util.Spliterator#characteristics}} —— 同类的方法，放在一起看更清楚
- {{Jref java.util.Spliterator#estimateSize}} —— 同类的方法，放在一起看更清楚
- [`Spliterator`](../index.md) —— 这个类型的全部成员