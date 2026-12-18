---
title: addOpens()
compat: java.lang.Module#addOpens
generated: true
---

# addOpens()

`Module` 的 `addOpens` 是实例方法，接收 2 个参数，返回 `Module`。

```java
public Module addOpens(String pn, Module other)
```

> 规范原文：If this module has opened a package to at least the caller module then update this module to open the package to the given module. Opening a package with this method allows all types in the package, and all their members, not just public types and their public members, to be reflected on by the given module when using APIs that support private access or a way to bypass or suppress default Java lan…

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
| If this is a named module and this module has not opened the package t… | `IllegalCallerException` |

## 示例

<!-- 示例待补 -->

这个成员还没有手写示例；签名、参数与规范原文已经能查清事实，示例等写它的时候补。

## 版本兼容性

{{Compat java.lang.Module#addOpens}}

## 参见

- {{Jref java.lang.Module#addExports}} —— 同类的方法，放在一起看更清楚
- {{Jref java.lang.Module#addReads}} —— 同类的方法，放在一起看更清楚
- [`Module`](../index.md) —— 这个类型的全部成员