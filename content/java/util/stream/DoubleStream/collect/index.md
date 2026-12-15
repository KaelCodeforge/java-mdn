---
title: collect()
compat: java.util.stream.DoubleStream#collect
generated: true
---

# collect()

`DoubleStream` 的 `collect` 是实例方法，接收 3 个参数，返回 `R`。

```java
public abstract R collect(java.util.function.Supplier<R> supplier, java.util.function.ObjDoubleConsumer<R> accumulator, java.util.function.BiConsumer<R, R> combiner)
```

## 参数

*参数名取自 JDK 源码；javadoc 没写每个参数的说明。*

<dl class="api-list">
<dt><code>supplier</code></dt>
<dd>javadoc 里没有这个参数的说明。</dd>
<dt><code>accumulator</code></dt>
<dd>javadoc 里没有这个参数的说明。</dd>
<dt><code>combiner</code></dt>
<dd>javadoc 里没有这个参数的说明。</dd>
</dl>

## 返回值

返回 `R`。javadoc 没单独写 `@return`，语义见上面的规范原文。

## 示例

<!-- 示例待补 -->

这个成员还没有手写示例；签名、参数与规范原文已经能查清事实，示例等写它的时候补。

## 版本兼容性

{{Compat java.util.stream.DoubleStream#collect}}

## 参见

- {{Jref java.util.stream.DoubleStream#allMatch}} —— 同类的方法，放在一起看更清楚
- {{Jref java.util.stream.DoubleStream#anyMatch}} —— 同类的方法，放在一起看更清楚
- [`DoubleStream`](../index.md) —— 这个类型的全部成员