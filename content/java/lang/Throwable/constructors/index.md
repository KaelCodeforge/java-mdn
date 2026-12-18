---
title: Throwable(...)
compat: java.lang.Throwable#constructors
generated: true
---

# Throwable(...)

`Throwable` 的构造器重载组，共 5 个重载，参数形状见下面的签名块。

```java
public Throwable()
public Throwable(String message)
public Throwable(String message, Throwable cause)
protected Throwable(String message, Throwable cause, boolean enableSuppression, boolean writableStackTrace)
public Throwable(Throwable cause)
```

> 规范原文：Message for trying to suppress oneself

> 其余重载：Constructs a new throwable with the specified detail message. The cause is not initialized, and may subsequently be initialized by a call to #initCause. The #fillInStackTrace() method is called to initialize the stack trace data in the newly created throwable

> 其余重载：Constructs a new throwable with the specified detail message and cause. Note that the detail message associated with cause is not automatically incorporated in this throwable's detail message. The #fillInStackTrace() method is called to initialize the stack trace data in the newly created throwable

## 参数

*下面的释义是 javadoc 原文。*

<dl class="api-list">
<dt><code>message</code></dt>
<dd>the detail message. The detail message is saved for later retrieval by the #getMessage() m…</dd>
<dt><code>cause</code></dt>
<dd>the cause (which is saved for later retrieval by the #getCause() method). (A null value is…</dd>
<dt><code>enableSuppression</code></dt>
<dd>whether or not suppression is enabled or disabled</dd>
<dt><code>writableStackTrace</code></dt>
<dd>whether or not the stack trace should be writable</dd>
</dl>

## 返回值

没有返回值。

## 示例

<!-- 示例待补 -->

这个成员还没有手写示例；签名、参数与规范原文已经能查清事实，示例等写它的时候补。

## 版本兼容性

{{Compat java.lang.Throwable#Throwable, java.lang.Throwable#Throwable-String, java.lang.Throwable#Throwable-String-Throwable, java.lang.Throwable#Throwable-String-Throwable-boolean-boolean, java.lang.Throwable#Throwable-Throwable}}

## 参见

- {{Jref java.lang.Throwable#addSuppressed}} —— 同类的方法，放在一起看更清楚
- {{Jref java.lang.Throwable#fillInStackTrace}} —— 同类的方法，放在一起看更清楚
- [`Throwable`](../index.md) —— 这个类型的全部成员