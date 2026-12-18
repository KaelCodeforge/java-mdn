---
title: registerAsParallelCapable()
compat: java.lang.ClassLoader#registerAsParallelCapable
generated: true
---

# registerAsParallelCapable()

`ClassLoader` 的 `registerAsParallelCapable` 是静态方法，不接收参数，返回 `boolean`。

```java
protected static boolean registerAsParallelCapable()
```

> 规范原文：Registers the caller as parallel capable. The registration succeeds if and only if all of the following conditions are met: &lt;ol&gt; &lt;li&gt; no instance of the caller has been created&lt;/li&gt; &lt;li&gt; all of the super classes (except class Object) of the caller are registered as parallel capable&lt;/li&gt; &lt;/ol&gt; Note that once a class loader is registered as parallel capable, there…

## 返回值

true if the caller is successfully registered as parallel capable and false if otherwise

## 示例

<!-- 示例待补 -->

这个成员还没有手写示例；签名、参数与规范原文已经能查清事实，示例等写它的时候补。

## 版本兼容性

{{Compat java.lang.ClassLoader#registerAsParallelCapable}}

## 参见

- {{Jref java.lang.ClassLoader#clearAssertionStatus}} —— 同类的方法，放在一起看更清楚
- {{Jref java.lang.ClassLoader#defineClass-String-ByteBuffer-ProtectionDomain}} —— 同类的方法，放在一起看更清楚
- [`ClassLoader`](../index.md) —— 这个类型的全部成员