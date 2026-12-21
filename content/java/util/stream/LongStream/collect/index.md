---
title: collect()
compat: java.util.stream.LongStream#collect
---

# collect()

```java
public abstract R collect(java.util.function.Supplier<R> supplier, java.util.function.ObjLongConsumer<R> accumulator, java.util.function.BiConsumer<R, R> combiner)
```

## 描述

对流元素执行可变归约（mutable reduction）：用一个可变结果容器收集元素，并返回这个容器。

它等价于：先调用 `supplier.get()` 得到结果容器，再让每个元素执行 `accumulator.accept(result, element)` 把元素并入容器，最后返回该容器。与 `reduce(long, LongBinaryOperator)` 一样，`collect` 的写法可以在并行流中执行而无需额外同步。

## 参数

<dl class="api-list">
<dt><code>supplier</code></dt>
<dd>创建新结果容器的函数。并行执行时可能被调用多次，每次都必须返回一个全新的容器。</dd>
<dt><code>accumulator</code></dt>
<dd>把单个元素并入结果容器的函数，必须是可结合（associative）、非干扰、无状态的。</dd>
<dt><code>combiner</code></dt>
<dd>把两个结果容器合并成一个的函数，必须是可结合、非干扰、无状态的，并且与 accumulator 兼容。</dd>
</dl>

## 返回值

返回归约得到的结果容器 `R`，即 `supplier` 创建、经 `accumulator` 逐个累积、并行时经 `combiner` 合并后的那个对象。这是终结操作，执行后流被消费。

## 示例

<!-- doctest java/util/stream/LongStream/LongStreamExtrasTerminal.java#collect-basic -->
```java
ArrayList<Long> list = LongStream.of(3L, 1L, 2L).collect(
        ArrayList::new,
        (acc, v) -> acc.add(v),
        (left, right) -> left.addAll(right));
System.out.println("收集进 ArrayList：" + list);
// => 收集进 ArrayList：[3, 1, 2]
StringBuilder joined = LongStream.of(1L, 2L, 3L).collect(
        StringBuilder::new,
        (sb, v) -> sb.append(v).append(' '),
        StringBuilder::append);
System.out.println("拼成字符串：[" + joined.toString().trim() + "]");
// => 拼成字符串：[1 2 3]
System.out.println("收集后的 size：" + LongStream.rangeClosed(1L, 5L).collect(
        ArrayList::new,
        (acc, v) -> acc.add(v),
        (left, right) -> left.addAll(right)).size());
// => 收集后的 size：5
```
<!-- /doctest -->

三个参数分别对应 `ArrayList::new`、把元素 `add` 进容器的累加器、以及把右侧列表并入左侧的合并器；同理也可以用 `StringBuilder` 把数字拼成字符串。

## 版本兼容性

{{Compat java.util.stream.LongStream#collect}}

## 参见

- {{Jref java.util.stream.LongStream#reduce-long-LongBinaryOperator}}：不可变归约，用二元运算合并出单个值
- {{Jref java.util.stream.LongStream#boxed}}：装箱后用 `Collectors` 工具类收集
- {{Jref java.util.stream.LongStream#toArray}}：最简单的结果收集方式，直接得到数组
- {{Jref java.util.stream.Stream#collect}}：对象流版本的 `collect`
- [`LongStream`](../index.md) —— 这个类型的全部成员
