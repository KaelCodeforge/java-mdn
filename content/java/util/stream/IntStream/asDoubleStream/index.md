---
title: asDoubleStream()
compat: java.util.stream.IntStream#asDoubleStream
---

# asDoubleStream()

```java
public abstract DoubleStream asDoubleStream()
```

## 描述

`IntStream` 的 **`asDoubleStream`** 返回一个 `DoubleStream`，其元素是当前流中的每个 `int` 转换为 `double` 后的结果。这是中间操作，延迟执行。

## 返回值

返回一个**新的** `DoubleStream`，每个元素按拓宽原始类型转换由 `int` 变为 `double`（`int` 的取值范围完全能由 `double` 精确表示，不损失精度）。原流不会被修改，调用本方法本身不会开始消费元素；空流得到空的 `DoubleStream`。

## 示例

**转换元素类型**

<!-- doctest java/util/stream/IntStream/IntStreamJob023.java#asDoubleStream-basic -->
```java
double[] doubles = IntStream.of(-1, 0, 3).asDoubleStream().toArray();
System.out.println("asDoubleStream: " + Arrays.toString(doubles));
// => asDoubleStream: [-1.0, 0.0, 3.0]
```
<!-- /doctest -->

`int` 值到 `double` 的转换会带上 `.0` 这样的小数部分，包括 `0` 变成 `0.0`。

**转换为 double 后求和**

<!-- doctest java/util/stream/IntStream/IntStreamJob023.java#asDoubleStream-sum -->
```java
double doubleSum = IntStream.rangeClosed(1, 4).asDoubleStream().sum();
System.out.println("asDoubleStream().sum(): " + doubleSum);
// => asDoubleStream().sum(): 10.0
```
<!-- /doctest -->

返回的 `DoubleStream` 提供 `double` 专用的终端操作，例如这里的 `sum()` 返回 `double`。

**空流的转换**

<!-- doctest java/util/stream/IntStream/IntStreamJob023.java#asDoubleStream-empty -->
```java
System.out.println("empty: " + Arrays.toString(IntStream.empty().asDoubleStream().toArray()));
// => empty: []
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.stream.IntStream#asDoubleStream}}

## 参见

- {{Jref java.util.stream.IntStream#asLongStream}}：转换为 `LongStream`
- {{Jref java.util.stream.IntStream#boxed}}：装箱为 `Stream<Integer>`
- {{Jref java.util.stream.IntStream#mapToDouble}}：把每个元素映射为新的 `double`
- [`IntStream`](../index.md)：这个类型的全部成员
