---
title: getMethod()
compat: java.lang.Class#getMethod
generated: true
---

# getMethod()

`Class` 的 `getMethod` 是实例方法，接收 2 个参数，返回 `Method`。

```java
public Method getMethod(String name, Class<?>[] parameterTypes)
```

> 规范原文：Returns a Method object that reflects the specified public member method of the class or interface represented by this Class object. The name parameter is a String specifying the simple name of the desired method. The parameterTypes parameter is an array of Class objects that identify the method's formal parameter types, in declared order. If parameterTypes is null, it is treated as if it were an…

## 参数

*下面的释义是 javadoc 原文。*

<dl class="api-list">
<dt><code>name</code></dt>
<dd>the name of the method</dd>
<dt><code>parameterTypes</code></dt>
<dd>the list of parameters</dd>
</dl>

## 返回值

the Method object that matches the specified name and parameterTypes

## 异常

| 情况 | 抛出的异常 |
|---|---|
| if a matching method is not found or if the name is " init "or " clini… | `NoSuchMethodException` |
| if name is null | `NullPointerException` |
| If a security manager, s, is present and the caller's class loader is… | `SecurityException` |

## 示例

<!-- 示例待补 -->

这个成员还没有手写示例；签名、参数与规范原文已经能查清事实，示例等写它的时候补。

## 版本兼容性

{{Compat java.lang.Class#getMethod}}

## 参见

- {{Jref java.lang.Class#asSubclass}} —— 同类的方法，放在一起看更清楚
- {{Jref java.lang.Class#cast}} —— 同类的方法，放在一起看更清楚
- [`Class`](../index.md) —— 这个类型的全部成员