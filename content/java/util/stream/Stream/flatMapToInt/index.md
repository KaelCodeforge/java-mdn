---
title: flatMapToInt()
compat: java.util.stream.Stream#flatMapToInt
---

# flatMapToInt()

```java
public abstract IntStream flatMapToInt(java.util.function.Function<? super T, ? extends java.util.stream.IntStream> mapper)
```

## 描述

`Stream` 的 **`flatMapToInt`** 对每个元素应用映射函数得到一条 `IntStream`，再把所有映射出的流的内容摊平成一条 `IntStream`。它是中间操作，惰性执行。

## 参数

<dl class="api-list">
<dt><code>mapper</code></dt>
<dd>非干扰、无状态的函数，对每个元素产生一条 <code>IntStream</code>。映射函数返回 <code>null</code> 时按空流处理；<code>mapper</code> 本身为 <code>null</code> 时会在求值过程中抛 <code>NullPointerException</code>。</dd>
</dl>

## 返回值

返回摊平后的新 `IntStream`。每条映射出的流在其内容被放入结果流之后会被关闭；结果流保留原流的遇到顺序与顺序/并行模式。

## 异常

| 情况 | 抛出的异常 |
|---|---|
| `mapper` 为 `null` | `NullPointerException` |

## 示例

**把字符串拆成多个 int**

<!-- doctest java/util/stream/Stream/StreamJob033.java#flatMapToInt-basic -->
```java
int[] ints = Stream.of("1,2", "3")
        .flatMapToInt(s -> Arrays.stream(s.split(",")).mapToInt(Integer::parseInt))
        .toArray();
System.out.println("flatMapToInt: " + Arrays.toString(ints));
// => flatMapToInt: [1, 2, 3]
```
<!-- /doctest -->

**映射结果为 null 时按空流处理**

<!-- doctest java/util/stream/Stream/StreamJob033.java#flatMapToInt-null-mapping -->
```java
int[] intsSkipped = Stream.of("2", "skip")
        .flatMapToInt(s -> s.equals("skip") ? null : IntStream.of(Integer.parseInt(s)))
        .toArray();
System.out.println("null 映射按空流处理: " + Arrays.toString(intsSkipped));
// => null 映射按空流处理: [2]
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.stream.Stream#flatMapToInt}}

## 参见

- {{Jref java.util.stream.Stream#flatMap}}：摊平成对象流 `Stream<R>`
- {{Jref java.util.stream.Stream#mapToInt}}：一对一的 `int` 映射
- {{Jref java.util.stream.Stream#flatMapToLong}}、{{Jref java.util.stream.Stream#flatMapToDouble}}：另外两种原始类型版本
- [`Stream`](../index.md)：这个类型的全部成员
