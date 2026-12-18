---
title: defineClass()
compat: java.lang.ClassLoader#defineClass
generated: true
---

# defineClass()

`ClassLoader` 的 `defineClass` 是实例方法，返回 `Class<?>`，共 4 个重载。

```java
protected final Class<?> defineClass(String name, java.nio.ByteBuffer buffer, java.security.ProtectionDomain protectionDomain)
protected final Class<?> defineClass(String name, byte[] array, int off, int length)
protected final Class<?> defineClass(String name, byte[] array, int off, int length, java.security.ProtectionDomain protectionDomain)
protected final Class<?> defineClass(byte[] array, int off, int length)
```

> 规范原文：Converts a ByteBuffer into an instance of class Class, with an optional ProtectionDomain. If the domain is null, then a default domain will be assigned to the class as specified in the documentation for int). Before the class can be used it must be resolved. The rules about the first class defined in a package determining the set of certificates for the package, and the restrictions on class names…

> 其余重载：Converts an array of bytes into an instance of class Class. Before the Class can be used it must be resolved. This method assigns a default java.security.ProtectionDomain ProtectionDomain to the newly defined class. The ProtectionDomain is effectively granted the same set of permissions returned whe…

> 其余重载：Converts an array of bytes into an instance of class Class, with an optional ProtectionDomain. If the domain is null, then a default domain will be assigned to the class as specified in the documentation for int). Before the class can be used it must be resolved. The first class defined in a package…

## 参数

*下面的释义是 javadoc 原文。*

<dl class="api-list">
<dt><code>name</code></dt>
<dd>The expected &lt;a href="#name"&gt;binary name&lt;/a&gt;. of the class, or null if not kno…</dd>
<dt><code>buffer</code></dt>
<dd>The bytes that make up the class data. The bytes from positions b.position() through b.pos…</dd>
<dt><code>protectionDomain</code></dt>
<dd>The ProtectionDomain of the class, or null</dd>
<dt><code>array</code></dt>
<dd>The bytes that make up the class data. The bytes in positions off through off+len-1 should…</dd>
<dt><code>off</code></dt>
<dd>The start offset in b of the class data</dd>
<dt><code>length</code></dt>
<dd>The length of the class data</dd>
</dl>

## 返回值

- The Class object created from the data, and optional ProtectionDomain
- The Class object that was created from the specified class data

## 异常

| 情况 | 抛出的异常 |
|---|---|
| If the data did not contain a valid class | `ClassFormatError` |
| If name is not equal to the &lt;a href="#name"&gt;binary name&lt;/a&gt… | `NoClassDefFoundError` |
| If an attempt is made to add this class to a package that contains cla… | `SecurityException` |
| If either off or len is negative, or if off+len is greater than b.leng… | `IndexOutOfBoundsException` |

## 示例

<!-- 示例待补 -->

这个成员还没有手写示例；签名、参数与规范原文已经能查清事实，示例等写它的时候补。

## 版本兼容性

{{Compat java.lang.ClassLoader#defineClass-String-ByteBuffer-ProtectionDomain, java.lang.ClassLoader#defineClass-String-byte-int-int, java.lang.ClassLoader#defineClass-String-byte-int-int-ProtectionDomain, java.lang.ClassLoader#defineClass-byte-int-int}}

## 参见

- {{Jref java.lang.ClassLoader#clearAssertionStatus}} —— 同类的方法，放在一起看更清楚
- {{Jref java.lang.ClassLoader#definePackage}} —— 同类的方法，放在一起看更清楚
- [`ClassLoader`](../index.md) —— 这个类型的全部成员