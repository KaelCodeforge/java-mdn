---
title: flatMapToDouble()
compat: java.util.stream.Stream#flatMapToDouble
---

# flatMapToDouble()

```java
public abstract DoubleStream flatMapToDouble(java.util.function.Function<? super T, ? extends java.util.stream.DoubleStream> mapper)
```

## 描述

`Stream` 的 **`flatMapToDouble`** 对每个元素应用映射函数得到一条 `DoubleStream`，再把所有映射出的流的内容摊平成一条 `DoubleStream`。它是中间操作，惰性执行。

## 参数

<dl class="api-list">
<dt><code>mapper</code></dt>
<dd>非干扰、无状态的函数，对每个元素产生一条 <code>DoubleStream</code>。映射函数返回 <code>null</code> 时按空流处理；<code>mapper</code> 本身为 <code>null</code> 时会在求值过程中抛 <code>NullPointerException</code>。</dd>
</dl>

## 返回值

返回摊平后的新 `DoubleStream`。每条映射出的流在其内容被放入结果流之后会被关闭；结果流保留原流的遇到顺序与顺序/并行模式。

## 异常

| 情况 | 抛出的异常 |
|---|---|
| `mapper` 为 `null` | `NullPointerException` |

## 示例

**把字符串拆成多个 double**

<!-- doctest java/util/stream/Stream/StreamJob033.java#flatMapToDouble-basic -->
```java
double[] doubles = Stream.of("1.5,2.5", "3.0")
        .flatMapToDouble(s -> Arrays.stream(s.split(",")).mapToDouble(Double::parseDouble))
        .toArray();
System.out.println("flatMapToDouble: " + Arrays.toString(doubles));
// => flatMapToDouble: [1.5, 2.5, 3.0]
```
<!-- /doctest -->

**映射结果为 null 时按空流处理**

<!-- doctest java/util/stream/Stream/StreamJob033.java#flatMapToDouble-null-mapping -->
```java
double[] skipped = Stream.of("1.5", "skip")
        .flatMapToDouble(s -> s.equals("skip") ? null : DoubleStream.of(Double.parseDouble(s)))
        .toArray();
System.out.println("null 映射按空流处理: " + Arrays.toString(skipped));
// => null 映射按空流处理: [1.5]
```
<!-- /doctest -->

**空流映射后仍为空**

<!-- doctest java/util/stream/Stream/StreamJob033.java#flatMapToDouble-empty -->
```java
double[] empty = Stream.<String>empty().flatMapToDouble(s -> DoubleStream.of(1.0)).toArray();
System.out.println("空流 flatMapToDouble: " + Arrays.toString(empty));
// => 空流 flatMapToDouble: []
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.stream.Stream#flatMapToDouble}}

## 参见

- {{Jref java.util.stream.Stream#flatMap}}：摊平成对象流 `Stream<R>`
- {{Jref java.util.stream.Stream#mapToDouble}}：一对一的 `double` 映射
- {{Jref java.util.stream.Stream#flatMapToInt}}、{{Jref java.util.stream.Stream#flatMapToLong}}：另外两种原始类型版本
- [`Stream`](../index.md)：这个类型的全部成员
