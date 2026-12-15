---
title: reduce()
compat: java.util.stream.LongStream#reduce
generated: true
---

# reduce()

`LongStream` 的 `reduce` 是实例方法，接收 1 个参数，返回 `OptionalLong`，共 2 个重载。

```java
public abstract OptionalLong reduce(java.util.function.LongBinaryOperator op)
public abstract long reduce(long identity, java.util.function.LongBinaryOperator op)
```

## 参数

*参数名取自 JDK 源码；javadoc 没写每个参数的说明。*

<dl class="api-list">
<dt><code>op</code></dt>
<dd>javadoc 里没有这个参数的说明。</dd>
<dt><code>identity</code></dt>
<dd>javadoc 里没有这个参数的说明。</dd>
</dl>

## 返回值

返回 `OptionalLong`。javadoc 没单独写 `@return`，语义见上面的规范原文。

## 示例

<!-- 示例待补 -->

这个成员还没有手写示例；签名、参数与规范原文已经能查清事实，示例等写它的时候补。

## 版本兼容性

{{Compat java.util.stream.LongStream#reduce-LongBinaryOperator, java.util.stream.LongStream#reduce-long-LongBinaryOperator}}

## 参见

- {{Jref java.util.stream.LongStream#allMatch}} —— 同类的方法，放在一起看更清楚
- {{Jref java.util.stream.LongStream#anyMatch}} —— 同类的方法，放在一起看更清楚
- [`LongStream`](../index.md) —— 这个类型的全部成员