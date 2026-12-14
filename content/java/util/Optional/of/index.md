---
title: of()
compat: java.util.Optional#of
generated: true
---

# of()

包一个确定非 null 的值，传 null 立刻抛空指针

`Optional` 的 `of` 是静态方法，接收 1 个参数，返回 `Optional<T>`。

```java
public static Optional<T> of(T)
```

> 规范原文：Returns an Optional with the specified present non-null value

## 参数

*下面的释义是 javadoc 原文。*

<dl class="api-list">
<dt><code>&lt;T&gt;</code></dt>
<dd>the class of the value</dd>
<dt><code>value</code></dt>
<dd>the value to be present, which must be non-null</dd>
</dl>

## 返回值

an Optional with the value present

## 异常

| 情况 | 抛出的异常 |
|---|---|
| if value is null | `NullPointerException` |

## 示例

<!-- 示例待补 -->

这个成员还没有手写示例；签名、参数与规范原文已经能查清事实，示例等写它的时候补。

## 版本兼容性

{{Compat java.util.Optional#of}}

## 参见

- {{Jref java.util.Optional#empty}} —— 同类的方法，放在一起看更清楚
- {{Jref java.util.Optional#equals}} —— 同类的方法，放在一起看更清楚
- [`Optional`](../index.md) —— 这个类型的全部成员