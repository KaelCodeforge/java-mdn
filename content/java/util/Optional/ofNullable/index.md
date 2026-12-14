---
title: ofNullable()
compat: java.util.Optional#ofNullable
generated: true
---

# ofNullable()

可能为 null 时用它，null 会得到一个空 Optional

`Optional` 的 `ofNullable` 是静态方法，接收 1 个参数，返回 `Optional<T>`。

```java
public static Optional<T> ofNullable(T)
```

> 规范原文：Returns an Optional describing the specified value, if non-null, otherwise returns an empty Optional

## 参数

*下面的释义是 javadoc 原文。*

<dl class="api-list">
<dt><code>&lt;T&gt;</code></dt>
<dd>the class of the value</dd>
<dt><code>value</code></dt>
<dd>the possibly-null value to describe</dd>
</dl>

## 返回值

an Optional with a present value if the specified value is non-null, otherwise an empty Optional

## 示例

<!-- 示例待补 -->

这个成员还没有手写示例；签名、参数与规范原文已经能查清事实，示例等写它的时候补。

## 版本兼容性

{{Compat java.util.Optional#ofNullable}}

## 参见

- {{Jref java.util.Optional#empty}} —— 同类的方法，放在一起看更清楚
- {{Jref java.util.Optional#equals}} —— 同类的方法，放在一起看更清楚
- [`Optional`](../index.md) —— 这个类型的全部成员