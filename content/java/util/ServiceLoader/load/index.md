---
title: load()
compat: java.util.ServiceLoader#load
generated: true
---

# load()

`ServiceLoader` 的 `load` 是静态方法，接收 1 个参数，返回 `ServiceLoader<S>`，共 2 个重载。

```java
public static ServiceLoader<S> load(Class<S>)
public static ServiceLoader<S> load(Class<S>, ClassLoader)
```

> 规范原文：Creates a new service loader for the given service type, using the current thread's loader. An invocation of this convenience method of the form &lt;blockquote&gt;&lt;pre&gt; ServiceLoader.load(service)&lt;/pre&gt;&lt;/blockquote&gt; is equivalent to &lt;blockquote&gt;&lt;pre&gt; ServiceLoader.load(service, Thread.currentThread().getContextClassLoader())&lt;/pre&gt;&lt;/blockquote&gt;

> 其余重载：Creates a new service loader for the given service type and class loader

## 参数

*下面的释义是 javadoc 原文。*

<dl class="api-list">
<dt><code>&lt;S&gt;</code></dt>
<dd>the class of the service type</dd>
<dt><code>service</code></dt>
<dd>The interface or abstract class representing the service</dd>
<dt><code>loader</code></dt>
<dd>The class loader to be used to load provider-configuration files and provider classes, or…</dd>
</dl>

## 返回值

A new service loader

## 示例

<!-- 示例待补 -->

这个成员还没有手写示例；签名、参数与规范原文已经能查清事实，示例等写它的时候补。

## 版本兼容性

{{Compat java.util.ServiceLoader#load-Class, java.util.ServiceLoader#load-Class-ClassLoader}}

## 参见

- {{Jref java.util.ServiceLoader#iterator}} —— 同类的方法，放在一起看更清楚
- {{Jref java.util.ServiceLoader#loadInstalled}} —— 同类的方法，放在一起看更清楚
- [`ServiceLoader`](../index.md) —— 这个类型的全部成员