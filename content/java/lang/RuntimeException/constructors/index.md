---
title: RuntimeException(...)
compat: java.lang.RuntimeException#constructors
generated: true
---

# RuntimeException(...)

`RuntimeException` 的构造器重载组，共 5 个重载，参数形状见下面的签名块。

```java
public RuntimeException()
public RuntimeException(String message)
public RuntimeException(String message, Throwable cause)
protected RuntimeException(String message, Throwable cause, boolean enableSuppression, boolean writableStackTrace)
public RuntimeException(Throwable cause)
```

> 规范原文：RuntimeException is the superclass of those exceptions that can be thrown during the normal operation of the Java Virtual Machine. RuntimeException and its subclasses are unchecked exceptions. Unchecked exceptions do not need to be declared in a method or constructor's throws clause if they can be thrown by the execution of the method or constructor and propagate outside the method or constructor…

> 其余重载：Constructs a new runtime exception with the specified detail message. The cause is not initialized, and may subsequently be initialized by a call to #initCause

> 其余重载：Constructs a new runtime exception with the specified detail message and cause. Note that the detail message associated with cause is not automatically incorporated in this runtime exception's detail message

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

{{Compat java.lang.RuntimeException#RuntimeException, java.lang.RuntimeException#RuntimeException-String, java.lang.RuntimeException#RuntimeException-String-Throwable, java.lang.RuntimeException#RuntimeException-String-Throwable-boolean-boolean, java.lang.RuntimeException#RuntimeException-Throwable}}

## 参见

- [`RuntimeException`](../index.md) —— 这个类型的全部成员