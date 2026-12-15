---
title: andThen()
compat: java.util.function.Consumer#andThen
generated: true
---

# andThen()

先自己消费，再把这个值交给下一个 Consumer

`Consumer` 的 `andThen` 是实例方法，接收 1 个参数，返回 `Consumer<T>`。

```java
public Consumer<T> andThen(java.util.function.Consumer<? super T> consumer)
```

> 规范原文：Performs this operation on the given argument

## 参数

*下面的释义是 javadoc 原文。*

<dl class="api-list">
<dt><code>consumer</code></dt>
<dd>the input argument</dd>
</dl>

## 返回值

返回 `Consumer<T>`。javadoc 没单独写 `@return`，语义见上面的规范原文。

## 示例

<!-- 示例待补 -->

这个成员还没有手写示例；签名、参数与规范原文已经能查清事实，示例等写它的时候补。

## 版本兼容性

{{Compat java.util.function.Consumer#andThen}}

## 参见

- {{Jref java.util.function.Consumer#accept}} —— 同类的方法，放在一起看更清楚
- [`Consumer`](../index.md) —— 这个类型的全部成员