---
title: ServiceConfigurationError(...)
compat: java.util.ServiceConfigurationError#constructors
generated: true
---

# ServiceConfigurationError(...)

`ServiceConfigurationError` 的构造器重载组，共 2 个重载，参数形状见下面的签名块。

```java
public ServiceConfigurationError(String msg)
public ServiceConfigurationError(String msg, Throwable cause)
```

> 规范原文：Error thrown when something goes wrong while loading a service provider. This error will be thrown in the following situations: &lt;ul&gt; &lt;li&gt; The format of a provider-configuration file violates the &lt;a href="ServiceLoader.html#format"&gt;specification&lt;/a&gt;; &lt;/li&gt; &lt;li&gt; An IOException occurs while reading a provider-configuration file; &lt;/li&gt; &lt;li&gt; A concrete pr…

> 其余重载：Constructs a new instance with the specified message and cause

## 参数

*下面的释义是 javadoc 原文。*

<dl class="api-list">
<dt><code>msg</code></dt>
<dd>The message, or null if there is no message</dd>
<dt><code>cause</code></dt>
<dd>The cause, or null if the cause is nonexistent or unknown</dd>
</dl>

## 返回值

返回 ``。javadoc 没单独写 `@return`，语义见上面的规范原文。

## 示例

<!-- 示例待补 -->

这个成员还没有手写示例；签名、参数与规范原文已经能查清事实，示例等写它的时候补。

## 版本兼容性

{{Compat java.util.ServiceConfigurationError#ServiceConfigurationError-String, java.util.ServiceConfigurationError#ServiceConfigurationError-String-Throwable}}

## 参见

- [`ServiceConfigurationError`](../index.md) —— 这个类型的全部成员