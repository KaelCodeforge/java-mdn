---
title: clone()
compat: java.util.Hashtable#clone
generated: true
---

# clone()

`Hashtable` 的 `clone` 是实例方法，不接收参数，返回 `Object`。

```java
public Object clone()
```

> 规范原文：Creates a shallow copy of this hashtable. All the structure of the hashtable itself is copied, but the keys and values are not cloned. This is a relatively expensive operation

## 返回值

a clone of the hashtable

## 示例

<!-- 示例待补 -->

这个成员还没有手写示例；签名、参数与规范原文已经能查清事实，示例等写它的时候补。

## 版本兼容性

{{Compat java.util.Hashtable#clone}}

## 参见

- {{Jref java.util.Hashtable#clear}} —— 同类的方法，放在一起看更清楚
- {{Jref java.util.Hashtable#compute}} —— 同类的方法，放在一起看更清楚
- [`Hashtable`](../index.md) —— 这个类型的全部成员