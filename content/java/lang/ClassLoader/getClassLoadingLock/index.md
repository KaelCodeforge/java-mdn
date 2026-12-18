---
title: getClassLoadingLock()
compat: java.lang.ClassLoader#getClassLoadingLock
generated: true
---

# getClassLoadingLock()

`ClassLoader` 的 `getClassLoadingLock` 是实例方法，接收 1 个参数，返回 `Object`。

```java
protected Object getClassLoadingLock(String className)
```

> 规范原文：Returns the lock object for class loading operations. For backward compatibility, the default implementation of this method behaves as follows. If this ClassLoader object is registered as parallel capable, the method returns a dedicated object associated with the specified class name. Otherwise, the method returns this ClassLoader object

## 参数

*下面的释义是 javadoc 原文。*

<dl class="api-list">
<dt><code>className</code></dt>
<dd>The name of the to-be-loaded class</dd>
</dl>

## 返回值

the lock for class loading operations

## 异常

| 情况 | 抛出的异常 |
|---|---|
| If registered as parallel capable and className is null | `NullPointerException` |

## 示例

<!-- 示例待补 -->

这个成员还没有手写示例；签名、参数与规范原文已经能查清事实，示例等写它的时候补。

## 版本兼容性

{{Compat java.lang.ClassLoader#getClassLoadingLock}}

## 参见

- {{Jref java.lang.ClassLoader#clearAssertionStatus}} —— 同类的方法，放在一起看更清楚
- {{Jref java.lang.ClassLoader#defineClass-String-ByteBuffer-ProtectionDomain}} —— 同类的方法，放在一起看更清楚
- [`ClassLoader`](../index.md) —— 这个类型的全部成员