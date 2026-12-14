---
title: getProtectionDomain()
compat: java.lang.Class#getProtectionDomain
generated: true
---

# getProtectionDomain()

`Class` 的 `getProtectionDomain` 是实例方法，不接收参数，返回 `ProtectionDomain`。

```java
public ProtectionDomain getProtectionDomain()
```

> 规范原文：Returns the ProtectionDomain of this class. If there is a security manager installed, this method first calls the security manager's checkPermission method with a RuntimePermission("getProtectionDomain") permission to ensure it's ok to get the ProtectionDomain

## 返回值

the ProtectionDomain of this class

## 异常

| 情况 | 抛出的异常 |
|---|---|
| if a security manager exists and its checkPermission method doesn't al… | `SecurityException` |

## 示例

<!-- 示例待补 -->

这个成员还没有手写示例；签名、参数与规范原文已经能查清事实，示例等写它的时候补。

## 版本兼容性

{{Compat java.lang.Class#getProtectionDomain}}

## 参见

- {{Jref java.lang.Class#asSubclass}} —— 同类的方法，放在一起看更清楚
- {{Jref java.lang.Class#cast}} —— 同类的方法，放在一起看更清楚
- [`Class`](../index.md) —— 这个类型的全部成员