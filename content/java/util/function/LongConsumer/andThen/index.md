---
title: andThen()
compat: java.util.function.LongConsumer#andThen
generated: true
---

# andThen()

先自己消费，再把同一个 long 交给下一个

`LongConsumer` 的 `andThen` 是实例方法，接收 1 个参数，返回 `LongConsumer`。

```java
public LongConsumer andThen(java.util.function.LongConsumer value)
```

> 规范原文：Performs this operation on the given argument

## 参数

*下面的释义是 javadoc 原文。*

<dl class="api-list">
<dt><code>value</code></dt>
<dd>the input argument</dd>
</dl>

## 返回值

返回 `LongConsumer`。javadoc 没单独写 `@return`，语义见上面的规范原文。

## 示例

<!-- 示例待补 -->

这个成员还没有手写示例；签名、参数与规范原文已经能查清事实，示例等写它的时候补。

## 版本兼容性

{{Compat java.util.function.LongConsumer#andThen}}

## 参见

- {{Jref java.util.function.LongConsumer#accept}} —— 同类的方法，放在一起看更清楚
- [`LongConsumer`](../index.md) —— 这个类型的全部成员