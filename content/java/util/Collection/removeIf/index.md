---
title: removeIf()
compat: java.util.Collection#removeIf
generated: true
---

# removeIf()

按条件删掉所有满足条件的元素，返回有没有删过

`Collection` 的 `removeIf` 是实例方法，接收 1 个参数，返回 `boolean`。

```java
public boolean removeIf(java.util.function.Predicate<? super E> filter)
```

> 规范原文：Removes all of the elements of this collection that satisfy the given predicate. Errors or runtime exceptions thrown during iteration or by the predicate are relayed to the caller

## 参数

*下面的释义是 javadoc 原文。*

<dl class="api-list">
<dt><code>filter</code></dt>
<dd>a predicate which returns true for elements to be removed</dd>
</dl>

## 返回值

true if any elements were removed

## 异常

| 情况 | 抛出的异常 |
|---|---|
| if the specified filter is null | `NullPointerException` |
| if elements cannot be removed from this collection. Implementations ma… | `UnsupportedOperationException` |

## 示例

<!-- 示例待补 -->

这个成员还没有手写示例；签名、参数与规范原文已经能查清事实，示例等写它的时候补。

## 版本兼容性

{{Compat java.util.Collection#removeIf}}

## 参见

- {{Jref java.util.Collection#add}} —— 同类的方法，放在一起看更清楚
- {{Jref java.util.Collection#addAll}} —— 同类的方法，放在一起看更清楚
- [`Collection`](../index.md) —— 这个类型的全部成员