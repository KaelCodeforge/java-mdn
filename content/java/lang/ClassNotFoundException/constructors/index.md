---
title: ClassNotFoundException(...)
compat: java.lang.ClassNotFoundException#constructors
generated: true
---

# ClassNotFoundException(...)

`ClassNotFoundException` 的构造器重载组，共 3 个重载，参数形状见下面的签名块。

```java
public ClassNotFoundException()
public ClassNotFoundException(String string)
public ClassNotFoundException(String string, Throwable exception)
```

> 规范原文：Thrown when an application tries to load in a class through its string name using: &lt;ul&gt; &lt;li&gt;The forName method in class Class. &lt;li&gt;The findSystemClass method in class ClassLoader . &lt;li&gt;The loadClass method in class ClassLoader. &lt;/ul&gt; but no definition for the class with the specified name could be found. As of release 1.4, this exception has been retrofitted to confor…

> 其余重载：Constructs a ClassNotFoundException with the specified detail message

> 其余重载：Constructs a ClassNotFoundException with the specified detail message and optional exception that was raised while loading the class

## 参数

*下面的释义是 javadoc 原文。*

<dl class="api-list">
<dt><code>string</code></dt>
<dd>the detail message</dd>
<dt><code>exception</code></dt>
<dd>the exception that was raised while loading the class</dd>
</dl>

## 返回值

没有返回值。

## 示例

<!-- 示例待补 -->

这个成员还没有手写示例；签名、参数与规范原文已经能查清事实，示例等写它的时候补。

## 版本兼容性

{{Compat java.lang.ClassNotFoundException#ClassNotFoundException, java.lang.ClassNotFoundException#ClassNotFoundException-String, java.lang.ClassNotFoundException#ClassNotFoundException-String-Throwable}}

## 参见

- {{Jref java.lang.ClassNotFoundException#getCause}} —— 同类的方法，放在一起看更清楚
- {{Jref java.lang.ClassNotFoundException#getException}} —— 同类的方法，放在一起看更清楚
- [`ClassNotFoundException`](../index.md) —— 这个类型的全部成员