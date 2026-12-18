---
title: findLoadedClass()
compat: java.lang.ClassLoader#findLoadedClass
generated: true
---

# findLoadedClass()

`ClassLoader` 的 `findLoadedClass` 是实例方法，接收 1 个参数，返回 `Class<?>`。

```java
protected final Class<?> findLoadedClass(String name)
```

> 规范原文：Returns the class with the given &lt;a href="#name"&gt;binary name&lt;/a&gt; if this loader has been recorded by the Java virtual machine as an initiating loader of a class with that &lt;a href="#name"&gt;binary name&lt;/a&gt;. Otherwise null is returned

## 参数

*下面的释义是 javadoc 原文。*

<dl class="api-list">
<dt><code>name</code></dt>
<dd>The &lt;a href="#name"&gt;binary name&lt;/a&gt; of the class</dd>
</dl>

## 返回值

The Class object, or null if the class has not been loaded

## 示例

<!-- 示例待补 -->

这个成员还没有手写示例；签名、参数与规范原文已经能查清事实，示例等写它的时候补。

## 版本兼容性

{{Compat java.lang.ClassLoader#findLoadedClass}}

## 参见

- {{Jref java.lang.ClassLoader#clearAssertionStatus}} —— 同类的方法，放在一起看更清楚
- {{Jref java.lang.ClassLoader#defineClass-String-ByteBuffer-ProtectionDomain}} —— 同类的方法，放在一起看更清楚
- [`ClassLoader`](../index.md) —— 这个类型的全部成员