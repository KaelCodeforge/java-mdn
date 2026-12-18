---
title: findLibrary()
compat: java.lang.ClassLoader#findLibrary
generated: true
---

# findLibrary()

`ClassLoader` 的 `findLibrary` 是实例方法，接收 1 个参数，返回 `String`。

```java
protected String findLibrary(String libraryName)
```

> 规范原文：Returns the absolute path name of a native library. The VM invokes this method to locate the native libraries that belong to classes loaded with this class loader. If this method returns null, the VM searches the library along the path specified as the "java.library.path" property

## 参数

*下面的释义是 javadoc 原文。*

<dl class="api-list">
<dt><code>libraryName</code></dt>
<dd>The library name</dd>
</dl>

## 返回值

The absolute path of the native library

## 示例

<!-- 示例待补 -->

这个成员还没有手写示例；签名、参数与规范原文已经能查清事实，示例等写它的时候补。

## 版本兼容性

{{Compat java.lang.ClassLoader#findLibrary}}

## 参见

- {{Jref java.lang.ClassLoader#clearAssertionStatus}} —— 同类的方法，放在一起看更清楚
- {{Jref java.lang.ClassLoader#defineClass-String-ByteBuffer-ProtectionDomain}} —— 同类的方法，放在一起看更清楚
- [`ClassLoader`](../index.md) —— 这个类型的全部成员