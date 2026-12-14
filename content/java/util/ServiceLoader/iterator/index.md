---
title: iterator()
compat: java.util.ServiceLoader#iterator
generated: true
---

# iterator()

`ServiceLoader` 的 `iterator` 是实例方法，不接收参数，返回 `Iterator<S>`。

```java
public Iterator<S> iterator()
```

> 规范原文：Lazily loads the available providers of this loader's service. The iterator returned by this method first yields all of the elements of the provider cache, in instantiation order. It then lazily loads and instantiates any remaining providers, adding each one to the cache in turn. To achieve laziness the actual work of parsing the available provider-configuration files and instantiating providers m…

## 返回值

An iterator that lazily loads providers for this loader's service

## 示例

<!-- 示例待补 -->

这个成员还没有手写示例；签名、参数与规范原文已经能查清事实，示例等写它的时候补。

## 版本兼容性

{{Compat java.util.ServiceLoader#iterator}}

## 参见

- {{Jref java.util.ServiceLoader#load-Class}} —— 同类的方法，放在一起看更清楚
- {{Jref java.util.ServiceLoader#loadInstalled}} —— 同类的方法，放在一起看更清楚
- [`ServiceLoader`](../index.md) —— 这个类型的全部成员