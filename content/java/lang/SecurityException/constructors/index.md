---
title: SecurityException(...)
compat: java.lang.SecurityException#constructors
generated: true
---

# SecurityException(...)

`SecurityException` 的构造器重载组，共 4 个重载，参数形状见下面的签名块。

```java
public SecurityException()
public SecurityException(String str)
public SecurityException(String message, Throwable cause)
public SecurityException(Throwable cause)
```

> 规范原文：Thrown by the security manager to indicate a security violation

> 其余重载：Constructs a SecurityException with the specified detail message

> 其余重载：Creates a SecurityException with the specified detail message and cause

## 参数

*下面的释义是 javadoc 原文。*

<dl class="api-list">
<dt><code>str</code></dt>
<dd>the detail message</dd>
<dt><code>message</code></dt>
<dd>the detail message (which is saved for later retrieval by the #getMessage() method)</dd>
<dt><code>cause</code></dt>
<dd>the cause (which is saved for later retrieval by the #getCause() method). (A null value is…</dd>
</dl>

## 返回值

返回 ``。javadoc 没单独写 `@return`，语义见上面的规范原文。

## 示例

<!-- 示例待补 -->

这个成员还没有手写示例；签名、参数与规范原文已经能查清事实，示例等写它的时候补。

## 版本兼容性

{{Compat java.lang.SecurityException#SecurityException, java.lang.SecurityException#SecurityException-String, java.lang.SecurityException#SecurityException-String-Throwable, java.lang.SecurityException#SecurityException-Throwable}}

## 参见

- [`SecurityException`](../index.md) —— 这个类型的全部成员