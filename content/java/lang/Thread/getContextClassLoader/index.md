---
title: getContextClassLoader()
compat: java.lang.Thread#getContextClassLoader
generated: true
---

# getContextClassLoader()

`Thread` 的 `getContextClassLoader` 是实例方法，不接收参数，返回 `ClassLoader`。

```java
public ClassLoader getContextClassLoader()
```

> 规范原文：Returns the context ClassLoader for this Thread. The context ClassLoader is provided by the creator of the thread for use by code running in this thread when loading classes and resources. If not set, the default is the ClassLoader context of the parent Thread. The context ClassLoader of the primordial thread is typically set to the class loader used to load the application. If a security manager…

## 返回值

the context ClassLoader for this Thread, or null indicating the system class loader (or, failing that, the bootstrap class loader)

## 异常

| 情况 | 抛出的异常 |
|---|---|
| if the current thread cannot get the context ClassLoader | `SecurityException` |

## 示例

<!-- 示例待补 -->

这个成员还没有手写示例；签名、参数与规范原文已经能查清事实，示例等写它的时候补。

## 版本兼容性

{{Compat java.lang.Thread#getContextClassLoader}}

## 参见

- {{Jref java.lang.Thread#activeCount}} —— 同类的方法，放在一起看更清楚
- {{Jref java.lang.Thread#checkAccess}} —— 同类的方法，放在一起看更清楚
- [`Thread`](../index.md) —— 这个类型的全部成员