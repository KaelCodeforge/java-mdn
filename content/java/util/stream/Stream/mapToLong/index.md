---
title: mapToLong()
compat: java.util.stream.Stream#mapToLong
generated: true
---

# mapToLong()

映射成 long 流，省掉装箱

`Stream` 的 `mapToLong` 是实例方法，接收 1 个参数，返回 `LongStream`。

```java
public abstract LongStream mapToLong(java.util.function.ToLongFunction<? super T> mapper)
```

## 参数

*参数名取自 JDK 源码；javadoc 没写每个参数的说明。*

<dl class="api-list">
<dt><code>mapper</code></dt>
<dd>javadoc 里没有这个参数的说明。</dd>
</dl>

## 返回值

返回 `LongStream`。javadoc 没单独写 `@return`，语义见上面的规范原文。

## 示例

<!-- 示例待补 -->

这个成员还没有手写示例；签名、参数与规范原文已经能查清事实，示例等写它的时候补。

## 版本兼容性

{{Compat java.util.stream.Stream#mapToLong}}

## 参见

- {{Jref java.util.stream.Stream#allMatch}} —— 同类的方法，放在一起看更清楚
- {{Jref java.util.stream.Stream#anyMatch}} —— 同类的方法，放在一起看更清楚
- [`Stream`](../index.md) —— 这个类型的全部成员