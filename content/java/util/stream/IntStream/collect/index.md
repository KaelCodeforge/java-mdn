---
title: collect()
compat: java.util.stream.IntStream#collect
---

# collect()

```java
public abstract R collect(java.util.function.Supplier<R> supplier, java.util.function.ObjIntConsumer<R> accumulator, java.util.function.BiConsumer<R, R> combiner)
```

## 描述

`IntStream` 的 **`collect`** 对流元素执行**可变归约**（mutable reduction）：结果是一个可变的结果容器（例如 `ArrayList`、`StringBuilder`），元素通过更新容器的状态并入，而不是替换结果。它是终端操作。

类型参数 `R` 是结果容器的类型。它的语义等价于：

```java
// collect 的等价伪代码
R result = supplier.get();
for (int element : this stream)
    accumulator.accept(result, element);
return result;
```

和 `reduce(int, IntBinaryOperator)` 一样，`collect` 操作可以并行化而不需要额外的同步，只要传入的三个函数遵守各自的约定。

## 参数

<dl class="api-list">
<dt><code>supplier</code></dt>
<dd>创建新结果容器的函数（<code>Supplier&lt;R&gt;</code>）。并行执行时它可能被调用多次，每次都必须返回一个全新的空容器。</dd>
<dt><code>accumulator</code></dt>
<dd>把单个元素并入结果容器的函数（<code>ObjIntConsumer&lt;R&gt;</code>），要求满足结合律、非干扰、无状态。</dd>
<dt><code>combiner</code></dt>
<dd>把两个结果容器合并成一个的函数（<code>BiConsumer&lt;R, R&gt;</code>），要求满足结合律、非干扰、无状态，并且必须与 <code>accumulator</code> 兼容。</dd>
</dl>

## 返回值

返回归约得到的结果容器，类型为泛型参数 `R`：就是由 `supplier` 创建、经 `accumulator` 累积（并行时经 `combiner` 合并）的那个容器对象本身。流为空时返回 `supplier` 创建的空容器（`supplier` 仍然会被调用一次）。

## 示例

**收集到 ArrayList**

<!-- doctest java/util/stream/IntStream/IntStreamJob023.java#collect-list -->
```java
ArrayList<Integer> collected = IntStream.of(3, 1, 2).collect(
        ArrayList::new,
        (acc, value) -> acc.add(value),
        ArrayList::addAll);
System.out.println("collect 到 ArrayList: " + collected);
// => collect 到 ArrayList: [3, 1, 2]
```
<!-- /doctest -->

**收集到 StringBuilder**

<!-- doctest java/util/stream/IntStream/IntStreamJob023.java#collect-stringbuilder -->
```java
StringBuilder joined = IntStream.of(1, 2, 3).collect(
        StringBuilder::new,
        (sb, value) -> sb.append(value).append('-'),
        StringBuilder::append);
System.out.println("collect 到 StringBuilder: " + joined);
// => collect 到 StringBuilder: 1-2-3-
```
<!-- /doctest -->

**空流也返回 supplier 创建的容器**

<!-- doctest java/util/stream/IntStream/IntStreamJob023.java#collect-empty -->
```java
List<Integer> emptyCollected = IntStream.empty().collect(
        ArrayList::new,
        (list, value) -> list.add(value),
        ArrayList::addAll);
System.out.println("empty collect: " + emptyCollected);
// => empty collect: []
```
<!-- /doctest -->

**并行流上的 collect**

<!-- doctest java/util/stream/IntStream/IntStreamJob023.java#collect-parallel -->
```java
List<Integer> parallelCollected = IntStream.of(1, 2, 3, 4).parallel().collect(
        ArrayList::new,
        (list, value) -> list.add(value),
        ArrayList::addAll);
System.out.println("parallel collect: " + parallelCollected);
// => parallel collect: [1, 2, 3, 4]
```
<!-- /doctest -->

并行执行时，`supplier` 为每个分段创建独立容器，`accumulator` 往各自容器里加元素，最后由 `combiner` 把容器合并；有序流的结果仍然保持遇到顺序。

## 版本兼容性

{{Compat java.util.stream.IntStream#collect}}

## 参见

- {{Jref java.util.stream.IntStream#reduce}}：不可变归约，用二元运算把元素合成一个值
- {{Jref java.util.stream.IntStream#boxed}}：装箱为 `Stream<Integer>` 后可以用 `Collectors` 的各种收集器
- {{Jref java.util.stream.IntStream#toArray}}：把元素收集到数组
- {{Jref java.util.stream.IntStream#forEach}}：只对每个元素执行动作、不收集结果
- [`IntStream`](../index.md)：这个类型的全部成员
