---
title: findSystemClass()
compat: java.lang.ClassLoader#findSystemClass
generated: true
---

# findSystemClass()

`ClassLoader` 的 `findSystemClass` 是实例方法，接收 1 个参数，返回 `Class<?>`。

```java
protected final Class<?> findSystemClass(String name)
```

> 规范原文：Finds a class with the specified &lt;a href="#name"&gt;binary name&lt;/a&gt;, loading it if necessary. This method loads the class through the system class loader (see #getSystemClassLoader()). The Class object returned might have more than one ClassLoader associated with it. Subclasses of ClassLoader need not usually invoke this method, because most class loaders need to override just #findClass(…

## 参数

*下面的释义是 javadoc 原文。*

<dl class="api-list">
<dt><code>name</code></dt>
<dd>The &lt;a href="#name"&gt;binary name&lt;/a&gt; of the class</dd>
</dl>

## 返回值

The Class object for the specified name

## 异常

| 情况 | 抛出的异常 |
|---|---|
| If the class could not be found | `ClassNotFoundException` |

## 示例

<!-- 示例待补 -->

这个成员还没有手写示例；签名、参数与规范原文已经能查清事实，示例等写它的时候补。

## 版本兼容性

{{Compat java.lang.ClassLoader#findSystemClass}}

## 参见

- {{Jref java.lang.ClassLoader#clearAssertionStatus}} —— 同类的方法，放在一起看更清楚
- {{Jref java.lang.ClassLoader#defineClass-String-ByteBuffer-ProtectionDomain}} —— 同类的方法，放在一起看更清楚
- [`ClassLoader`](../index.md) —— 这个类型的全部成员