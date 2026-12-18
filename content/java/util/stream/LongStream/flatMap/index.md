---
title: flatMap()
compat: java.util.stream.LongStream#flatMap
---

# flatMap()

```java
public abstract LongStream flatMap(java.util.function.LongFunction<? extends java.util.stream.LongStream> mapper)
```

## 描述

把每个元素映射成一个 `LongStream`，再把这些流的元素扁平化合并到结果流中。

每个映射出来的流在它的内容被放入本流之后会被关闭；如果 `mapper` 返回 `null`，则按空流处理。

这是中间操作（惰性执行），不消耗原流。

与 `map` 的一对一不同，`flatMap` 是一对多：每个输入元素可以展开成零个、一个或多个输出元素。

## 参数

<dl class="api-list">
<dt><code>mapper</code></dt>
<dd>非干扰、无状态的函数，对每个元素应用后产生一个新的 <code>LongStream</code>，其元素会被放进结果流；返回 <code>null</code> 等同于返回空流。</dd>
</dl>

## 返回值

返回新的 `LongStream`，由对每个元素应用 `mapper` 得到的各个流的内容按顺序拼接而成。

## 示例

<!-- doctest java/util/stream/LongStream/LongStreamExtrasTerminal.java#flatMap-basic -->
```java
System.out.println("展开每个数及其 10 倍：" + LongStream.rangeClosed(1L, 3L).flatMap(n -> LongStream.of(n, n * 10L)).boxed().collect(Collectors.toList()));
// => 展开每个数及其 10 倍：[1, 10, 2, 20, 3, 30]
System.out.println("map 是一对一：" + LongStream.of(1L, 2L).map(n -> n * 10L).boxed().collect(Collectors.toList()));
// => map 是一对一：[10, 20]
List<Long> withNull = LongStream.of(1L, 2L, 3L).flatMap(n -> n == 2L ? null : LongStream.of(n, -n)).boxed().collect(Collectors.toList());
System.out.println("映射出 null 当作空流：" + withNull);
// => 映射出 null 当作空流：[1, -1, 3, -3]
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.stream.LongStream#flatMap}}

## 参见

- {{Jref java.util.stream.LongStream#map}}：一对一变换
- {{Jref java.util.stream.LongStream#mapToObj}}：映射成对象流
- {{Jref java.util.stream.LongStream#filter}}：一对一筛选
- {{Jref java.util.stream.LongStream#concat}}：直接拼接两个已有流
- [`LongStream`](../index.md) —— 这个类型的全部成员
