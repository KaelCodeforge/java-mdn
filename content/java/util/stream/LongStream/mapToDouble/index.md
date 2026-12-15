---
title: mapToDouble()
compat: java.util.stream.LongStream#mapToDouble
generated: true
---

# mapToDouble()

`LongStream` 的 `mapToDouble` 是实例方法，接收 1 个参数，返回 `DoubleStream`。

```java
public abstract DoubleStream mapToDouble(java.util.function.LongToDoubleFunction mapper)
```

## 参数

*参数名取自 JDK 源码；javadoc 没写每个参数的说明。*

<dl class="api-list">
<dt><code>mapper</code></dt>
<dd>javadoc 里没有这个参数的说明。</dd>
</dl>

## 返回值

返回 `DoubleStream`。javadoc 没单独写 `@return`，语义见上面的规范原文。

## 示例

<!-- 示例待补 -->

这个成员还没有手写示例；签名、参数与规范原文已经能查清事实，示例等写它的时候补。

## 版本兼容性

{{Compat java.util.stream.LongStream#mapToDouble}}

## 参见

- {{Jref java.util.stream.LongStream#allMatch}} —— 同类的方法，放在一起看更清楚
- {{Jref java.util.stream.LongStream#anyMatch}} —— 同类的方法，放在一起看更清楚
- [`LongStream`](../index.md) —— 这个类型的全部成员