---
title: definePackage()
compat: java.lang.ClassLoader#definePackage
generated: true
---

# definePackage()

`ClassLoader` 的 `definePackage` 是实例方法，接收 8 个参数，返回 `Package`。

```java
protected Package definePackage(String name, String specTitle, String specVersion, String specVendor, String implTitle, String implVersion, String implVendor, java.net.URL sealBase)
```

> 规范原文：Defines a package by name in this ClassLoader. This allows class loaders to define the packages for their classes. Packages must be created before the class is defined, and package names must be unique within a class loader and cannot be redefined or changed once created

## 参数

*下面的释义是 javadoc 原文。*

<dl class="api-list">
<dt><code>name</code></dt>
<dd>The package name</dd>
<dt><code>specTitle</code></dt>
<dd>The specification title</dd>
<dt><code>specVersion</code></dt>
<dd>The specification version</dd>
<dt><code>specVendor</code></dt>
<dd>The specification vendor</dd>
<dt><code>implTitle</code></dt>
<dd>The implementation title</dd>
<dt><code>implVersion</code></dt>
<dd>The implementation version</dd>
<dt><code>implVendor</code></dt>
<dd>The implementation vendor</dd>
<dt><code>sealBase</code></dt>
<dd>If not null, then this package is sealed with respect to the given code source URL object.…</dd>
</dl>

## 返回值

The newly defined Package object

## 异常

| 情况 | 抛出的异常 |
|---|---|
| If package name duplicates an existing package either in this class lo… | `IllegalArgumentException` |

## 示例

<!-- 示例待补 -->

这个成员还没有手写示例；签名、参数与规范原文已经能查清事实，示例等写它的时候补。

## 版本兼容性

{{Compat java.lang.ClassLoader#definePackage}}

## 参见

- {{Jref java.lang.ClassLoader#clearAssertionStatus}} —— 同类的方法，放在一起看更清楚
- {{Jref java.lang.ClassLoader#defineClass-String-ByteBuffer-ProtectionDomain}} —— 同类的方法，放在一起看更清楚
- [`ClassLoader`](../index.md) —— 这个类型的全部成员