---
title: setPackageAssertionStatus()
compat: java.lang.ClassLoader#setPackageAssertionStatus
generated: true
---

# setPackageAssertionStatus()

`ClassLoader` 的 `setPackageAssertionStatus` 是实例方法，接收 2 个参数。

```java
public void setPackageAssertionStatus(String packageName, boolean enabled)
```

> 规范原文：Sets the package default assertion status for the named package. The package default assertion status determines the assertion status for classes initialized in the future that belong to the named package or any of its "subpackages". A subpackage of a package named p is any package whose name begins with "p.". For example, javax.swing.text is a subpackage of javax.swing, and both java.util and jav…

## 参数

*下面的释义是 javadoc 原文。*

<dl class="api-list">
<dt><code>packageName</code></dt>
<dd>The name of the package whose package default assertion status is to be set. A null value…</dd>
<dt><code>enabled</code></dt>
<dd>true if classes loaded by this classloader and belonging to the named package or any of it…</dd>
</dl>

## 返回值

没有返回值。

## 示例

<!-- 示例待补 -->

这个成员还没有手写示例；签名、参数与规范原文已经能查清事实，示例等写它的时候补。

## 版本兼容性

{{Compat java.lang.ClassLoader#setPackageAssertionStatus}}

## 参见

- {{Jref java.lang.ClassLoader#clearAssertionStatus}} —— 同类的方法，放在一起看更清楚
- {{Jref java.lang.ClassLoader#defineClass-String-ByteBuffer-ProtectionDomain}} —— 同类的方法，放在一起看更清楚
- [`ClassLoader`](../index.md) —— 这个类型的全部成员