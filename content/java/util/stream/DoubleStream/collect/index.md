---
title: collect()
compat: java.util.stream.DoubleStream#collect
---

# collect()

```java
public abstract R collect(java.util.function.Supplier<R> supplier, java.util.function.ObjDoubleConsumer<R> accumulator, java.util.function.BiConsumer<R, R> combiner)
```

## 描述

`collect` 对本流元素执行可变归约。可变归约的归约结果是一个可变结果容器（例如 `ArrayList`），元素通过更新容器的状态被并入，而不是每次替换结果对象。它等价于：`R result = supplier.get(); for (double element : 此流) accumulator.accept(result, element); return result;`。和 `reduce` 一样，`collect` 操作可以并行化而不需要额外的同步。它是终结操作。

类型参数 `R` 是结果容器的类型。若要收集成 `List`、`Set`、`Map` 等常见容器，用 `boxed()` 后接 `Collectors` 里的收集器通常更简洁。

## 参数

<dl class="api-list">
<dt><code>supplier</code></dt>
<dd>创建新的结果容器的函数。并行执行时这个函数可能被调用多次，每次都必须返回一个新的容器。</dd>
<dt><code>accumulator</code></dt>
<dd>满足结合律、无干扰、无状态、无副作用的函数，把单个元素并入结果容器。</dd>
<dt><code>combiner</code></dt>
<dd>满足结合律、无干扰、无状态的函数，把两个部分结果容器合并在一起，必须与累积函数兼容。</dd>
</dl>

## 返回值

返回归约结果 `R`，通常就是 `supplier` 创建并逐步累积元素的结果容器本身。空流时返回容器处于初始状态（仅由 `supplier` 创建）的结果。

## 示例

<!-- doctest java/util/stream/DoubleStream/DoubleStreamJob026.java#collect-basic -->
```java
Supplier<List<Double>> supplier = ArrayList::new;
ObjDoubleConsumer<List<Double>> accumulator = (list, d) -> list.add(d);
BiConsumer<List<Double>, List<Double>> combiner = (left, right) -> left.addAll(right);
List<Double> collected = DoubleStream.of(1.5, 2.5, 3.5).collect(supplier, accumulator, combiner);
System.out.println("顺序收集: " + collected);
// => 顺序收集: [1.5, 2.5, 3.5]
List<Double> parallelCollected = DoubleStream.of(1.0, 2.0, 3.0, 4.0).parallel().collect(supplier, accumulator, combiner);
System.out.println("并行收集: " + parallelCollected);
// => 并行收集: [1.0, 2.0, 3.0, 4.0]
List<Double> joined = new ArrayList<Double>();
combiner.accept(joined, Arrays.asList(1.5, 2.5));
System.out.println("手动合并: " + joined);
// => 手动合并: [1.5, 2.5]
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.stream.DoubleStream#collect}}

## 参见

- {{Jref java.util.stream.DoubleStream#reduce}}：不可变归约
- {{Jref java.util.stream.DoubleStream#boxed}}：装箱后配合 <code>Collectors</code> 使用
- {{Jref java.util.stream.DoubleStream#toArray}}：收集成 <code>double[]</code>
- [`DoubleStream`](../index.md) —— 这个类型的全部成员
