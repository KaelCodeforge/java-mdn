---
title: getResources()
compat: java.lang.ClassLoader#getResources
generated: true
---

# getResources()

`ClassLoader` 的 `getResources` 是实例方法，接收 1 个参数，返回 `Enumeration<URL>`。

```java
public Enumeration<URL> getResources(String name)
```

> 规范原文：Finds all the resources with the given name. A resource is some data (images, audio, text, etc) that can be accessed by class code in a way that is independent of the location of the code. The name of a resource is a /-separated path name that identifies the resource. The search order is described in the documentation for #getResource(String)

## 参数

*下面的释义是 javadoc 原文。*

<dl class="api-list">
<dt><code>name</code></dt>
<dd>The resource name</dd>
</dl>

## 返回值

An enumeration of URL objects for the resource. If no resources could be found, the enumeration will be empty. Resources that the class loader doesn't have access to will not be in the enumeration

## 异常

| 情况 | 抛出的异常 |
|---|---|
| If I/O errors occur | `IOException` |

## 示例

<!-- 示例待补 -->

这个成员还没有手写示例；签名、参数与规范原文已经能查清事实，示例等写它的时候补。

## 版本兼容性

{{Compat java.lang.ClassLoader#getResources}}

## 参见

- {{Jref java.lang.ClassLoader#clearAssertionStatus}} —— 同类的方法，放在一起看更清楚
- {{Jref java.lang.ClassLoader#defineClass-String-ByteBuffer-ProtectionDomain}} —— 同类的方法，放在一起看更清楚
- [`ClassLoader`](../index.md) —— 这个类型的全部成员