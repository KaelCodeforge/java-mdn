---
title: clearAssertionStatus()
compat: java.lang.ClassLoader#clearAssertionStatus
generated: true
---

# clearAssertionStatus()

`ClassLoader` 的 `clearAssertionStatus` 是实例方法，不接收参数。

```java
public void clearAssertionStatus()
```

> 规范原文：Sets the default assertion status for this class loader to false and discards any package defaults or class assertion status settings associated with the class loader. This method is provided so that class loaders can be made to ignore any command line or persistent assertion status settings and "start with a clean slate."

## 返回值

没有返回值。

## 示例

<!-- 示例待补 -->

这个成员还没有手写示例；签名、参数与规范原文已经能查清事实，示例等写它的时候补。

## 版本兼容性

{{Compat java.lang.ClassLoader#clearAssertionStatus}}

## 参见

- {{Jref java.lang.ClassLoader#defineClass-String-ByteBuffer-ProtectionDomain}} —— 同类的方法，放在一起看更清楚
- {{Jref java.lang.ClassLoader#definePackage}} —— 同类的方法，放在一起看更清楚
- [`ClassLoader`](../index.md) —— 这个类型的全部成员