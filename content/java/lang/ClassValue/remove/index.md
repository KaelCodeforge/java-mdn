---
title: remove()
compat: java.lang.ClassValue#remove
generated: true
---

# remove()

`ClassValue` 的 `remove` 是实例方法，接收 1 个参数。

```java
public void remove(Class<?> type)
```

> 规范原文：Removes the associated value for the given class. If this value is subsequently read for the same class, its value will be reinitialized by invoking its computeValue method. This may result in an additional invocation of the computeValue method for the given class. In order to explain the interaction between get and remove calls, we must model the state transitions of a class value to take into ac…

## 参数

*下面的释义是 javadoc 原文。*

<dl class="api-list">
<dt><code>type</code></dt>
<dd>the type whose class value must be removed</dd>
</dl>

## 返回值

没有返回值。

## 异常

| 情况 | 抛出的异常 |
|---|---|
| if the argument is null | `NullPointerException` |

## 示例

<!-- 示例待补 -->

这个成员还没有手写示例；签名、参数与规范原文已经能查清事实，示例等写它的时候补。

## 版本兼容性

{{Compat java.lang.ClassValue#remove}}

## 参见

- {{Jref java.lang.ClassValue#computeValue}} —— 同类的方法，放在一起看更清楚
- {{Jref java.lang.ClassValue#get}} —— 同类的方法，放在一起看更清楚
- [`ClassValue`](../index.md) —— 这个类型的全部成员