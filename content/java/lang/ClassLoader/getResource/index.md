---
title: getResource()
compat: java.lang.ClassLoader#getResource
generated: true
---

# getResource()

`ClassLoader` 的 `getResource` 是实例方法，接收 1 个参数，返回 `URL`。

```java
public URL getResource(String name)
```

> 规范原文：Finds the resource with the given name. A resource is some data (images, audio, text, etc) that can be accessed by class code in a way that is independent of the location of the code. The name of a resource is a '/'-separated path name that identifies the resource. This method will first search the parent class loader for the resource; if the parent is null the path of the class loader built-in to…

## 参数

*下面的释义是 javadoc 原文。*

<dl class="api-list">
<dt><code>name</code></dt>
<dd>The resource name</dd>
</dl>

## 返回值

A URL object for reading the resource, or null if the resource could not be found or the invoker doesn't have adequate privileges to get the resource

## 示例

<!-- 示例待补 -->

这个成员还没有手写示例；签名、参数与规范原文已经能查清事实，示例等写它的时候补。

## 版本兼容性

{{Compat java.lang.ClassLoader#getResource}}

## 参见

- {{Jref java.lang.ClassLoader#clearAssertionStatus}} —— 同类的方法，放在一起看更清楚
- {{Jref java.lang.ClassLoader#defineClass-String-ByteBuffer-ProtectionDomain}} —— 同类的方法，放在一起看更清楚
- [`ClassLoader`](../index.md) —— 这个类型的全部成员