---
title: orElseThrow()
compat: java.util.OptionalLong#orElseThrow
generated: true
---

# orElseThrow()

`OptionalLong` 的 `orElseThrow` 是实例方法，接收 1 个参数，返回 `long`。

```java
public long orElseThrow(java.util.function.Supplier<X>)
```

> 规范原文：Return the contained value, if present, otherwise throw an exception to be created by the provided supplier

## 参数

*下面的释义是 javadoc 原文。*

<dl class="api-list">
<dt><code>&lt;X&gt;</code></dt>
<dd>Type of the exception to be thrown</dd>
<dt><code>exceptionSupplier</code></dt>
<dd>The supplier which will return the exception to be thrown</dd>
</dl>

## 返回值

the present value

## 异常

| 情况 | 抛出的异常 |
|---|---|
| if there is no value present | `X` |
| if no value is present and exceptionSupplier is null | `NullPointerException` |

## 示例

<!-- 示例待补 -->

这个成员还没有手写示例；签名、参数与规范原文已经能查清事实，示例等写它的时候补。

## 版本兼容性

{{Compat java.util.OptionalLong#orElseThrow}}

## 参见

- {{Jref java.util.OptionalLong#empty}} —— 同类的方法，放在一起看更清楚
- {{Jref java.util.OptionalLong#equals}} —— 同类的方法，放在一起看更清楚
- [`OptionalLong`](../index.md) —— 这个类型的全部成员