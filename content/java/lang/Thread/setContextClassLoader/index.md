---
title: setContextClassLoader()
compat: java.lang.Thread#setContextClassLoader
generated: true
---

# setContextClassLoader()

`Thread` 的 `setContextClassLoader` 是实例方法，接收 1 个参数。

```java
public void setContextClassLoader(ClassLoader cl)
```

> 规范原文：Sets the context ClassLoader for this Thread. The context ClassLoader can be set when a thread is created, and allows the creator of the thread to provide the appropriate class loader, through getContextClassLoader, to code running in the thread when loading classes and resources. If a security manager is present, its checkPermission method is invoked with a RuntimePermission("setContextClassLoade…

## 参数

*下面的释义是 javadoc 原文。*

<dl class="api-list">
<dt><code>cl</code></dt>
<dd>the context ClassLoader for this Thread, or null indicating the system class loader (or, f…</dd>
</dl>

## 返回值

没有返回值（`void`），调用它只为产生副作用。

## 异常

| 情况 | 抛出的异常 |
|---|---|
| if the current thread cannot set the context ClassLoader | `SecurityException` |

## 示例

<!-- 示例待补 -->

这个成员还没有手写示例；签名、参数与规范原文已经能查清事实，示例等写它的时候补。

## 版本兼容性

{{Compat java.lang.Thread#setContextClassLoader}}

## 参见

- {{Jref java.lang.Thread#activeCount}} —— 同类的方法，放在一起看更清楚
- {{Jref java.lang.Thread#checkAccess}} —— 同类的方法，放在一起看更清楚
- [`Thread`](../index.md) —— 这个类型的全部成员