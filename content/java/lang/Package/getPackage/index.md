---
title: getPackage()
compat: java.lang.Package#getPackage
generated: true
---

# getPackage()

`Package` 的 `getPackage` 是静态方法，接收 1 个参数，返回 `Package`。

```java
public static Package getPackage(String name)
```

> 规范原文：Find a package by name in the callers ClassLoader instance. The callers ClassLoader instance is used to find the package instance corresponding to the named class. If the callers ClassLoader instance is null then the set of packages loaded by the system ClassLoader instance is searched to find the named package. Packages have attributes for versions and specifications only if the class loader crea…

## 参数

*下面的释义是 javadoc 原文。*

<dl class="api-list">
<dt><code>name</code></dt>
<dd>a package name, for example, java.lang</dd>
</dl>

## 返回值

the package of the requested name. It may be null if no package information is available from the archive or codebase

## 示例

<!-- 示例待补 -->

这个成员还没有手写示例；签名、参数与规范原文已经能查清事实，示例等写它的时候补。

## 版本兼容性

{{Compat java.lang.Package#getPackage}}

## 参见

- {{Jref java.lang.Package#getAnnotation}} —— 同类的方法，放在一起看更清楚
- {{Jref java.lang.Package#getAnnotations}} —— 同类的方法，放在一起看更清楚
- [`Package`](../index.md) —— 这个类型的全部成员