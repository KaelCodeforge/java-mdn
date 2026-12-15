---
title: filter()
compat: java.util.Optional#filter
generated: true
---

# filter()

有值且满足条件就留着，否则变空

`Optional` 的 `filter` 是实例方法，接收 1 个参数，返回 `Optional<T>`。

```java
public Optional<T> filter(java.util.function.Predicate<? super T> predicate)
```

> 规范原文：If a value is present, and the value matches the given predicate, return an Optional describing the value, otherwise return an empty Optional

## 参数

*下面的释义是 javadoc 原文。*

<dl class="api-list">
<dt><code>predicate</code></dt>
<dd>a predicate to apply to the value, if present</dd>
</dl>

## 返回值

an Optional describing the value of this Optional if a value is present and the value matches the given predicate, otherwise an empty Optional

## 异常

| 情况 | 抛出的异常 |
|---|---|
| if the predicate is null | `NullPointerException` |

## 示例

<!-- 示例待补 -->

这个成员还没有手写示例；签名、参数与规范原文已经能查清事实，示例等写它的时候补。

## 版本兼容性

{{Compat java.util.Optional#filter}}

## 参见

- {{Jref java.util.Optional#empty}} —— 同类的方法，放在一起看更清楚
- {{Jref java.util.Optional#equals}} —— 同类的方法，放在一起看更清楚
- [`Optional`](../index.md) —— 这个类型的全部成员