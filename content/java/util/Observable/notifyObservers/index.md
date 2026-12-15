---
title: notifyObservers()
compat: java.util.Observable#notifyObservers
generated: true
---

# notifyObservers()

`Observable` 的 `notifyObservers` 是实例方法，不接收参数，共 2 个重载。

```java
public void notifyObservers()
public void notifyObservers(Object arg)
```

> 规范原文：If this object has changed, as indicated by the hasChanged method, then notify all of its observers and then call the clearChanged method to indicate that this object has no longer changed. Each observer has its update method called with two arguments: this observable object and null. In other words, this method is equivalent to: &lt;blockquote&gt; notifyObservers(null)&lt;/blockquote&gt;

> 其余重载：If this object has changed, as indicated by the hasChanged method, then notify all of its observers and then call the clearChanged method to indicate that this object has no longer changed. Each observer has its update method called with two arguments: this observable object and the arg argument

## 参数

*下面的释义是 javadoc 原文。*

<dl class="api-list">
<dt><code>arg</code></dt>
<dd>any object</dd>
</dl>

## 返回值

没有返回值（`void`），调用它只为产生副作用。

## 示例

<!-- 示例待补 -->

这个成员还没有手写示例；签名、参数与规范原文已经能查清事实，示例等写它的时候补。

## 版本兼容性

{{Compat java.util.Observable#notifyObservers, java.util.Observable#notifyObservers-Object}}

## 参见

- {{Jref java.util.Observable#addObserver}} —— 同类的方法，放在一起看更清楚
- {{Jref java.util.Observable#countObservers}} —— 同类的方法，放在一起看更清楚
- [`Observable`](../index.md) —— 这个类型的全部成员