---
title: loadClass()
compat: java.lang.ClassLoader#loadClass
generated: true
---

# loadClass()

`ClassLoader` 的 `loadClass` 是实例方法，接收 1 个参数，返回 `Class<?>`。

```java
public Class<?> loadClass(String name)
```

> 规范原文：Loads the class with the specified &lt;a href="#name"&gt;binary name&lt;/a&gt;. This method searches for classes in the same manner as the boolean) method. It is invoked by the Java virtual machine to resolve class references. Invoking this method is equivalent to invoking false)

## 参数

*下面的释义是 javadoc 原文。*

<dl class="api-list">
<dt><code>name</code></dt>
<dd>The &lt;a href="#name"&gt;binary name&lt;/a&gt; of the class</dd>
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

{{Compat java.lang.ClassLoader#loadClass}}

## 参见

- {{Jref java.lang.ClassLoader#clearAssertionStatus}} —— 同类的方法，放在一起看更清楚
- {{Jref java.lang.ClassLoader#getParent}} —— 同类的方法，放在一起看更清楚
- [`ClassLoader`](../index.md) —— 这个类型的全部成员