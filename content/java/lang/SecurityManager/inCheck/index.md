---
title: inCheck
compat: java.lang.SecurityManager#inCheck
generated: true
---

# inCheck

`SecurityManager` 的 `inCheck` 字段，类型 `boolean`。

```java
protected boolean inCheck
```

> 规范原文：The security manager is a class that allows applications to implement a security policy. It allows an application to determine, before performing a possibly unsafe or sensitive operation, what the operation is and whether it is being attempted in a security context that allows the operation to be performed. The application can allow or disallow the operation. The SecurityManager class contains man…

## 字段值

类型 `boolean`。

## 示例

<!-- 示例待补 -->

这个成员还没有手写示例；签名、参数与规范原文已经能查清事实，示例等写它的时候补。

## 版本兼容性

{{Compat java.lang.SecurityManager#inCheck}}

## 参见

- {{Jref java.lang.SecurityManager#SecurityManager}} —— 同类的构造器，放在一起看更清楚
- {{Jref java.lang.SecurityManager#checkAccept}} —— 同类的方法，放在一起看更清楚
- [`SecurityManager`](../index.md) —— 这个类型的全部成员