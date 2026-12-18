---
title: mapToDouble()
compat: java.util.stream.LongStream#mapToDouble
---

# mapToDouble()

```java
public abstract DoubleStream mapToDouble(java.util.function.LongToDoubleFunction mapper)
```

## 描述

`mapToDouble` 返回一个 `DoubleStream`，其元素是把给定函数 `mapper` 应用到当前流每个 `long` 元素后的结果。这是一个中间操作。

## 参数

<dl class="api-list">
<dt><code>mapper</code></dt>
<dd>无干扰、无状态的函数（<code>LongToDoubleFunction</code>），接收一个 <code>long</code> 元素并返回映射后的 <code>double</code> 值。</dd>
</dl>

## 返回值

返回一个新的 `DoubleStream`，元素个数和顺序与原流一致。原流不会被修改。

## 示例

<!-- doctest java/util/stream/LongStream/LongStreamJob026.java#mapToDouble-basic -->
```java
System.out.println("除以 2: " + Arrays.toString(LongStream.of(1, 2, 3).mapToDouble(x -> x / 2.0).toArray()));
// => 除以 2: [0.5, 1.0, 1.5]
System.out.println("空流: " + Arrays.toString(LongStream.empty().mapToDouble(x -> x).toArray()));
// => 空流: []
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.stream.LongStream#mapToDouble}}

## 参见

- {{Jref java.util.stream.LongStream#map}}：保持 <code>long</code> 类型的映射
- {{Jref java.util.stream.DoubleStream#map}}：继续在 <code>double</code> 流上映射
- {{Jref java.util.stream.LongStream#asDoubleStream}}：不做映射，直接把每个元素拓宽成 <code>double</code>
- [`LongStream`](../index.md) —— 这个类型的全部成员
