---
title: EventListenerProxy(...)
compat: java.util.EventListenerProxy#EventListenerProxy
generated: true
---

# EventListenerProxy(...)

`EventListenerProxy` 的构造器重载组，只有一个重载，参数形状见下面的签名块。

```java
public EventListenerProxy(T listener)
```

> 规范原文：An abstract wrapper class for an EventListener class which associates a set of additional parameters with the listener. Subclasses must provide the storage and accessor methods for the additional arguments or parameters. For example, a bean which supports named properties would have a two argument method signature for adding a PropertyChangeListener for a property: &lt;pre&gt; public void addPrope…

## 参数

*参数名取自 JDK 源码；javadoc 没写每个参数的说明。*

<dl class="api-list">
<dt><code>listener</code></dt>
<dd>javadoc 里没有这个参数的说明。</dd>
</dl>

## 返回值

返回 ``。javadoc 没单独写 `@return`，语义见上面的规范原文。

## 示例

<!-- 示例待补 -->

这个成员还没有手写示例；签名、参数与规范原文已经能查清事实，示例等写它的时候补。

## 版本兼容性

{{Compat java.util.EventListenerProxy#EventListenerProxy}}

## 参见

- {{Jref java.util.EventListenerProxy#getListener}} —— 同类的方法，放在一起看更清楚
- [`EventListenerProxy`](../index.md) —— 这个类型的全部成员