---
title: checkSetFactory()
compat: java.lang.SecurityManager#checkSetFactory
generated: true
---

# checkSetFactory()

`SecurityManager` 的 `checkSetFactory` 是实例方法，不接收参数。

```java
public void checkSetFactory()
```

> 规范原文：Throws a SecurityException if the calling thread is not allowed to set the socket factory used by ServerSocket or Socket, or the stream handler factory used by URL. This method calls checkPermission with the RuntimePermission("setFactory") permission. If you override this method, then you should make a call to super.checkSetFactory at the point the overridden method would normally throw an excepti…

## 返回值

没有返回值（`void`），调用它只为产生副作用。

## 示例

<!-- 示例待补 -->

这个成员还没有手写示例；签名、参数与规范原文已经能查清事实，示例等写它的时候补。

## 版本兼容性

{{Compat java.lang.SecurityManager#checkSetFactory}}

## 参见

- {{Jref java.lang.SecurityManager#checkAccept}} —— 同类的方法，放在一起看更清楚
- {{Jref java.lang.SecurityManager#checkAccess-Thread}} —— 同类的方法，放在一起看更清楚
- [`SecurityManager`](../index.md) —— 这个类型的全部成员