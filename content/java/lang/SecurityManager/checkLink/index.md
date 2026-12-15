---
title: checkLink()
compat: java.lang.SecurityManager#checkLink
generated: true
---

# checkLink()

`SecurityManager` 的 `checkLink` 是实例方法，接收 1 个参数。

```java
public void checkLink(String lib)
```

> 规范原文：Throws a SecurityException if the calling thread is not allowed to dynamic link the library code specified by the string argument file. The argument is either a simple library name or a complete filename. This method is invoked for the current security manager by methods load and loadLibrary of class Runtime. This method calls checkPermission with the RuntimePermission("loadLibrary."+lib) permissi…

## 参数

*下面的释义是 javadoc 原文。*

<dl class="api-list">
<dt><code>lib</code></dt>
<dd>the name of the library</dd>
</dl>

## 返回值

没有返回值（`void`），调用它只为产生副作用。

## 示例

<!-- 示例待补 -->

这个成员还没有手写示例；签名、参数与规范原文已经能查清事实，示例等写它的时候补。

## 版本兼容性

{{Compat java.lang.SecurityManager#checkLink}}

## 参见

- {{Jref java.lang.SecurityManager#checkAccept}} —— 同类的方法，放在一起看更清楚
- {{Jref java.lang.SecurityManager#checkAccess-Thread}} —— 同类的方法，放在一起看更清楚
- [`SecurityManager`](../index.md) —— 这个类型的全部成员