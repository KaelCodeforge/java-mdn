---
title: loadClass()
compat: java.lang.ClassLoader#loadClass
generated: true
---

# loadClass()

`ClassLoader` 的 `loadClass` 是实例方法，返回 `Class<?>`，共 2 个重载。

```java
public Class<?> loadClass(String name)
protected Class<?> loadClass(String name, boolean resolve)
```

> 规范原文：Loads the class with the specified &lt;a href="#name"&gt;binary name&lt;/a&gt;. This method searches for classes in the same manner as the boolean) method. It is invoked by the Java virtual machine to resolve class references. Invoking this method is equivalent to invoking false)

> 其余重载：Loads the class with the specified &lt;a href="#name"&gt;binary name&lt;/a&gt;. The default implementation of this method searches for classes in the following order: &lt;ol&gt; &lt;li&gt; Invoke #findLoadedClass(String) to check if the class has already been loaded. &lt;/li&gt; &lt;li&gt; Invoke th…

## 参数

*下面的释义是 javadoc 原文。*

<dl class="api-list">
<dt><code>name</code></dt>
<dd>The &lt;a href="#name"&gt;binary name&lt;/a&gt; of the class</dd>
<dt><code>resolve</code></dt>
<dd>If true then resolve the class</dd>
</dl>

## 返回值

The resulting Class object

## 异常

| 情况 | 抛出的异常 |
|---|---|
| If the class was not found | `ClassNotFoundException` |

## 示例

<!-- 示例待补 -->

这个成员还没有手写示例；签名、参数与规范原文已经能查清事实，示例等写它的时候补。

## 版本兼容性

{{Compat java.lang.ClassLoader#loadClass-String, java.lang.ClassLoader#loadClass-String-boolean}}

## 参见

- {{Jref java.lang.ClassLoader#clearAssertionStatus}} —— 同类的方法，放在一起看更清楚
- {{Jref java.lang.ClassLoader#defineClass-String-ByteBuffer-ProtectionDomain}} —— 同类的方法，放在一起看更清楚
- [`ClassLoader`](../index.md) —— 这个类型的全部成员