---
title: deleteObserver()
compat: java.util.Observable#deleteObserver
generated: true
---

# deleteObserver()

`Observable` 的 `deleteObserver` 是实例方法，接收 1 个参数。

```java
public void deleteObserver(java.util.Observer value)
```

> 规范原文：Deletes an observer from the set of observers of this object. Passing &lt;CODE&gt;null&lt;/CODE&gt; to this method will have no effect

## 参数

*下面的释义是 javadoc 原文。*

<dl class="api-list">
<dt><code>value</code></dt>
<dd>the observer to be deleted</dd>
</dl>

## 返回值

没有返回值（`void`），调用它只为产生副作用。

## 示例

<!-- 示例待补 -->

这个成员还没有手写示例；签名、参数与规范原文已经能查清事实，示例等写它的时候补。

## 版本兼容性

{{Compat java.util.Observable#deleteObserver}}

## 参见

- {{Jref java.util.Observable#addObserver}} —— 同类的方法，放在一起看更清楚
- {{Jref java.util.Observable#countObservers}} —— 同类的方法，放在一起看更清楚
- [`Observable`](../index.md) —— 这个类型的全部成员