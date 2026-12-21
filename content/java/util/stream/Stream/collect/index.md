---
title: collect()
compat: java.util.stream.Stream#collect
---

# collect()

```java
public abstract R collect(java.util.stream.Collector<? super T, A, R> collector)
public abstract R collect(java.util.function.Supplier<R> supplier, java.util.function.BiConsumer<R, ? super T> accumulator, java.util.function.BiConsumer<R, R> combiner)
```

## 描述

`Stream` 的 **`collect`** 对流元素执行**可变归约**（mutable reduction）：结果是一个可变的结果容器（例如 `ArrayList`、`StringBuilder`），元素通过更新容器的状态并入，而不是替换整个结果。它是终端操作，有两个重载：传入现成的 `Collector`，或直接传入三件套（容器工厂、累加器、合并器）。

三参数重载的语义等价于：

```java
R result = supplier.get();
for (T element : this stream)
    accumulator.accept(result, element);
return result;
```

- `collect(Collector)` 重载在并行且收集器是 `CONCURRENT`、同时流无序或收集器无序时，会执行并发归约，可能只有一个结果容器。
- 即使并行执行时使用了非线程安全的容器（如 `ArrayList`），实现也会维护隔离并合并中间结果，调用方不需要额外同步。

## 参数

<dl class="api-list">
<dt><code>collector</code></dt>
<dd>描述归约方式的 <code>Collector</code>，封装了容器创建、元素并入和容器合并等函数；<code>Collectors</code> 提供了大量现成的收集器。</dd>
<dt><code>supplier</code></dt>
<dd>创建新结果容器的函数。并行执行时可能被调用多次，每次都必须返回一个全新的空容器。</dd>
<dt><code>accumulator</code></dt>
<dd>把单个元素并入结果容器的函数，要求满足结合律、非干扰、无状态。</dd>
<dt><code>combiner</code></dt>
<dd>把两个结果容器合并成一个的函数，要求满足结合律、非干扰、无状态，并且必须与 <code>accumulator</code> 兼容。</dd>
</dl>

## 返回值

返回归约得到的结果容器，类型为 `R`：就是由 `supplier` 创建、经 `accumulator` 累积（并行时经 `combiner` 合并）的那个容器对象本身。

- 三参数重载在流为空时返回 `supplier` 创建的空容器。

## 示例

**用 Collectors 收集成 List 与字符串**

<!-- doctest java/util/stream/Stream/StreamJob033.java#collect-collector-list -->
```java
List<String> list = Stream.of("b", "a", "c").collect(Collectors.toList());
System.out.println("Collectors.toList(): " + list);
// => Collectors.toList(): [b, a, c]
```
<!-- /doctest -->

<!-- doctest java/util/stream/Stream/StreamJob033.java#collect-collector-join -->
```java
String joined = Stream.of("a", "b", "c").collect(Collectors.joining("-"));
System.out.println("Collectors.joining(\"-\"): " + joined);
// => Collectors.joining("-"): a-b-c
```
<!-- /doctest -->

**用 Collectors 分组**

<!-- doctest java/util/stream/Stream/StreamJob033.java#collect-collector-grouping -->
```java
java.util.Map<Integer, List<String>> byLength = Stream.of("cat", "dog", "bird", "cow")
        .collect(Collectors.groupingBy(String::length));
System.out.println("长度为 3 的词: " + byLength.get(3));
// => 长度为 3 的词: [cat, dog, cow]
System.out.println("长度为 4 的词: " + byLength.get(4));
// => 长度为 4 的词: [bird]
```
<!-- /doctest -->

**三参数重载收集到 ArrayList 与 StringBuilder**

<!-- doctest java/util/stream/Stream/StreamJob033.java#collect-three-list -->
```java
List<String> collected = Stream.of("a", "b", "c").collect(
        ArrayList::new,
        (acc, element) -> acc.add(element),
        ArrayList::addAll);
System.out.println("三参数 collect 到 ArrayList: " + collected);
// => 三参数 collect 到 ArrayList: [a, b, c]
```
<!-- /doctest -->

<!-- doctest java/util/stream/Stream/StreamJob033.java#collect-three-stringbuilder -->
```java
StringBuilder sb = Stream.of("a", "b", "c").collect(
        StringBuilder::new,
        StringBuilder::append,
        StringBuilder::append);
System.out.println("三参数 collect 到 StringBuilder: " + sb);
// => 三参数 collect 到 StringBuilder: abc
```
<!-- /doctest -->

**空流仍返回空容器**

<!-- doctest java/util/stream/Stream/StreamJob033.java#collect-three-empty -->
```java
List<String> emptyCollected = Stream.<String>empty().collect(
        ArrayList::new,
        (acc, element) -> acc.add(element),
        ArrayList::addAll);
System.out.println("空流 collect: " + emptyCollected);
// => 空流 collect: []
```
<!-- /doctest -->

**并行流上的三参数 collect**

<!-- doctest java/util/stream/Stream/StreamJob033.java#collect-three-parallel -->
```java
List<Integer> parallelCollected = Stream.of(1, 2, 3, 4).parallel().collect(
        ArrayList::new,
        List::add,
        List::addAll);
System.out.println("并行 collect: " + parallelCollected);
// => 并行 collect: [1, 2, 3, 4]
```
<!-- /doctest -->

并行执行时，`supplier` 为每个分段创建独立容器，`accumulator` 往各自容器里加元素，最后由 `combiner` 把容器合并；有序流的结果仍然保持遇到顺序。

## 版本兼容性

{{Compat java.util.stream.Stream#collect-CollectorsuperT-T-R, java.util.stream.Stream#collect-Supplier-BiConsumerR-superT-BiConsumerR-R}}

## 参见

- {{Jref java.util.stream.Collectors}}：现成的收集器
- {{Jref java.util.stream.Stream#reduce}}：不可变归约，用运算把元素合成一个值
- {{Jref java.util.stream.Stream#forEach}}：只对每个元素执行动作，不收集结果
- {{Jref java.util.stream.Stream#toArray}}：把元素收集成数组
- [`Stream`](../index.md)：这个类型的全部成员
