---
title: ClassCastException(...)
compat: java.lang.ClassCastException#constructors
generated: true
---

# ClassCastException(...)

`ClassCastException` 的构造器重载组，共 2 个重载，参数形状见下面的签名块。

```java
public ClassCastException()
public ClassCastException(String str)
```

> 规范原文：Thrown to indicate that the code has attempted to cast an object to a subclass of which it is not an instance. For example, the following code generates a ClassCastException: &lt;blockquote&gt;&lt;pre&gt; Object x = new Integer(0); System.out.println((String)x); &lt;/pre&gt;&lt;/blockquote&gt;

> 其余重载：Constructs a ClassCastException with the specified detail message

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

{{Compat java.lang.ClassCastException#ClassCastException, java.lang.ClassCastException#ClassCastException-String}}

## 参见

- [`ClassCastException`](../index.md) —— 这个类型的全部成员