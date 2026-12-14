---
title: getSecurityContext()
compat: java.lang.SecurityManager#getSecurityContext
generated: true
---

# getSecurityContext()

`SecurityManager` 的 `getSecurityContext` 是实例方法，不接收参数，返回 `Object`。

```java
public Object getSecurityContext()
```

> 规范原文：Creates an object that encapsulates the current execution environment. The result of this method is used, for example, by the three-argument checkConnect method and by the two-argument checkRead method. These methods are needed because a trusted method may be called on to read a file or open a socket on behalf of another method. The trusted method needs to determine if the other (possibly untruste…

## 返回值

an implementation-dependent object that encapsulates sufficient information about the current execution environment to perform some security checks later

## 示例

<!-- 示例待补 -->

这个成员还没有手写示例；签名、参数与规范原文已经能查清事实，示例等写它的时候补。

## 版本兼容性

{{Compat java.lang.SecurityManager#getSecurityContext}}

## 参见

- {{Jref java.lang.SecurityManager#checkAccept}} —— 同类的方法，放在一起看更清楚
- {{Jref java.lang.SecurityManager#checkAccess-Thread}} —— 同类的方法，放在一起看更清楚
- [`SecurityManager`](../index.md) —— 这个类型的全部成员