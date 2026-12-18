---
title: addReads()
compat: java.lang.Module#addReads
generated: true
---

# addReads()

`Module` 的 `addReads` 是实例方法，接收 1 个参数，返回 `Module`。

```java
public Module addReads(Module other)
```

> 规范原文：If the caller's module is this module then update this module to read the given module. This method is a no-op if other is this module (all modules read themselves), this module is an unnamed module (as unnamed modules read all modules), or this module already reads other

## 参数

*下面的释义是 javadoc 原文。*

<dl class="api-list">
<dt><code>other</code></dt>
<dd>The other module</dd>
</dl>

## 返回值

this module

## 异常

| 情况 | 抛出的异常 |
|---|---|
| If this is a named module and the caller's module is not this module | `IllegalCallerException` |

## 示例

<!-- 示例待补 -->

这个成员还没有手写示例；签名、参数与规范原文已经能查清事实，示例等写它的时候补。

## 版本兼容性

{{Compat java.lang.Module#addReads}}

## 参见

- {{Jref java.lang.Module#addExports}} —— 同类的方法，放在一起看更清楚
- {{Jref java.lang.Module#addOpens}} —— 同类的方法，放在一起看更清楚
- [`Module`](../index.md) —— 这个类型的全部成员