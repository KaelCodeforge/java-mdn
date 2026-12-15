---
title: getDeclaredMethod()
compat: java.lang.Class#getDeclaredMethod
generated: true
---

# getDeclaredMethod()

`Class` 的 `getDeclaredMethod` 是实例方法，接收 2 个参数，返回 `Method`。

```java
public Method getDeclaredMethod(String name, Class<?>[] parameterTypes)
```

> 规范原文：Returns a Method object that reflects the specified declared method of the class or interface represented by this Class object. The name parameter is a String that specifies the simple name of the desired method, and the parameterTypes parameter is an array of Class objects that identify the method's formal parameter types, in declared order. If more than one method with the same parameter types i…

## 参数

*下面的释义是 javadoc 原文。*

<dl class="api-list">
<dt><code>name</code></dt>
<dd>the name of the method</dd>
<dt><code>parameterTypes</code></dt>
<dd>the parameter array</dd>
</dl>

## 返回值

the Method object for the method of this class matching the specified name and parameters

## 异常

| 情况 | 抛出的异常 |
|---|---|
| if a matching method is not found | `NoSuchMethodException` |
| if name is null | `NullPointerException` |
| If a security manager, s, is present and any of the following conditio… | `SecurityException` |

## 示例

<!-- 示例待补 -->

这个成员还没有手写示例；签名、参数与规范原文已经能查清事实，示例等写它的时候补。

## 版本兼容性

{{Compat java.lang.Class#getDeclaredMethod}}

## 参见

- {{Jref java.lang.Class#asSubclass}} —— 同类的方法，放在一起看更清楚
- {{Jref java.lang.Class#cast}} —— 同类的方法，放在一起看更清楚
- [`Class`](../index.md) —— 这个类型的全部成员