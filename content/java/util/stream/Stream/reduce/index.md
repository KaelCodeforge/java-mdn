---
title: reduce()
compat: java.util.stream.Stream#reduce
generated: true
---

# reduce()

把元素折叠成一个值：带种子的是累积，不带种子返回 Optional

`Stream` 的 `reduce` 是实例方法，接收 1 个参数，返回 `Optional<T>`，共 3 个重载。

```java
public abstract Optional<T> reduce(java.util.function.BinaryOperator<T> accumulator)
public abstract U reduce(U identity, java.util.function.BiFunction<U, ? super T, U> accumulator, java.util.function.BinaryOperator<U> combiner)
public abstract T reduce(T identity, java.util.function.BinaryOperator<T> accumulator)
```

## 参数

*参数名取自 JDK 源码；javadoc 没写每个参数的说明。*

<dl class="api-list">
<dt><code>accumulator</code></dt>
<dd>javadoc 里没有这个参数的说明。</dd>
<dt><code>identity</code></dt>
<dd>javadoc 里没有这个参数的说明。</dd>
<dt><code>combiner</code></dt>
<dd>javadoc 里没有这个参数的说明。</dd>
</dl>

## 返回值

返回 `Optional<T>`。javadoc 没单独写 `@return`，语义见上面的规范原文。

## 示例

<!-- 示例待补 -->

这个成员还没有手写示例；签名、参数与规范原文已经能查清事实，示例等写它的时候补。

## 版本兼容性

{{Compat java.util.stream.Stream#reduce-BinaryOperator, java.util.stream.Stream#reduce-T-BiFunctionU-superT-U-BinaryOperator, java.util.stream.Stream#reduce-T-BinaryOperator}}

## 参见

- {{Jref java.util.stream.Stream#allMatch}} —— 同类的方法，放在一起看更清楚
- {{Jref java.util.stream.Stream#anyMatch}} —— 同类的方法，放在一起看更清楚
- [`Stream`](../index.md) —— 这个类型的全部成员