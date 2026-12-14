---
title: getSecurityManager()
compat: java.lang.System#getSecurityManager
generated: true
---

# getSecurityManager()

`System` 的 `getSecurityManager` 是静态方法，不接收参数，返回 `SecurityManager`。

```java
public static SecurityManager getSecurityManager()
```

> 规范原文：Gets the system security interface

## 返回值

if a security manager has already been established for the current application, then that security manager is returned; otherwise, null is returned

## 示例

<!-- 示例待补 -->

这个成员还没有手写示例；签名、参数与规范原文已经能查清事实，示例等写它的时候补。

## 版本兼容性

{{Compat java.lang.System#getSecurityManager}}

## 参见

- {{Jref java.lang.System#arraycopy}} —— 同类的方法，放在一起看更清楚
- {{Jref java.lang.System#clearProperty}} —— 同类的方法，放在一起看更清楚
- [`System`](../index.md) —— 这个类型的全部成员