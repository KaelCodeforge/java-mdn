---
title: map()
compat: java.util.stream.IntStream#map
---

# map()

`IntStream` 的 **`map(IntUnaryOperator)`** 把每个 `int` 元素经给定函数映射成另一个 `int`，返回结果流。它是**无状态的中间操作**：一个元素进、一个元素出，元素个数不变。

```java
public abstract IntStream map(java.util.function.IntUnaryOperator mapper)
```

## 参数

<dl class="api-list">
<dt><code>mapper</code></dt>
<dd>应用到每个元素上的函数（<code>IntUnaryOperator</code>，<code>int -&gt; int</code>）。它应当是无状态、不干扰的：不要修改流所依赖的数据源。</dd>
</dl>

## 返回值

返回应用 `mapper` 之后的新 `IntStream`。它是延迟执行的中间操作，调用时不计算任何元素，链路里允许出现多次 `map`。

## 说明

`map` 的输出仍是 `int` 流；要转换成别的元素类型，用 `mapToLong`、`mapToDouble` 或 `mapToObj`。

## 示例

<!-- doctest java/util/stream/IntStream/IntStreamJob24.java#map-basic -->
```java
System.out.println("平方: " + Arrays.toString(IntStream.of(1, 2, 3, 4).map(x -> x * x).toArray()));
// => 平方: [1, 4, 9, 16]
System.out.println("取绝对值: " + Arrays.toString(IntStream.of(-2, 3, -5).map(Math::abs).toArray()));
// => 取绝对值: [2, 3, 5]
System.out.println("空流: " + Arrays.toString(IntStream.empty().map(x -> x + 1).toArray()));
// => 空流: []
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.stream.IntStream#map}}

## 参见

- {{Jref java.util.stream.IntStream#mapToObj}}：映射成对象流
- {{Jref java.util.stream.IntStream#mapToLong}}：映射成 `LongStream`
- {{Jref java.util.stream.IntStream#mapToDouble}}：映射成 `DoubleStream`
- {{Jref java.util.stream.IntStream#flatMap}}：一对多映射
- [`IntStream`](../index.md)：这个类型的全部成员
