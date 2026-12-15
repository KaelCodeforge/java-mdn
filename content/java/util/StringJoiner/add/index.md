---
title: add()
compat: java.util.StringJoiner#add
generated: true
---

# add()

`StringJoiner` 的 `add` 是实例方法，接收 1 个参数，返回 `StringJoiner`。

```java
public StringJoiner add(CharSequence newElement)
```

> 规范原文：Adds a copy of the given CharSequence value as the next element of the StringJoiner value. If newElement is null, then "null" is added

## 参数

*下面的释义是 javadoc 原文。*

<dl class="api-list">
<dt><code>newElement</code></dt>
<dd>The element to add</dd>
</dl>

## 返回值

a reference to this StringJoiner

## 示例

<!-- 示例待补 -->

这个成员还没有手写示例；签名、参数与规范原文已经能查清事实，示例等写它的时候补。

## 版本兼容性

{{Compat java.util.StringJoiner#add}}

## 参见

- {{Jref java.util.StringJoiner#length}} —— 同类的方法，放在一起看更清楚
- {{Jref java.util.StringJoiner#merge}} —— 同类的方法，放在一起看更清楚
- [`StringJoiner`](../index.md) —— 这个类型的全部成员