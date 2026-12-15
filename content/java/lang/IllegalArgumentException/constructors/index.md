---
title: IllegalArgumentException(...)
compat: java.lang.IllegalArgumentException#constructors
generated: true
---

# IllegalArgumentException(...)

`IllegalArgumentException` 的构造器重载组，共 4 个重载，参数形状见下面的签名块。

```java
public IllegalArgumentException()
public IllegalArgumentException(String str)
public IllegalArgumentException(String message, Throwable cause)
public IllegalArgumentException(Throwable cause)
```

> 规范原文：Thrown to indicate that a method has been passed an illegal or inappropriate argument

> 其余重载：Constructs an IllegalArgumentException with the specified detail message

> 其余重载：Constructs a new exception with the specified detail message and cause. Note that the detail message associated with cause is not automatically incorporated in this exception's detail message

## 参数

*下面的释义是 javadoc 原文。*

<dl class="api-list">
<dt><code>str</code></dt>
<dd>the detail message</dd>
<dt><code>message</code></dt>
<dd>the detail message (which is saved for later retrieval by the Throwable#getMessage() metho…</dd>
<dt><code>cause</code></dt>
<dd>the cause (which is saved for later retrieval by the Throwable#getCause() method). (A null…</dd>
</dl>

## 返回值

返回 ``。javadoc 没单独写 `@return`，语义见上面的规范原文。

## 示例

<!-- 示例待补 -->

这个成员还没有手写示例；签名、参数与规范原文已经能查清事实，示例等写它的时候补。

## 版本兼容性

{{Compat java.lang.IllegalArgumentException#IllegalArgumentException, java.lang.IllegalArgumentException#IllegalArgumentException-String, java.lang.IllegalArgumentException#IllegalArgumentException-String-Throwable, java.lang.IllegalArgumentException#IllegalArgumentException-Throwable}}

## 参见

- [`IllegalArgumentException`](../index.md) —— 这个类型的全部成员