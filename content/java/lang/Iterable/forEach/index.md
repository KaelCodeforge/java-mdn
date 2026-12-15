---
title: forEach()
compat: java.lang.Iterable#forEach
generated: true
---

# forEach()

`Iterable` 的 `forEach` 是实例方法，接收 1 个参数。

```java
public void forEach(java.util.function.Consumer<? super T> action)
```

> 规范原文：Performs the given action for each element of the Iterable until all elements have been processed or the action throws an exception. Unless otherwise specified by the implementing class, actions are performed in the order of iteration (if an iteration order is specified). Exceptions thrown by the action are relayed to the caller

## 参数

*下面的释义是 javadoc 原文。*

<dl class="api-list">
<dt><code>action</code></dt>
<dd>The action to be performed for each element</dd>
</dl>

## 返回值

没有返回值（`void`），调用它只为产生副作用。

## 异常

| 情况 | 抛出的异常 |
|---|---|
| if the specified action is null | `NullPointerException` |

## 示例

<!-- 示例待补 -->

这个成员还没有手写示例；签名、参数与规范原文已经能查清事实，示例等写它的时候补。

## 版本兼容性

{{Compat java.lang.Iterable#forEach}}

## 参见

- {{Jref java.lang.Iterable#iterator}} —— 同类的方法，放在一起看更清楚
- {{Jref java.lang.Iterable#spliterator}} —— 同类的方法，放在一起看更清楚
- [`Iterable`](../index.md) —— 这个类型的全部成员