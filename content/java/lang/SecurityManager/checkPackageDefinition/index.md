---
title: checkPackageDefinition()
compat: java.lang.SecurityManager#checkPackageDefinition
generated: true
---

# checkPackageDefinition()

`SecurityManager` 的 `checkPackageDefinition` 是实例方法，接收 1 个参数。

```java
public void checkPackageDefinition(String pkg)
```

> 规范原文：Throws a SecurityException if the calling thread is not allowed to define classes in the package specified by the argument. This method is used by the loadClass method of some class loaders. This method first gets a list of restricted packages by obtaining a comma-separated list from a call to java.security.Security.getProperty("package.definition"), and checks to see if pkg starts with or equals…

## 参数

*下面的释义是 javadoc 原文。*

<dl class="api-list">
<dt><code>pkg</code></dt>
<dd>the package name</dd>
</dl>

## 返回值

没有返回值（`void`），调用它只为产生副作用。

## 示例

<!-- 示例待补 -->

这个成员还没有手写示例；签名、参数与规范原文已经能查清事实，示例等写它的时候补。

## 版本兼容性

{{Compat java.lang.SecurityManager#checkPackageDefinition}}

## 参见

- {{Jref java.lang.SecurityManager#checkAccept}} —— 同类的方法，放在一起看更清楚
- {{Jref java.lang.SecurityManager#checkAccess-Thread}} —— 同类的方法，放在一起看更清楚
- [`SecurityManager`](../index.md) —— 这个类型的全部成员