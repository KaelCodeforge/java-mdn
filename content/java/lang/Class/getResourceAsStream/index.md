---
title: getResourceAsStream()
compat: java.lang.Class#getResourceAsStream
generated: true
---

# getResourceAsStream()

`Class` 的 `getResourceAsStream` 是实例方法，接收 1 个参数，返回 `InputStream`。

```java
public InputStream getResourceAsStream(String name)
```

> 规范原文：Finds a resource with a given name. The rules for searching resources associated with a given class are implemented by the defining loader of the class. This method delegates to this object's class loader. If this object was loaded by the bootstrap class loader, the method delegates to ClassLoader#getSystemResourceAsStream. Before delegation, an absolute resource name is constructed from the given…

## 参数

*下面的释义是 javadoc 原文。*

<dl class="api-list">
<dt><code>name</code></dt>
<dd>name of the desired resource</dd>
</dl>

## 返回值

A java.io.InputStream object or null if no resource with this name is found

## 异常

| 情况 | 抛出的异常 |
|---|---|
| If name is null | `NullPointerException` |

## 示例

<!-- 示例待补 -->

这个成员还没有手写示例；签名、参数与规范原文已经能查清事实，示例等写它的时候补。

## 版本兼容性

{{Compat java.lang.Class#getResourceAsStream}}

## 参见

- {{Jref java.lang.Class#asSubclass}} —— 同类的方法，放在一起看更清楚
- {{Jref java.lang.Class#cast}} —— 同类的方法，放在一起看更清楚
- [`Class`](../index.md) —— 这个类型的全部成员