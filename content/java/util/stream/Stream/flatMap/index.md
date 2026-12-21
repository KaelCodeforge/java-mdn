---
title: flatMap()
compat: java.util.stream.Stream#flatMap
---

# flatMap()

```java
public abstract Stream<R> flatMap(java.util.function.Function<? super T, ? extends java.util.stream.Stream<? extends R>> mapper)
```

## 描述

`Stream` 的 **`flatMap`** 返回一条流，其中每个元素都被替换为：对当前流的每个元素应用所提供的映射函数后得到的映射流的内容。它把「一对多」的变换结果合并回单条流，是中间操作，惰性执行。

每条映射出的流在其内容被放入本流之后都会被关闭（`close()`）；如果映射出的流是 `null`，则改用空流。典型场景是把嵌套集合（订单里的订单项、每行拆成的单词）展开成单层流。

官方 `@apiNote` 给出的示例：

如果 `orders` 是采购订单流，每个订单包含一组订单项，那么下面的代码会生成一条包含所有订单中全部订单项的流：

```java
orders.flatMap(order -> order.getLineItems().stream())...
```

如果 `path` 是某个文件的路径，那么下面的代码会生成该文件中所有单词（`words`）组成的流：

```java
Stream<String> lines = Files.lines(path, StandardCharsets.UTF_8);
Stream<String> words = lines.flatMap(line -> Stream.of(line.split(" +")));
```

传给 `flatMap` 的 `mapper` 函数用简单的正则表达式把一行拆成单词数组，再由该数组创建单词流。

## 参数

<dl class="api-list">
<dt><code>&lt;R&gt;</code></dt>
<dd>新流的元素类型，即映射函数产生的流中的元素类型。</dd>
<dt><code>mapper</code></dt>
<dd>非干扰、无状态的函数，对每个元素产生一条包含新值的流。映射函数返回 <code>null</code> 时按空流处理；<code>mapper</code> 本身为 <code>null</code> 时会在求值过程中抛 <code>NullPointerException</code>。</dd>
</dl>

## 返回值

返回摊平后的新流 `Stream<R>`，包含对每个元素应用映射函数后所得各条映射流的内容。返回的是新流。

## 异常

| 情况 | 抛出的异常 |
|---|---|
| `mapper` 为 `null` | `NullPointerException` |

## 示例

**字符串拆成字符再摊平**

<!-- doctest java/util/stream/Stream/StreamJob033.java#flatMap-basic -->
```java
List<String> letters = Stream.of("ab", "cd")
        .flatMap(s -> Stream.of(s.split("")))
        .collect(Collectors.toList());
System.out.println("拆成单个字符: " + letters);
// => 拆成单个字符: [a, b, c, d]
```
<!-- /doctest -->

**摊平嵌套列表**

<!-- doctest java/util/stream/Stream/StreamJob033.java#flatMap-empty -->
```java
List<Integer> flattened = Stream.of(Arrays.asList(1, 2), Arrays.<Integer>asList(), Arrays.asList(3))
        .flatMap(List::stream)
        .collect(Collectors.toList());
System.out.println("摊平嵌套列表: " + flattened);
// => 摊平嵌套列表: [1, 2, 3]
```
<!-- /doctest -->

空的内层列表在摊平后自然不贡献任何元素。

**映射结果为 null 时按空流处理**

<!-- doctest java/util/stream/Stream/StreamJob033.java#flatMap-null-mapping -->
```java
List<String> nullSkipped = Stream.of("keep", "skip")
        .flatMap(s -> s.equals("skip") ? null : Stream.of(s, s + "!"))
        .collect(Collectors.toList());
System.out.println("映射结果为 null 时按空流处理: " + nullSkipped);
// => 映射结果为 null 时按空流处理: [keep, keep!]
```
<!-- /doctest -->

**按空格拆词：一对多变换**

<!-- doctest java/util/stream/Stream/StreamJob033.java#flatMap-nested -->
```java
List<String> words = Arrays.asList("hello world", "stream api");
List<String> split = words.stream()
        .flatMap(line -> Arrays.stream(line.split(" +")))
        .collect(Collectors.toList());
System.out.println("按空格拆词并摊平: " + split);
// => 按空格拆词并摊平: [hello, world, stream, api]
```
<!-- /doctest -->

每一行被拆成多个词，`flatMap` 把它们合并成单词流，效果等同于官方示例里的 `lines.flatMap(line -> Stream.of(line.split(" +")))`。

## 版本兼容性

{{Compat java.util.stream.Stream#flatMap}}

## 参见

- {{Jref java.util.stream.Stream#map}}：一对一映射，每个元素对应一个结果
- {{Jref java.util.stream.Stream#flatMapToInt}}、{{Jref java.util.stream.Stream#flatMapToLong}}、{{Jref java.util.stream.Stream#flatMapToDouble}}：摊平成原始类型流
- {{Jref java.util.stream.Stream#concat}}：直接首尾拼接两条流
- [`Stream`](../index.md)：这个类型的全部成员
