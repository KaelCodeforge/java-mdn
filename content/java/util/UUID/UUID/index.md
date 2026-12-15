---
title: UUID(...)
compat: java.util.UUID#UUID
generated: true
---

# UUID(...)

`UUID` 的构造器重载组，只有一个重载，参数形状见下面的签名块。

```java
public UUID(long mostSignificantBits, long leastSignificantBits)
```

> 规范原文：Constructs a new UUID using the specified data. mostSigBits is used for the most significant 64 bits of the UUID and leastSigBits becomes the least significant 64 bits of the UUID

## 参数

*下面的释义是 javadoc 原文。*

<dl class="api-list">
<dt><code>mostSignificantBits</code></dt>
<dd>The most significant bits of the UUID</dd>
<dt><code>leastSignificantBits</code></dt>
<dd>The least significant bits of the UUID</dd>
</dl>

## 返回值

没有返回值。

## 示例

<!-- 示例待补 -->

这个成员还没有手写示例；签名、参数与规范原文已经能查清事实，示例等写它的时候补。

## 版本兼容性

{{Compat java.util.UUID#UUID}}

## 参见

- {{Jref java.util.UUID#clockSequence}} —— 同类的方法，放在一起看更清楚
- {{Jref java.util.UUID#compareTo}} —— 同类的方法，放在一起看更清楚
- [`UUID`](../index.md) —— 这个类型的全部成员