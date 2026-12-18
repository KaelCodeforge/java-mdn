---
title: get()
compat: java.lang.ClassValue#get
generated: true
---

# get()

`ClassValue` 的 `get` 是实例方法，接收 1 个参数，返回 `T`。

```java
public T get(Class<?> type)
```

> 规范原文：Returns the value for the given class. If no value has yet been computed, it is obtained by an invocation of the computeValue method. The actual installation of the value on the class is performed atomically. At that point, if several racing threads have computed values, one is chosen, and returned to all the racing threads. The type parameter is typically a class, but it may be any type, such as…

## 参数

*下面的释义是 javadoc 原文。*

<dl class="api-list">
<dt><code>type</code></dt>
<dd>the type whose class value must be computed or retrieved</dd>
</dl>

## 返回值

the current value associated with this ClassValue, for the given class or interface

## 异常

| 情况 | 抛出的异常 |
|---|---|
| if the argument is null | `NullPointerException` |

## 示例

<!-- 示例待补 -->

这个成员还没有手写示例；签名、参数与规范原文已经能查清事实，示例等写它的时候补。

## 版本兼容性

{{Compat java.lang.ClassValue#get}}

## 参见

- {{Jref java.lang.ClassValue#computeValue}} —— 同类的方法，放在一起看更清楚
- {{Jref java.lang.ClassValue#remove}} —— 同类的方法，放在一起看更清楚
- [`ClassValue`](../index.md) —— 这个类型的全部成员