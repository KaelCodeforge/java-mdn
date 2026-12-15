---
title: ConcurrentModificationException(...)
compat: java.util.ConcurrentModificationException#constructors
generated: true
---

# ConcurrentModificationException(...)

`ConcurrentModificationException` 的构造器重载组，共 4 个重载，参数形状见下面的签名块。

```java
public ConcurrentModificationException()
public ConcurrentModificationException(String message)
public ConcurrentModificationException(String message, Throwable cause)
public ConcurrentModificationException(Throwable cause)
```

> 规范原文：This exception may be thrown by methods that have detected concurrent modification of an object when such modification is not permissible. For example, it is not generally permissible for one thread to modify a Collection while another thread is iterating over it. In general, the results of the iteration are undefined under these circumstances. Some Iterator implementations (including those of all…

> 其余重载：Constructs a ConcurrentModificationException with the specified detail message

> 其余重载：Constructs a new exception with the specified detail message and cause. Note that the detail message associated with cause is not automatically incorporated in this exception's detail message

## 参数

*下面的释义是 javadoc 原文。*

<dl class="api-list">
<dt><code>message</code></dt>
<dd>the detail message pertaining to this exception</dd>
<dt><code>cause</code></dt>
<dd>the cause (which is saved for later retrieval by the Throwable#getCause() method). (A null…</dd>
</dl>

## 返回值

返回 ``。javadoc 没单独写 `@return`，语义见上面的规范原文。

## 示例

<!-- 示例待补 -->

这个成员还没有手写示例；签名、参数与规范原文已经能查清事实，示例等写它的时候补。

## 版本兼容性

{{Compat java.util.ConcurrentModificationException#ConcurrentModificationException, java.util.ConcurrentModificationException#ConcurrentModificationException-String, java.util.ConcurrentModificationException#ConcurrentModificationException-String-Throwable, java.util.ConcurrentModificationException#ConcurrentModificationException-Throwable}}

## 参见

- [`ConcurrentModificationException`](../index.md) —— 这个类型的全部成员