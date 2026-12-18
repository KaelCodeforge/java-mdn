---
title: getParent()
compat: java.lang.ClassLoader#getParent
generated: true
---

# getParent()

`ClassLoader` 的 `getParent` 是实例方法，不接收参数，返回 `ClassLoader`。

```java
public final ClassLoader getParent()
```

> 规范原文：Returns the parent class loader for delegation. Some implementations may use null to represent the bootstrap class loader. This method will return null in such implementations if this class loader's parent is the bootstrap class loader. If a security manager is present, and the invoker's class loader is not null and is not an ancestor of this class loader, then this method invokes the security man…

## 返回值

The parent ClassLoader

## 异常

| 情况 | 抛出的异常 |
|---|---|
| If a security manager exists and its checkPermission method doesn't al… | `SecurityException` |

## 示例

<!-- 示例待补 -->

这个成员还没有手写示例；签名、参数与规范原文已经能查清事实，示例等写它的时候补。

## 版本兼容性

{{Compat java.lang.ClassLoader#getParent}}

## 参见

- {{Jref java.lang.ClassLoader#clearAssertionStatus}} —— 同类的方法，放在一起看更清楚
- {{Jref java.lang.ClassLoader#defineClass-String-ByteBuffer-ProtectionDomain}} —— 同类的方法，放在一起看更清楚
- [`ClassLoader`](../index.md) —— 这个类型的全部成员