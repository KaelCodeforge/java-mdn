---
title: trySet()
compat: java.lang.StableValue#trySet
generated: true
---

# trySet()

```java
public abstract boolean trySet(T contents)
```

## 描述

尝试设置内容，已设置过则返回 false

`StableValue` 的 `trySet` 是实例方法，接收 1 个参数，返回 `boolean`。

> 规范原文：Tries to set the contents of this StableValue to the provided contents. The contents of this StableValue can only be set once, implying this method only returns true once. When this method returns, the contents of this StableValue is always set

## 参数

*下面的释义是 javadoc 原文。*

<dl class="api-list">
<dt><code>contents</code></dt>
<dd>to set</dd>
</dl>

## 返回值

true if the contents of this StableValue was set to the provided contents, false otherwise

## 异常

| 情况 | 抛出的异常 |
|---|---|
| if a supplier invoked by #orElseSet(Supplier) recursively attempts to… | `IllegalStateException` |

## 示例

<!-- 示例待补 -->

这个成员还没有手写示例；签名、参数与规范原文已经能查清事实，示例等写它的时候补。

## 版本兼容性

{{Compat java.lang.StableValue#trySet}}

## 参见

- {{Jref java.lang.StableValue#equals}} —— 同类的方法，放在一起看更清楚
- {{Jref java.lang.StableValue#function}} —— 同类的方法，放在一起看更清楚
- [`StableValue`](../index.md) —— 这个类型的全部成员