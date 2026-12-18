---
title: flatMapToLong()
compat: java.util.stream.Stream#flatMapToLong
---

# flatMapToLong()

```java
public abstract LongStream flatMapToLong(java.util.function.Function<? super T, ? extends java.util.stream.LongStream> mapper)
```

## 描述

`Stream` 的 **`flatMapToLong`** 对每个元素应用映射函数得到一条 `LongStream`，再把所有映射出的流的内容摊平成一条 `LongStream`。它是中间操作，惰性执行。

## 参数

<dl class="api-list">
<dt><code>mapper</code></dt>
<dd>非干扰、无状态的函数，对每个元素产生一条 <code>LongStream</code>。映射函数返回 <code>null</code> 时按空流处理；<code>mapper</code> 本身为 <code>null</code> 时会在求值过程中抛 <code>NullPointerException</code>。</dd>
</dl>

## 返回值

返回摊平后的新 `LongStream`。每条映射出的流在其内容被放入结果流之后会被关闭；结果流保留原流的遇到顺序与顺序/并行模式。

## 异常

| 情况 | 抛出的异常 |
|---|---|
| `mapper` 为 `null` | `NullPointerException` |

## 示例

**把字符串拆成多个 long**

<!-- doctest java/util/stream/Stream/StreamJob033.java#flatMapToLong-basic -->
```java
long[] longs = Stream.of("10,20", "30")
        .flatMapToLong(s -> Arrays.stream(s.split(",")).mapToLong(Long::parseLong))
        .toArray();
System.out.println("flatMapToLong: " + Arrays.toString(longs));
// => flatMapToLong: [10, 20, 30]
```
<!-- /doctest -->

**映射结果为 null 时按空流处理**

<!-- doctest java/util/stream/Stream/StreamJob033.java#flatMapToLong-null-mapping -->
```java
long[] longsSkipped = Stream.of("7", "skip")
        .flatMapToLong(s -> s.equals("skip") ? null : LongStream.of(Long.parseLong(s)))
        .toArray();
System.out.println("null 映射按空流处理: " + Arrays.toString(longsSkipped));
// => null 映射按空流处理: [7]
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.stream.Stream#flatMapToLong}}

## 参见

- {{Jref java.util.stream.Stream#flatMap}}：摊平成对象流 `Stream<R>`
- {{Jref java.util.stream.Stream#mapToLong}}：一对一的 `long` 映射
- {{Jref java.util.stream.Stream#flatMapToInt}}、{{Jref java.util.stream.Stream#flatMapToDouble}}：另外两种原始类型版本
- [`Stream`](../index.md)：这个类型的全部成员
