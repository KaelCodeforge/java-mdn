---
title: getPackage()
compat: java.lang.ClassLoader#getPackage
generated: true
---

# getPackage()

`ClassLoader` 的 `getPackage` 是实例方法，接收 1 个参数，返回 `Package`。

```java
protected Package getPackage(String name)
```

> 规范原文：Returns a Package that has been defined by this class loader or any of its ancestors

## 参数

*下面的释义是 javadoc 原文。*

<dl class="api-list">
<dt><code>name</code></dt>
<dd>The package name</dd>
</dl>

## 返回值

The Package corresponding to the given name, or null if not found

## 示例

<!-- 示例待补 -->

这个成员还没有手写示例；签名、参数与规范原文已经能查清事实，示例等写它的时候补。

## 版本兼容性

{{Compat java.lang.ClassLoader#getPackage}}

## 参见

- {{Jref java.lang.ClassLoader#clearAssertionStatus}} —— 同类的方法，放在一起看更清楚
- {{Jref java.lang.ClassLoader#defineClass-String-ByteBuffer-ProtectionDomain}} —— 同类的方法，放在一起看更清楚
- [`ClassLoader`](../index.md) —— 这个类型的全部成员