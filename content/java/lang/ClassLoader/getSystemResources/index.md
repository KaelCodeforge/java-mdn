---
title: getSystemResources()
compat: java.lang.ClassLoader#getSystemResources
generated: true
---

# getSystemResources()

`ClassLoader` 的 `getSystemResources` 是静态方法，接收 1 个参数，返回 `Enumeration<URL>`。

```java
public static Enumeration<URL> getSystemResources(String name)
```

> 规范原文：Finds all resources of the specified name from the search path used to load classes. The resources thus found are returned as an Enumeration of URL objects. The search order is described in the documentation for #getSystemResource(String)

## 参数

*下面的释义是 javadoc 原文。*

<dl class="api-list">
<dt><code>name</code></dt>
<dd>The resource name</dd>
</dl>

## 返回值

An enumeration of resource URL objects

## 异常

| 情况 | 抛出的异常 |
|---|---|
| If I/O errors occur | `IOException` |

## 示例

<!-- 示例待补 -->

这个成员还没有手写示例；签名、参数与规范原文已经能查清事实，示例等写它的时候补。

## 版本兼容性

{{Compat java.lang.ClassLoader#getSystemResources}}

## 参见

- {{Jref java.lang.ClassLoader#clearAssertionStatus}} —— 同类的方法，放在一起看更清楚
- {{Jref java.lang.ClassLoader#defineClass-String-ByteBuffer-ProtectionDomain}} —— 同类的方法，放在一起看更清楚
- [`ClassLoader`](../index.md) —— 这个类型的全部成员