---
title: addObserver()
compat: java.util.Observable#addObserver
generated: true
---

# addObserver()

`Observable` 的 `addObserver` 是实例方法，接收 1 个参数。

```java
public void addObserver(java.util.Observer value)
```

> 规范原文：Adds an observer to the set of observers for this object, provided that it is not the same as some observer already in the set. The order in which notifications will be delivered to multiple observers is not specified. See the class comment

## 参数

*下面的释义是 javadoc 原文。*

<dl class="api-list">
<dt><code>value</code></dt>
<dd>an observer to be added</dd>
</dl>

## 返回值

没有返回值（`void`），调用它只为产生副作用。

## 异常

| 情况 | 抛出的异常 |
|---|---|
| if the parameter o is null | `NullPointerException` |

## 示例

<!-- 示例待补 -->

这个成员还没有手写示例；签名、参数与规范原文已经能查清事实，示例等写它的时候补。

## 版本兼容性

{{Compat java.util.Observable#addObserver}}

## 参见

- {{Jref java.util.Observable#countObservers}} —— 同类的方法，放在一起看更清楚
- {{Jref java.util.Observable#deleteObserver}} —— 同类的方法，放在一起看更清楚
- [`Observable`](../index.md) —— 这个类型的全部成员