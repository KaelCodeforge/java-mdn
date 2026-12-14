---
title: checkPropertiesAccess()
compat: java.lang.SecurityManager#checkPropertiesAccess
generated: true
---

# checkPropertiesAccess()

`SecurityManager` 的 `checkPropertiesAccess` 是实例方法，不接收参数。

```java
public void checkPropertiesAccess()
```

> 规范原文：Throws a SecurityException if the calling thread is not allowed to access or modify the system properties. This method is used by the getProperties and setProperties methods of class System. This method calls checkPermission with the PropertyPermission("*", "read,write") permission. If you override this method, then you should make a call to super.checkPropertiesAccess at the point the overridden…

## 返回值

没有返回值（`void`），调用它只为产生副作用。

## 示例

<!-- 示例待补 -->

这个成员还没有手写示例；签名、参数与规范原文已经能查清事实，示例等写它的时候补。

## 版本兼容性

{{Compat java.lang.SecurityManager#checkPropertiesAccess}}

## 参见

- {{Jref java.lang.SecurityManager#checkAccept}} —— 同类的方法，放在一起看更清楚
- {{Jref java.lang.SecurityManager#checkAccess-Thread}} —— 同类的方法，放在一起看更清楚
- [`SecurityManager`](../index.md) —— 这个类型的全部成员