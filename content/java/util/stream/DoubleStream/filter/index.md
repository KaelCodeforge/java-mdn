---
title: filter()
compat: java.util.stream.DoubleStream#filter
---

# filter()

```java
public abstract DoubleStream filter(java.util.function.DoublePredicate predicate)
```

## 描述

`filter` 返回由本流中匹配给定谓词的元素组成的流。这是一个中间操作。

## 参数

<dl class="api-list">
<dt><code>predicate</code></dt>
<dd>无干扰、无状态的谓词（<code>DoublePredicate</code>），对每个元素求值以决定它是否应被包含。</dd>
</dl>

## 返回值

返回一个新的 `DoubleStream`，只包含使 `predicate` 返回 `true` 的元素，保持原有顺序。所有元素都被过滤掉时返回空流；原流不会被修改。

## 示例

<!-- doctest java/util/stream/DoubleStream/DoubleStreamJob026.java#filter-basic -->
```java
System.out.println("保留大于 2 的: " + Arrays.toString(DoubleStream.of(1.5, 2.5, -3.5, 4.0).filter(x -> x > 2).toArray()));
// => 保留大于 2 的: [2.5, 4.0]
System.out.println("过滤掉 NaN: " + Arrays.toString(DoubleStream.of(1.5, Double.NaN, 2.5).filter(x -> !Double.isNaN(x)).toArray()));
// => 过滤掉 NaN: [1.5, 2.5]
System.out.println("全部过滤掉长度: " + DoubleStream.of(1.0, 2.0).filter(x -> x > 5).toArray().length);
// => 全部过滤掉长度: 0
System.out.println("空流: " + Arrays.toString(DoubleStream.empty().filter(x -> true).toArray()));
// => 空流: []
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.stream.DoubleStream#filter}}

## 参见

- {{Jref java.util.stream.DoubleStream#map}}：对每个元素做变换
- {{Jref java.util.stream.DoubleStream#distinct}}：去除重复元素
- {{Jref java.util.stream.DoubleStream#findFirst}}：取出第一个满足条件的元素
- [`DoubleStream`](../index.md) —— 这个类型的全部成员
