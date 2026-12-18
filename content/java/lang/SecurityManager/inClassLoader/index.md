---
title: inClassLoader()
compat: java.lang.SecurityManager#inClassLoader
generated: true
---

# inClassLoader()

`SecurityManager` 的 `inClassLoader` 是实例方法，不接收参数，返回 `boolean`。

```java
protected boolean inClassLoader()
```

> 规范原文：Basically, tests if a method from a class defined using a class loader is on the execution stack

## 返回值

true if a call to currentClassLoader has a non-null return value

## 示例

<!-- 示例待补 -->

这个成员还没有手写示例；签名、参数与规范原文已经能查清事实，示例等写它的时候补。

## 版本兼容性

{{Compat java.lang.SecurityManager#inClassLoader}}

## 参见

- {{Jref java.lang.SecurityManager#checkAccept}} —— 同类的方法，放在一起看更清楚
- {{Jref java.lang.SecurityManager#checkAccess-Thread}} —— 同类的方法，放在一起看更清楚
- [`SecurityManager`](../index.md) —— 这个类型的全部成员