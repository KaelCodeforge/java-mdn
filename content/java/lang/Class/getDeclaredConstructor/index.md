---
title: getDeclaredConstructor()
compat: java.lang.Class#getDeclaredConstructor
generated: true
---

# getDeclaredConstructor()

`Class` 的 `getDeclaredConstructor` 是实例方法，接收 1 个参数，返回 `Constructor<T>`。

```java
public Constructor<T> getDeclaredConstructor(Class<?>[] parameterTypes)
```

> 规范原文：Returns a Constructor object that reflects the specified constructor of the class or interface represented by this Class object. The parameterTypes parameter is an array of Class objects that identify the constructor's formal parameter types, in declared order. If this Class object represents an inner class declared in a non-static context, the formal parameter types include the explicit enclosing…

## 参数

*下面的释义是 javadoc 原文。*

<dl class="api-list">
<dt><code>parameterTypes</code></dt>
<dd>the parameter array</dd>
</dl>

## 返回值

The Constructor object for the constructor with the specified parameter list

## 异常

| 情况 | 抛出的异常 |
|---|---|
| if a matching method is not found | `NoSuchMethodException` |
| If a security manager, s, is present and any of the following conditio… | `SecurityException` |

## 示例

<!-- 示例待补 -->

这个成员还没有手写示例；签名、参数与规范原文已经能查清事实，示例等写它的时候补。

## 版本兼容性

{{Compat java.lang.Class#getDeclaredConstructor}}

## 参见

- {{Jref java.lang.Class#asSubclass}} —— 同类的方法，放在一起看更清楚
- {{Jref java.lang.Class#cast}} —— 同类的方法，放在一起看更清楚
- [`Class`](../index.md) —— 这个类型的全部成员