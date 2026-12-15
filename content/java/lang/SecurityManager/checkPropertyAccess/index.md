---
title: checkPropertyAccess()
compat: java.lang.SecurityManager#checkPropertyAccess
generated: true
---

# checkPropertyAccess()

`SecurityManager` 的 `checkPropertyAccess` 是实例方法，接收 1 个参数。

```java
public void checkPropertyAccess(String key)
```

> 规范原文：Throws a SecurityException if the calling thread is not allowed to access the system property with the specified key name. This method is used by the getProperty method of class System. This method calls checkPermission with the PropertyPermission(key, "read") permission. If you override this method, then you should make a call to super.checkPropertyAccess at the point the overridden method would…

## 参数

*下面的释义是 javadoc 原文。*

<dl class="api-list">
<dt><code>key</code></dt>
<dd>a system property key</dd>
</dl>

## 返回值

没有返回值（`void`），调用它只为产生副作用。

## 示例

<!-- 示例待补 -->

这个成员还没有手写示例；签名、参数与规范原文已经能查清事实，示例等写它的时候补。

## 版本兼容性

{{Compat java.lang.SecurityManager#checkPropertyAccess}}

## 参见

- {{Jref java.lang.SecurityManager#checkAccept}} —— 同类的方法，放在一起看更清楚
- {{Jref java.lang.SecurityManager#checkAccess-Thread}} —— 同类的方法，放在一起看更清楚
- [`SecurityManager`](../index.md) —— 这个类型的全部成员