---
title: EventObject(...)
compat: java.util.EventObject#EventObject
generated: true
---

# EventObject(...)

`EventObject` 的构造器重载组，只有一个重载，参数形状见下面的签名块。

```java
public EventObject(Object source)
```

> 规范原文：The root class from which all event state objects shall be derived. All Events are constructed with a reference to the object, the "source", that is logically deemed to be the object upon which the Event in question initially occurred upon

## 参数

*参数名取自 JDK 源码；javadoc 没写每个参数的说明。*

<dl class="api-list">
<dt><code>source</code></dt>
<dd>javadoc 里没有这个参数的说明。</dd>
</dl>

## 返回值

返回 ``。javadoc 没单独写 `@return`，语义见上面的规范原文。

## 示例

<!-- 示例待补 -->

这个成员还没有手写示例；签名、参数与规范原文已经能查清事实，示例等写它的时候补。

## 版本兼容性

{{Compat java.util.EventObject#EventObject}}

## 参见

- {{Jref java.util.EventObject#getSource}} —— 同类的方法，放在一起看更清楚
- {{Jref java.util.EventObject#toString}} —— 同类的方法，放在一起看更清楚
- [`EventObject`](../index.md) —— 这个类型的全部成员