---
title: ClassLoader(...)
compat: java.lang.ClassLoader#constructors
generated: true
---

# ClassLoader(...)

`ClassLoader` 的构造器重载组，共 2 个重载，参数形状见下面的签名块。

```java
protected ClassLoader()
protected ClassLoader(ClassLoader parent)
```

> 规范原文：Creates a new class loader using the ClassLoader returned by the method #getSystemClassLoader() getSystemClassLoader() as the parent class loader. If there is a security manager, its SecurityManager#checkCreateClassLoader() checkCreateClassLoader method is invoked. This may result in a security exception

> 其余重载：Creates a new class loader using the specified parent class loader for delegation. If there is a security manager, its SecurityManager#checkCreateClassLoader() checkCreateClassLoader method is invoked. This may result in a security exception

## 参数

*下面的释义是 javadoc 原文。*

<dl class="api-list">
<dt><code>parent</code></dt>
<dd>The parent class loader</dd>
</dl>

## 返回值

没有返回值。

## 异常

| 情况 | 抛出的异常 |
|---|---|
| If a security manager exists and its checkCreateClassLoader method doe… | `SecurityException` |

## 示例

<!-- 示例待补 -->

这个成员还没有手写示例；签名、参数与规范原文已经能查清事实，示例等写它的时候补。

## 版本兼容性

{{Compat java.lang.ClassLoader#ClassLoader, java.lang.ClassLoader#ClassLoader-ClassLoader}}

## 参见

- {{Jref java.lang.ClassLoader#clearAssertionStatus}} —— 同类的方法，放在一起看更清楚
- {{Jref java.lang.ClassLoader#defineClass-String-ByteBuffer-ProtectionDomain}} —— 同类的方法，放在一起看更清楚
- [`ClassLoader`](../index.md) —— 这个类型的全部成员