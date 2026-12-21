---
title: mapToInt()
compat: java.util.stream.Stream#mapToInt
---

# mapToInt()

```java
public abstract IntStream mapToInt(java.util.function.ToIntFunction<? super T> mapper)
```

## 描述

`Stream` 的 **`mapToInt`** 把每个元素经给定函数映射成一个 `int`，得到一条 `IntStream`。后面可以直接调用 `IntStream` 的 `sum`、`average`、`max` 等聚合方法，全程不产生装箱开销。

这是**中间操作**：调用时并不会执行 `mapper`，等终结操作触发时元素才逐个转换；它返回新的流，原流保持不变。

需要其他原始类型时见 {{Jref java.util.stream.Stream#mapToDouble}}、{{Jref java.util.stream.Stream#mapToLong}}；保留为对象流见 {{Jref java.util.stream.Stream#map}}。

## 参数

<dl class="api-list">
<dt><code>mapper</code></dt>
<dd>对每个元素应用、产生 <code>int</code> 结果的函数（<code>ToIntFunction&lt;? super T&gt;</code>）。应为非干扰、无状态的函数，常见写法是方法引用如 <code>String::length</code>。</dd>
</dl>

## 返回值

返回一条新的 `IntStream`，按原流顺序包含每个元素映射后的 `int` 结果。原流未被消费或修改；结果流是延迟执行的。原流为空时得到空的 `IntStream`。

## 示例

<!-- doctest java/util/stream/Stream/StreamJob034.java#mapToInt-basic -->
```java
IntStream lengths = Stream.of("apple", "kiwi", "banana").mapToInt(String::length);
System.out.println("toArray -> " + Arrays.toString(lengths.toArray()));
// => toArray -> [5, 4, 6]
System.out.println("sum     -> " + Stream.of("apple", "kiwi", "banana").mapToInt(String::length).sum());
// => sum     -> 15
System.out.println("max     -> " + Stream.of("apple", "kiwi", "banana").mapToInt(String::length).max().getAsInt());
// => max     -> 6
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.stream.Stream#mapToInt}}

## 参见

- {{Jref java.util.stream.Stream#mapToDouble}}：映射成 `double` 流
- {{Jref java.util.stream.Stream#mapToLong}}：映射成 `long` 流
- {{Jref java.util.stream.Stream#map}}：映射成任意对象流
- [`IntStream`](../../IntStream/)：`int` 原始类型流
- [`Stream`](../index.md)：这个类型的全部成员
