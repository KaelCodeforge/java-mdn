---
title: collect()
compat: java.util.stream.Stream#collect
generated: true
---

# collect()

把元素收成一个结果，传 Collector 或者三件套

`Stream` 的 `collect` 是实例方法，接收 1 个参数，返回 `R`，共 2 个重载。

```java
public abstract R collect(java.util.stream.Collector<? super T, A, R> collector)
public abstract R collect(java.util.function.Supplier<R> supplier, java.util.function.BiConsumer<R, ? super T> accumulator, java.util.function.BiConsumer<R, R> combiner)
```

## 参数

*参数名取自 JDK 源码；javadoc 没写每个参数的说明。*

<dl class="api-list">
<dt><code>collector</code></dt>
<dd>javadoc 里没有这个参数的说明。</dd>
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

{{Compat java.util.stream.Stream#collect-CollectorsuperT-T-R, java.util.stream.Stream#collect-Supplier-BiConsumerR-superT-BiConsumerR-R}}

## 参见

- {{Jref java.util.stream.Stream#allMatch}} —— 同类的方法，放在一起看更清楚
- {{Jref java.util.stream.Stream#anyMatch}} —— 同类的方法，放在一起看更清楚
- [`Stream`](../index.md) —— 这个类型的全部成员