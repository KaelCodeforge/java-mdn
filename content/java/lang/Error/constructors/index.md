---
title: Error(...)
compat: java.lang.Error#constructors
generated: true
---

# Error(...)

`Error` 的构造器重载组，共 5 个重载，参数形状见下面的签名块。

```java
public Error()
public Error(String message)
public Error(String message, Throwable cause)
protected Error(String message, Throwable cause, boolean enableSuppression, boolean writableStackTrace)
public Error(Throwable cause)
```

> 规范原文：An Error is a subclass of Throwable that indicates serious problems that a reasonable application should not try to catch. Most such errors are abnormal conditions. The ThreadDeath error, though a "normal" condition, is also a subclass of Error because most applications should not try to catch it. A method is not required to declare in its throws clause any subclasses of Error that might be thrown…

> 其余重载：Constructs a new error with the specified detail message. The cause is not initialized, and may subsequently be initialized by a call to #initCause

> 其余重载：Constructs a new error with the specified detail message and cause. Note that the detail message associated with cause is not automatically incorporated in this error's detail message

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

{{Compat java.lang.Error#Error, java.lang.Error#Error-String, java.lang.Error#Error-String-Throwable, java.lang.Error#Error-String-Throwable-boolean-boolean, java.lang.Error#Error-Throwable}}

## 参见

- [`Error`](../index.md) —— 这个类型的全部成员