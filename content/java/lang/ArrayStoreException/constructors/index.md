---
title: ArrayStoreException(...)
compat: java.lang.ArrayStoreException#constructors
generated: true
---

# ArrayStoreException(...)

`ArrayStoreException` 的构造器重载组，共 2 个重载，参数形状见下面的签名块。

```java
public ArrayStoreException()
public ArrayStoreException(String str)
```

> 规范原文：Thrown to indicate that an attempt has been made to store the wrong type of object into an array of objects. For example, the following code generates an ArrayStoreException: &lt;blockquote&gt;&lt;pre&gt; Object x[] = new String[3]; x[0] = new Integer(0); &lt;/pre&gt;&lt;/blockquote&gt;

> 其余重载：Constructs an ArrayStoreException with the specified detail message

## 参数

*下面的释义是 javadoc 原文。*

<dl class="api-list">
<dt><code>str</code></dt>
<dd>the detail message</dd>
</dl>

## 返回值

返回 ``。javadoc 没单独写 `@return`，语义见上面的规范原文。

## 示例

<!-- 示例待补 -->

这个成员还没有手写示例；签名、参数与规范原文已经能查清事实，示例等写它的时候补。

## 版本兼容性

{{Compat java.lang.ArrayStoreException#ArrayStoreException, java.lang.ArrayStoreException#ArrayStoreException-String}}

## 参见

- [`ArrayStoreException`](../index.md) —— 这个类型的全部成员