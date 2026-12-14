---
title: checkCreateClassLoader()
compat: java.lang.SecurityManager#checkCreateClassLoader
generated: true
---

# checkCreateClassLoader()

`SecurityManager` 的 `checkCreateClassLoader` 是实例方法，不接收参数。

```java
public void checkCreateClassLoader()
```

> 规范原文：Throws a SecurityException if the calling thread is not allowed to create a new class loader. This method calls checkPermission with the RuntimePermission("createClassLoader") permission. If you override this method, then you should make a call to super.checkCreateClassLoader at the point the overridden method would normally throw an exception

## 返回值

没有返回值（`void`），调用它只为产生副作用。

## 示例

<!-- 示例待补 -->

这个成员还没有手写示例；签名、参数与规范原文已经能查清事实，示例等写它的时候补。

## 版本兼容性

{{Compat java.lang.SecurityManager#checkCreateClassLoader}}

## 参见

- {{Jref java.lang.SecurityManager#checkAccept}} —— 同类的方法，放在一起看更清楚
- {{Jref java.lang.SecurityManager#checkAccess-Thread}} —— 同类的方法，放在一起看更清楚
- [`SecurityManager`](../index.md) —— 这个类型的全部成员