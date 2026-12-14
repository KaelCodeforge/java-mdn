---
title: reload()
compat: java.util.ServiceLoader#reload
generated: true
---

# reload()

`ServiceLoader` 的 `reload` 是实例方法，不接收参数。

```java
public void reload()
```

> 规范原文：Clear this loader's provider cache so that all providers will be reloaded. After invoking this method, subsequent invocations of the iterator method will lazily look up and instantiate providers from scratch, just as is done by a newly-created loader. This method is intended for use in situations in which new providers can be installed into a running Java virtual machine

## 返回值

没有返回值（`void`），调用它只为产生副作用。

## 示例

<!-- 示例待补 -->

这个成员还没有手写示例；签名、参数与规范原文已经能查清事实，示例等写它的时候补。

## 版本兼容性

{{Compat java.util.ServiceLoader#reload}}

## 参见

- {{Jref java.util.ServiceLoader#iterator}} —— 同类的方法，放在一起看更清楚
- {{Jref java.util.ServiceLoader#load-Class}} —— 同类的方法，放在一起看更清楚
- [`ServiceLoader`](../index.md) —— 这个类型的全部成员