---
title: currentClassLoader()
compat: java.lang.SecurityManager#currentClassLoader
generated: true
---

# currentClassLoader()

`SecurityManager` 的 `currentClassLoader` 是实例方法，不接收参数，返回 `ClassLoader`。

```java
protected ClassLoader currentClassLoader()
```

> 规范原文：Returns the class loader of the most recently executing method from a class defined using a non-system class loader. A non-system class loader is defined as being a class loader that is not equal to the system class loader (as returned by ClassLoader#getSystemClassLoader) or one of its ancestors. This method will return null in the following three cases: &lt;ol&gt; &lt;li&gt;All methods on the exe…

## 返回值

the class loader of the most recent occurrence on the stack of a method from a class defined using a non-system class loader

## 示例

<!-- 示例待补 -->

这个成员还没有手写示例；签名、参数与规范原文已经能查清事实，示例等写它的时候补。

## 版本兼容性

{{Compat java.lang.SecurityManager#currentClassLoader}}

## 参见

- {{Jref java.lang.SecurityManager#checkAccept}} —— 同类的方法，放在一起看更清楚
- {{Jref java.lang.SecurityManager#checkAccess-Thread}} —— 同类的方法，放在一起看更清楚
- [`SecurityManager`](../index.md) —— 这个类型的全部成员