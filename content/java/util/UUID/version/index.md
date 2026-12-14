---
title: version()
compat: java.util.UUID#version
generated: true
---

# version()

`UUID` 的 `version` 是实例方法，不接收参数，返回 `int`。

```java
public int version()
```

> 规范原文：The version number associated with this UUID. The version number describes how this UUID was generated. The version number has the following meaning: &lt;ul&gt; &lt;li&gt;1 Time-based UUID &lt;li&gt;2 DCE security UUID &lt;li&gt;3 Name-based UUID &lt;li&gt;4 Randomly generated UUID &lt;/ul&gt;

## 返回值

The version number of this UUID

## 示例

<!-- 示例待补 -->

这个成员还没有手写示例；签名、参数与规范原文已经能查清事实，示例等写它的时候补。

## 版本兼容性

{{Compat java.util.UUID#version}}

## 参见

- {{Jref java.util.UUID#clockSequence}} —— 同类的方法，放在一起看更清楚
- {{Jref java.util.UUID#compareTo}} —— 同类的方法，放在一起看更清楚
- [`UUID`](../index.md) —— 这个类型的全部成员