---
title: setOrThrow()
compat: java.lang.StableValue#setOrThrow
generated: true
---

# setOrThrow()

```java
public abstract void setOrThrow(T contents)
```

## 描述

设置内容，已设置过则抛 IllegalStateException

`StableValue` 的 `setOrThrow` 是实例方法，接收 1 个参数。

> 规范原文：Sets the contents of this StableValue to the provided contents, or, if already set, throws IllegalStateException. When this method returns (or throws an exception), the contents is always set

## 参数

*下面的释义是 javadoc 原文。*

<dl class="api-list">
<dt><code>contents</code></dt>
<dd>to set</dd>
</dl>

## 返回值

没有返回值。

## 异常

| 情况 | 抛出的异常 |
|---|---|
| if the contents was already set | `IllegalStateException` |

## 示例

<!-- 示例待补 -->

这个成员还没有手写示例；签名、参数与规范原文已经能查清事实，示例等写它的时候补。

## 版本兼容性

{{Compat java.lang.StableValue#setOrThrow}}

## 参见

- {{Jref java.lang.StableValue#equals}} —— 同类的方法，放在一起看更清楚
- {{Jref java.lang.StableValue#function}} —— 同类的方法，放在一起看更清楚
- [`StableValue`](../index.md) —— 这个类型的全部成员