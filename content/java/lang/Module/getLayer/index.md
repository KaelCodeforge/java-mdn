---
title: getLayer()
compat: java.lang.Module#getLayer
generated: true
---

# getLayer()

`Module` 的 `getLayer` 是实例方法，不接收参数，返回 `ModuleLayer`。

```java
public ModuleLayer getLayer()
```

> 规范原文：Returns the module layer that contains this module or null if this module is not in a module layer. A module layer contains named modules and therefore this method always returns null when invoked on an unnamed module. &lt;a href="reflect/Proxy.html#dynamicmodule"&gt;Dynamic modules&lt;/a&gt; are named modules that are generated at runtime. A dynamic module may or may not be in a module layer

## 返回值

The module layer that contains this module

## 示例

<!-- 示例待补 -->

这个成员还没有手写示例；签名、参数与规范原文已经能查清事实，示例等写它的时候补。

## 版本兼容性

{{Compat java.lang.Module#getLayer}}

## 参见

- {{Jref java.lang.Module#addExports}} —— 同类的方法，放在一起看更清楚
- {{Jref java.lang.Module#addOpens}} —— 同类的方法，放在一起看更清楚
- [`Module`](../index.md) —— 这个类型的全部成员