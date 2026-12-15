---
title: orElse()
compat: java.util.OptionalLong#orElse
generated: true
---

# orElse()

`OptionalLong` 的 `orElse` 是实例方法，接收 1 个参数，返回 `long`。

```java
public long orElse(long other)
```

> 规范原文：Return the value if present, otherwise return other

## 参数

*下面的释义是 javadoc 原文。*

<dl class="api-list">
<dt><code>other</code></dt>
<dd>the value to be returned if there is no value present</dd>
</dl>

## 返回值

the value, if present, otherwise other

## 示例

<!-- 示例待补 -->

这个成员还没有手写示例；签名、参数与规范原文已经能查清事实，示例等写它的时候补。

## 版本兼容性

{{Compat java.util.OptionalLong#orElse}}

## 参见

- {{Jref java.util.OptionalLong#empty}} —— 同类的方法，放在一起看更清楚
- {{Jref java.util.OptionalLong#equals}} —— 同类的方法，放在一起看更清楚
- [`OptionalLong`](../index.md) —— 这个类型的全部成员