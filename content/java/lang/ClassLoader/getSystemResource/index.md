---
title: getSystemResource()
compat: java.lang.ClassLoader#getSystemResource
generated: true
---

# getSystemResource()

`ClassLoader` 的 `getSystemResource` 是静态方法，接收 1 个参数，返回 `URL`。

```java
public static URL getSystemResource(String name)
```

> 规范原文：Find a resource of the specified name from the search path used to load classes. This method locates the resource through the system class loader (see #getSystemClassLoader())

## 参数

*下面的释义是 javadoc 原文。*

<dl class="api-list">
<dt><code>name</code></dt>
<dd>The resource name</dd>
</dl>

## 返回值

A URL object for reading the resource, or null if the resource could not be found

## 示例

<!-- 示例待补 -->

这个成员还没有手写示例；签名、参数与规范原文已经能查清事实，示例等写它的时候补。

## 版本兼容性

{{Compat java.lang.ClassLoader#getSystemResource}}

## 参见

- {{Jref java.lang.ClassLoader#clearAssertionStatus}} —— 同类的方法，放在一起看更清楚
- {{Jref java.lang.ClassLoader#defineClass-String-ByteBuffer-ProtectionDomain}} —— 同类的方法，放在一起看更清楚
- [`ClassLoader`](../index.md) —— 这个类型的全部成员