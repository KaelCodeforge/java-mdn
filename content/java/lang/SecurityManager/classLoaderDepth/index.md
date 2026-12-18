---
title: classLoaderDepth()
compat: java.lang.SecurityManager#classLoaderDepth
generated: true
---

# classLoaderDepth()

`SecurityManager` 的 `classLoaderDepth` 是实例方法，不接收参数，返回 `int`。

```java
protected int classLoaderDepth()
```

> 规范原文：Returns the stack depth of the most recently executing method from a class defined using a non-system class loader. A non-system class loader is defined as being a class loader that is not equal to the system class loader (as returned by ClassLoader#getSystemClassLoader) or one of its ancestors. This method will return -1 in the following three cases: &lt;ol&gt; &lt;li&gt;All methods on the execut…

## 返回值

the depth on the stack frame of the most recent occurrence of a method from a class defined using a non-system class loader

## 示例

<!-- 示例待补 -->

这个成员还没有手写示例；签名、参数与规范原文已经能查清事实，示例等写它的时候补。

## 版本兼容性

{{Compat java.lang.SecurityManager#classLoaderDepth}}

## 参见

- {{Jref java.lang.SecurityManager#checkAccept}} —— 同类的方法，放在一起看更清楚
- {{Jref java.lang.SecurityManager#checkAccess-Thread}} —— 同类的方法，放在一起看更清楚
- [`SecurityManager`](../index.md) —— 这个类型的全部成员