---
title: ReflectiveOperationException(...)
compat: java.lang.ReflectiveOperationException#constructors
generated: true
---

# ReflectiveOperationException(...)

`ReflectiveOperationException` 的构造器重载组，共 4 个重载，参数形状见下面的签名块。

```java
public ReflectiveOperationException()
public ReflectiveOperationException(String message)
public ReflectiveOperationException(String message, Throwable cause)
public ReflectiveOperationException(Throwable cause)
```

> 规范原文：Common superclass of exceptions thrown by reflective operations in core reflection

> 其余重载：Constructs a new exception with the specified detail message. The cause is not initialized, and may subsequently be initialized by a call to #initCause

> 其余重载：Constructs a new exception with the specified detail message and cause. Note that the detail message associated with cause is not automatically incorporated in this exception's detail message

## 参数

*下面的释义是 javadoc 原文。*

<dl class="api-list">
<dt><code>message</code></dt>
<dd>the detail message. The detail message is saved for later retrieval by the #getMessage() m…</dd>
<dt><code>cause</code></dt>
<dd>the cause (which is saved for later retrieval by the #getCause() method). (A null value is…</dd>
</dl>

## 返回值

返回 ``。javadoc 没单独写 `@return`，语义见上面的规范原文。

## 示例

<!-- 示例待补 -->

这个成员还没有手写示例；签名、参数与规范原文已经能查清事实，示例等写它的时候补。

## 版本兼容性

{{Compat java.lang.ReflectiveOperationException#ReflectiveOperationException, java.lang.ReflectiveOperationException#ReflectiveOperationException-String, java.lang.ReflectiveOperationException#ReflectiveOperationException-String-Throwable, java.lang.ReflectiveOperationException#ReflectiveOperationException-Throwable}}

## 参见

- [`ReflectiveOperationException`](../index.md) —— 这个类型的全部成员