---
title: compareTo()
compat: java.util.UUID#compareTo
generated: true
---

# compareTo()

`UUID` 的 `compareTo` 是实例方法，接收 1 个参数，返回 `int`。

```java
public int compareTo(java.util.UUID value)
```

> 规范原文：Compares this UUID with the specified UUID. The first of two UUIDs is greater than the second if the most significant field in which the UUIDs differ is greater for the first UUID

## 参数

*下面的释义是 javadoc 原文。*

<dl class="api-list">
<dt><code>value</code></dt>
<dd>UUID to which this UUID is to be compared</dd>
</dl>

## 返回值

-1, 0 or 1 as this UUID is less than, equal to, or greater than val

## 示例

<!-- 示例待补 -->

这个成员还没有手写示例；签名、参数与规范原文已经能查清事实，示例等写它的时候补。

## 版本兼容性

{{Compat java.util.UUID#compareTo}}

## 参见

- {{Jref java.util.UUID#clockSequence}} —— 同类的方法，放在一起看更清楚
- {{Jref java.util.UUID#equals}} —— 同类的方法，放在一起看更清楚
- [`UUID`](../index.md) —— 这个类型的全部成员