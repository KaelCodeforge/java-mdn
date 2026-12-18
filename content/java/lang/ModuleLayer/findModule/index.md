---
title: findModule()
compat: java.lang.ModuleLayer#findModule
generated: true
---

# findModule()

`ModuleLayer` 的 `findModule` 是实例方法，接收 1 个参数，返回 `Optional<Module>`。

```java
public Optional<Module> findModule(String name)
```

> 规范原文：Returns the module with the given name in this layer, or if not in this layer, the parent layers. Finding a module in parent layers is equivalent to invoking findModule on each parent, in search order, until the module is found or all parents have been searched. In a tree of layers then this is equivalent to a depth-first search

## 参数

*下面的释义是 javadoc 原文。*

<dl class="api-list">
<dt><code>name</code></dt>
<dd>The name of the module to find</dd>
</dl>

## 返回值

The module with the given name or an empty Optional if there isn't a module with this name in this layer or any parent layer

## 示例

<!-- 示例待补 -->

这个成员还没有手写示例；签名、参数与规范原文已经能查清事实，示例等写它的时候补。

## 版本兼容性

{{Compat java.lang.ModuleLayer#findModule}}

## 参见

- {{Jref java.lang.ModuleLayer#boot}} —— 同类的方法，放在一起看更清楚
- {{Jref java.lang.ModuleLayer#configuration}} —— 同类的方法，放在一起看更清楚
- [`ModuleLayer`](../index.md) —— 这个类型的全部成员