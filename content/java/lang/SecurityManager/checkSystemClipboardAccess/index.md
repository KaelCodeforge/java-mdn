---
title: checkSystemClipboardAccess()
compat: java.lang.SecurityManager#checkSystemClipboardAccess
generated: true
---

# checkSystemClipboardAccess()

`SecurityManager` 的 `checkSystemClipboardAccess` 是实例方法，不接收参数。

```java
public void checkSystemClipboardAccess()
```

> 规范原文：Throws a SecurityException if the calling thread is not allowed to access the system clipboard. This method calls checkPermission with the AWTPermission("accessClipboard") permission. In the case of subset Profiles of Java SE that do not include the java.awt package, checkPermission is instead called to check the permission java.security.AllPermission. If you override this method, then you should…

## 返回值

没有返回值（`void`），调用它只为产生副作用。

## 示例

<!-- 示例待补 -->

这个成员还没有手写示例；签名、参数与规范原文已经能查清事实，示例等写它的时候补。

## 版本兼容性

{{Compat java.lang.SecurityManager#checkSystemClipboardAccess}}

## 参见

- {{Jref java.lang.SecurityManager#checkAccept}} —— 同类的方法，放在一起看更清楚
- {{Jref java.lang.SecurityManager#checkAccess-Thread}} —— 同类的方法，放在一起看更清楚
- [`SecurityManager`](../index.md) —— 这个类型的全部成员