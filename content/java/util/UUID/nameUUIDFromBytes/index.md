---
title: nameUUIDFromBytes()
compat: java.util.UUID#nameUUIDFromBytes
generated: true
---

# nameUUIDFromBytes()

`UUID` 的 `nameUUIDFromBytes` 是静态方法，接收 1 个参数，返回 `UUID`。

```java
public static UUID nameUUIDFromBytes(byte[] name)
```

> 规范原文：Static factory to retrieve a type 3 (name based) UUID based on the specified byte array

## 参数

*下面的释义是 javadoc 原文。*

<dl class="api-list">
<dt><code>name</code></dt>
<dd>A byte array to be used to construct a UUID</dd>
</dl>

## 返回值

A UUID generated from the specified array

## 示例

<!-- 示例待补 -->

这个成员还没有手写示例；签名、参数与规范原文已经能查清事实，示例等写它的时候补。

## 版本兼容性

{{Compat java.util.UUID#nameUUIDFromBytes}}

## 参见

- {{Jref java.util.UUID#clockSequence}} —— 同类的方法，放在一起看更清楚
- {{Jref java.util.UUID#compareTo}} —— 同类的方法，放在一起看更清楚
- [`UUID`](../index.md) —— 这个类型的全部成员