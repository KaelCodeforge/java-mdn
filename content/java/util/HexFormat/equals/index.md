---
title: equals()
compat: java.util.HexFormat#equals
generated: true
---

# equals()

```java
public boolean equals(Object object)
```

## 描述

参数完全相同的两个 HexFormat 相等

`HexFormat` 的 `equals` 是实例方法，接收 1 个参数，返回 `boolean`。

> 规范原文：Returns true if the other object is a HexFormat with the same parameters

## 参数

*下面的释义是 javadoc 原文。*

<dl class="api-list">
<dt><code>object</code></dt>
<dd>an object, may be null</dd>
</dl>

## 返回值

true if the other object is a HexFormat and the parameters uppercase, delimiter, prefix, and suffix are equal; otherwise false

## 示例

<!-- 示例待补 -->

这个成员还没有手写示例；签名、参数与规范原文已经能查清事实，示例等写它的时候补。

## 版本兼容性

{{Compat java.util.HexFormat#equals}}

## 参见

- {{Jref java.util.HexFormat#delimiter}} —— 同类的方法，放在一起看更清楚
- {{Jref java.util.HexFormat#formatHex-T-byte}} —— 同类的方法，放在一起看更清楚
- [`HexFormat`](../index.md) —— 这个类型的全部成员