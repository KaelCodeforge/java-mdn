---
title: ExceptionInInitializerError(...)
compat: java.lang.ExceptionInInitializerError#constructors
generated: true
---

# ExceptionInInitializerError(...)

`ExceptionInInitializerError` 的构造器重载组，共 3 个重载，参数形状见下面的签名块。

```java
public ExceptionInInitializerError()
public ExceptionInInitializerError(String str)
public ExceptionInInitializerError(Throwable thrown)
```

> 规范原文：Signals that an unexpected exception has occurred in a static initializer. An ExceptionInInitializerError is thrown to indicate that an exception occurred during evaluation of a static initializer or the initializer for a static variable. As of release 1.4, this exception has been retrofitted to conform to the general purpose exception-chaining mechanism. The "saved throwable object" that may be p…

> 其余重载：Constructs an ExceptionInInitializerError with the specified detail message string. A detail message is a String that describes this particular exception. The detail message string is saved for later retrieval by the Throwable#getMessage() method. There is no saved throwable object

> 其余重载：Constructs a new ExceptionInInitializerError class by saving a reference to the Throwable object thrown for later retrieval by the #getException() method. The detail message string is set to null

## 参数

*下面的释义是 javadoc 原文。*

<dl class="api-list">
<dt><code>str</code></dt>
<dd>the detail message</dd>
<dt><code>thrown</code></dt>
<dd>The exception thrown</dd>
</dl>

## 返回值

返回 ``。javadoc 没单独写 `@return`，语义见上面的规范原文。

## 示例

<!-- 示例待补 -->

这个成员还没有手写示例；签名、参数与规范原文已经能查清事实，示例等写它的时候补。

## 版本兼容性

{{Compat java.lang.ExceptionInInitializerError#ExceptionInInitializerError, java.lang.ExceptionInInitializerError#ExceptionInInitializerError-String, java.lang.ExceptionInInitializerError#ExceptionInInitializerError-Throwable}}

## 参见

- {{Jref java.lang.ExceptionInInitializerError#getCause}} —— 同类的方法，放在一起看更清楚
- {{Jref java.lang.ExceptionInInitializerError#getException}} —— 同类的方法，放在一起看更清楚
- [`ExceptionInInitializerError`](../index.md) —— 这个类型的全部成员