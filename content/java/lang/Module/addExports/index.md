---
title: addExports()
compat: java.lang.Module#addExports
generated: true
---

# addExports()

`Module` 的 `addExports` 是实例方法，接收 2 个参数，返回 `Module`。

```java
public Module addExports(String pn, Module other)
```

> 规范原文：If the caller's module is this module then update this module to export the given package to the given module. This method has no effect if the package is already exported (or open) to the given module

## 参数

*下面的释义是 javadoc 原文。*

<dl class="api-list">
<dt><code>pn</code></dt>
<dd>The package name</dd>
<dt><code>other</code></dt>
<dd>The module</dd>
</dl>

## 返回值

this module

## 异常

| 情况 | 抛出的异常 |
|---|---|
| If pn is null, or this is a named module and the package pn is not a p… | `IllegalArgumentException` |
| If this is a named module and the caller's module is not this module | `IllegalCallerException` |

## 示例

<!-- 示例待补 -->

这个成员还没有手写示例；签名、参数与规范原文已经能查清事实，示例等写它的时候补。

## 版本兼容性

{{Compat java.lang.Module#addExports}}

## 参见

- {{Jref java.lang.Module#addOpens}} —— 同类的方法，放在一起看更清楚
- {{Jref java.lang.Module#addReads}} —— 同类的方法，放在一起看更清楚
- [`Module`](../index.md) —— 这个类型的全部成员