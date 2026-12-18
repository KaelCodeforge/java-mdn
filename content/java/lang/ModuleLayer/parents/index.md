---
title: parents()
compat: java.lang.ModuleLayer#parents
generated: true
---

# parents()

`ModuleLayer` 的 `parents` 是实例方法，不接收参数，返回 `List<ModuleLayer>`。

```java
public List<ModuleLayer> parents()
```

> 规范原文：Returns an unmodifiable list of this layer's parents, in search order. If this is the layer then an empty list is returned

## 返回值

A possibly-empty unmodifiable list of this layer's parents

## 示例

<!-- 示例待补 -->

这个成员还没有手写示例；签名、参数与规范原文已经能查清事实，示例等写它的时候补。

## 版本兼容性

{{Compat java.lang.ModuleLayer#parents}}

## 参见

- {{Jref java.lang.ModuleLayer#boot}} —— 同类的方法，放在一起看更清楚
- {{Jref java.lang.ModuleLayer#configuration}} —— 同类的方法，放在一起看更清楚
- [`ModuleLayer`](../index.md) —— 这个类型的全部成员