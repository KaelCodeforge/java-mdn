---
title: supplier()
compat: java.lang.StableValue#supplier
generated: true
---

# supplier()

```java
public static Supplier<T> supplier(java.util.function.Supplier<? extends T> underlying)
```

## 描述

创建首次调用后缓存结果的稳定 Supplier

`StableValue` 的 `supplier` 是静态方法，接收 1 个参数，返回 `Supplier<T>`。

> 规范原文：a new stable supplier The returned supplier is a caching supplier that records the value of the provided underlying supplier upon being first accessed via the returned supplier's get() method. The provided underlying supplier is guaranteed to be successfully invoked at most once even in a multi-threaded environment. Competing threads invoking the returned supplier's get() method when a value is al…

## 参数

*下面的释义是 javadoc 原文。*

<dl class="api-list">
<dt><code>underlying</code></dt>
<dd>supplier used to compute a cached value</dd>
</dl>

## 返回值

返回 `Supplier<T>`。

## 示例

<!-- 示例待补 -->

这个成员还没有手写示例；签名、参数与规范原文已经能查清事实，示例等写它的时候补。

## 版本兼容性

{{Compat java.lang.StableValue#supplier}}

## 参见

- {{Jref java.lang.StableValue#equals}} —— 同类的方法，放在一起看更清楚
- {{Jref java.lang.StableValue#function}} —— 同类的方法，放在一起看更清楚
- [`StableValue`](../index.md) —— 这个类型的全部成员