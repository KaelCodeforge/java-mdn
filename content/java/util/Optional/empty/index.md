---
title: empty()
compat: java.util.Optional#empty
generated: true
---

# empty()

拿一个空 Optional，全局共用，不用 new

`Optional` 的 `empty` 是静态方法，不接收参数，返回 `Optional<T>`。

```java
public static Optional<T> empty()
```

> 规范原文：Returns an empty Optional instance. No value is present for this Optional

## 参数

*下面的释义是 javadoc 原文。*

<dl class="api-list">
<dt><code>&lt;T&gt;</code></dt>
<dd>Type of the non-existent value</dd>
</dl>

## 返回值

an empty Optional

## 示例

<!-- 示例待补 -->

这个成员还没有手写示例；签名、参数与规范原文已经能查清事实，示例等写它的时候补。

## 版本兼容性

{{Compat java.util.Optional#empty}}

## 参见

- {{Jref java.util.Optional#equals}} —— 同类的方法，放在一起看更清楚
- {{Jref java.util.Optional#filter}} —— 同类的方法，放在一起看更清楚
- [`Optional`](../index.md) —— 这个类型的全部成员