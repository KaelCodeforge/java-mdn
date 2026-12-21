---
title: flatMap()
compat: java.util.stream.DoubleStream#flatMap
---

# flatMap()

```java
public abstract DoubleStream flatMap(java.util.function.DoubleFunction<? extends java.util.stream.DoubleStream> mapper)
```

## 描述

`flatMap` 返回一个流，其内容是用给定映射函数对每个元素求值，并把每个元素替换成所得映射流的内容。每个映射流在其内容被放入结果流之后会被关闭；如果映射函数对某个元素返回 `null`，则用空流代替。这是一个中间操作。

它适合把「一个元素变成零个或多个元素」的变换串接起来；如果是一对一映射，用 `map` 即可。

## 参数

<dl class="api-list">
<dt><code>mapper</code></dt>
<dd>无干扰、无状态的函数（<code>DoubleFunction&lt;? extends DoubleStream&gt;</code>），对每个元素产生一个由新值组成的 <code>DoubleStream</code>。</dd>
</dl>

## 返回值

返回一个新的 `DoubleStream`，包含把每个元素展开后得到的全部值，按原元素顺序依次拼接。映射结果为空流或 `null` 的元素不会贡献任何元素。

## 示例

<!-- doctest java/util/stream/DoubleStream/DoubleStreamJob026.java#flatMap-basic -->
```java
System.out.println("展开: " + Arrays.toString(DoubleStream.of(1.0, 2.0, 3.0).flatMap(x -> DoubleStream.of(x, -x)).toArray()));
// => 展开: [1.0, -1.0, 2.0, -2.0, 3.0, -3.0]
System.out.println("返回 null 当作空流: " + Arrays.toString(DoubleStream.of(1.0, 2.0, 3.0).flatMap(x -> x == 2.0 ? null : DoubleStream.of(x * 10)).toArray()));
// => 返回 null 当作空流: [10.0, 30.0]
System.out.println("映射为空流: " + Arrays.toString(DoubleStream.of(1.0, 2.0).flatMap(x -> DoubleStream.empty()).toArray()));
// => 映射为空流: []
System.out.println("空流: " + Arrays.toString(DoubleStream.empty().flatMap(x -> DoubleStream.of(x, x)).toArray()));
// => 空流: []
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.stream.DoubleStream#flatMap}}

## 参见

- {{Jref java.util.stream.DoubleStream#map}}：一对一映射
- {{Jref java.util.stream.DoubleStream#concat}}：拼接两个流
- {{Jref java.util.stream.Stream#flatMap}}：引用类型流的对应方法
- [`DoubleStream`](../index.md) —— 这个类型的全部成员
