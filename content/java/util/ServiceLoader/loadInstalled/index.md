---
title: loadInstalled()
compat: java.util.ServiceLoader#loadInstalled
generated: true
---

# loadInstalled()

`ServiceLoader` 的 `loadInstalled` 是静态方法，接收 1 个参数，返回 `ServiceLoader<S>`。

```java
public static ServiceLoader<S> loadInstalled(Class<S>)
```

> 规范原文：Creates a new service loader for the given service type, using the extension class loader. This convenience method simply locates the extension class loader, call it extClassLoader, and then returns &lt;blockquote&gt;&lt;pre&gt; ServiceLoader.load(service, extClassLoader)&lt;/pre&gt;&lt;/blockquote&gt; If the extension class loader cannot be found then the system class loader is used; if there is…

## 参数

*下面的释义是 javadoc 原文。*

<dl class="api-list">
<dt><code>&lt;S&gt;</code></dt>
<dd>the class of the service type</dd>
<dt><code>service</code></dt>
<dd>The interface or abstract class representing the service</dd>
</dl>

## 返回值

A new service loader

## 示例

<!-- 示例待补 -->

这个成员还没有手写示例；签名、参数与规范原文已经能查清事实，示例等写它的时候补。

## 版本兼容性

{{Compat java.util.ServiceLoader#loadInstalled}}

## 参见

- {{Jref java.util.ServiceLoader#iterator}} —— 同类的方法，放在一起看更清楚
- {{Jref java.util.ServiceLoader#load-Class}} —— 同类的方法，放在一起看更清楚
- [`ServiceLoader`](../index.md) —— 这个类型的全部成员