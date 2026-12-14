---
title: getInCheck()
compat: java.lang.SecurityManager#getInCheck
generated: true
---

# getInCheck()

`SecurityManager` 的 `getInCheck` 是实例方法，不接收参数，返回 `boolean`。

```java
public boolean getInCheck()
```

> 规范原文：Tests if there is a security check in progress

## 返回值

the value of the inCheck field. This field should contain true if a security check is in progress, false otherwise

## 示例

<!-- 示例待补 -->

这个成员还没有手写示例；签名、参数与规范原文已经能查清事实，示例等写它的时候补。

## 版本兼容性

{{Compat java.lang.SecurityManager#getInCheck}}

## 参见

- {{Jref java.lang.SecurityManager#checkAccept}} —— 同类的方法，放在一起看更清楚
- {{Jref java.lang.SecurityManager#checkAccess-Thread}} —— 同类的方法，放在一起看更清楚
- [`SecurityManager`](../index.md) —— 这个类型的全部成员