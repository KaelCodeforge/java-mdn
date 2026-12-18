---
title: AbstractMap(...)
compat: java.util.AbstractMap#AbstractMap
generated: true
---

# AbstractMap(...)

`AbstractMap` 的构造器重载组，只有一个重载，参数形状见下面的签名块。

```java
protected AbstractMap()
```

> 规范原文：This class provides a skeletal implementation of the Map interface, to minimize the effort required to implement this interface. To implement an unmodifiable map, the programmer needs only to extend this class and provide an implementation for the entrySet method, which returns a set-view of the map's mappings. Typically, the returned set will, in turn, be implemented atop AbstractSet. This set sh…

## 返回值

没有返回值。

## 示例

<!-- 示例待补 -->

这个成员还没有手写示例；签名、参数与规范原文已经能查清事实，示例等写它的时候补。

## 版本兼容性

{{Compat java.util.AbstractMap#AbstractMap}}

## 参见

- {{Jref java.util.AbstractMap#clear}} —— 同类的方法，放在一起看更清楚
- {{Jref java.util.AbstractMap#clone}} —— 同类的方法，放在一起看更清楚
- [`AbstractMap`](../index.md) —— 这个类型的全部成员