---
title: getConstructor()
compat: java.lang.Class#getConstructor
generated: true
---

# getConstructor()

`Class` 的 `getConstructor` 是实例方法，接收 1 个参数，返回 `Constructor<T>`。

```java
public Constructor<T> getConstructor(Class<?>[] parameterTypes)
```

> 规范原文：Returns a Constructor object that reflects the specified public constructor of the class represented by this Class object. The parameterTypes parameter is an array of Class objects that identify the constructor's formal parameter types, in declared order. If this Class object represents an inner class declared in a non-static context, the formal parameter types include the explicit enclosing insta…

## 参数

*下面的释义是 javadoc 原文。*

<dl class="api-list">
<dt><code>parameterTypes</code></dt>
<dd>the parameter array</dd>
</dl>

## 返回值

the Constructor object of the public constructor that matches the specified parameterTypes

## 异常

| 情况 | 抛出的异常 |
|---|---|
| if a matching method is not found | `NoSuchMethodException` |
| If a security manager, s, is present and the caller's class loader is… | `SecurityException` |

## 示例

<!-- 示例待补 -->

这个成员还没有手写示例；签名、参数与规范原文已经能查清事实，示例等写它的时候补。

## 版本兼容性

{{Compat java.lang.Class#getConstructor}}

## 参见

- {{Jref java.lang.Class#asSubclass}} —— 同类的方法，放在一起看更清楚
- {{Jref java.lang.Class#cast}} —— 同类的方法，放在一起看更清楚
- [`Class`](../index.md) —— 这个类型的全部成员