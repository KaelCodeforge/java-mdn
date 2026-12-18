---
title: getSystemClassLoader()
compat: java.lang.ClassLoader#getSystemClassLoader
generated: true
---

# getSystemClassLoader()

`ClassLoader` 的 `getSystemClassLoader` 是静态方法，不接收参数，返回 `ClassLoader`。

```java
public static ClassLoader getSystemClassLoader()
```

> 规范原文：Returns the system class loader for delegation. This is the default delegation parent for new ClassLoader instances, and is typically the class loader used to start the application. This method is first invoked early in the runtime's startup sequence, at which point it creates the system class loader and sets it as the context class loader of the invoking Thread. The default system class loader is…

## 返回值

The system ClassLoader for delegation, or null if none

## 异常

| 情况 | 抛出的异常 |
|---|---|
| If a security manager exists and its checkPermission method doesn't al… | `SecurityException` |
| If invoked recursively during the construction of the class loader spe… | `IllegalStateException` |
| If the system property "java.system.class.loader" is defined but the n… | `Error` |

## 示例

<!-- 示例待补 -->

这个成员还没有手写示例；签名、参数与规范原文已经能查清事实，示例等写它的时候补。

## 版本兼容性

{{Compat java.lang.ClassLoader#getSystemClassLoader}}

## 参见

- {{Jref java.lang.ClassLoader#clearAssertionStatus}} —— 同类的方法，放在一起看更清楚
- {{Jref java.lang.ClassLoader#defineClass-String-ByteBuffer-ProtectionDomain}} —— 同类的方法，放在一起看更清楚
- [`ClassLoader`](../index.md) —— 这个类型的全部成员