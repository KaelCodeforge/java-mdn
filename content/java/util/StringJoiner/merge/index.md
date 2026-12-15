---
title: merge()
compat: java.util.StringJoiner#merge
generated: true
---

# merge()

`StringJoiner` 的 `merge` 是实例方法，接收 1 个参数，返回 `StringJoiner`。

```java
public StringJoiner merge(java.util.StringJoiner other)
```

> 规范原文：Adds the contents of the given StringJoiner without prefix and suffix as the next element if it is non-empty. If the given StringJoiner is empty, the call has no effect. A StringJoiner is empty if add() has never been called, and if merge() has never been called with a non-empty StringJoiner argument. If the other StringJoiner is using a different delimiter, then elements from the other StringJoin…

## 参数

*下面的释义是 javadoc 原文。*

<dl class="api-list">
<dt><code>other</code></dt>
<dd>The StringJoiner whose contents should be merged into this one</dd>
</dl>

## 返回值

This StringJoiner

## 异常

| 情况 | 抛出的异常 |
|---|---|
| if the other StringJoiner is null | `NullPointerException` |

## 示例

<!-- 示例待补 -->

这个成员还没有手写示例；签名、参数与规范原文已经能查清事实，示例等写它的时候补。

## 版本兼容性

{{Compat java.util.StringJoiner#merge}}

## 参见

- {{Jref java.util.StringJoiner#add}} —— 同类的方法，放在一起看更清楚
- {{Jref java.util.StringJoiner#length}} —— 同类的方法，放在一起看更清楚
- [`StringJoiner`](../index.md) —— 这个类型的全部成员