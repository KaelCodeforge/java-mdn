---
title: supplier()
compat: java.util.stream.Collector#supplier
---

# supplier()

```java
public abstract Supplier<A> supplier()
```

## 描述

返回一个函数：调用它时创建并返回一个新的可变结果容器。

串行归约只会调用一次 `supplier().get()` 取得容器，随后反复用 `accumulator()` 往里放元素；并行归约会为每个分片各调用一次，因此每次 `get()` 返回新容器（互不共享）是 `Collector` 契约的一部分。

## 返回值

返回 `Supplier<A>`，其 `get()` 每次调用都应当产出一个**新的、可变的**结果容器，用来装累加的元素。类型 `A` 是收集器的中间累加类型，对调用方常常是隐藏的实现细节。

## 示例

<!-- doctest java/util/stream/Collector/CollectorJob081.java#supplier-basic -->
```java
Collector<String, StringBuilder, String> supplierJoiner = makeJoiner();
Supplier<StringBuilder> supplier = supplierJoiner.supplier();
StringBuilder supplierContainer = supplier.get();
System.out.println("新容器内容 -> [" + supplierContainer + "]");
// => 新容器内容 -> []
System.out.println("每次 get() 都是新容器 -> " + (supplier.get() != supplier.get()));
// => 每次 get() 都是新容器 -> true
List<String> collected = Stream.of("a", "b").collect(Collectors.toCollection(ArrayList::new));
System.out.println("toCollection 的容器 -> " + collected.getClass().getSimpleName() + " " + collected);
// => toCollection 的容器 -> ArrayList [a, b]
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.stream.Collector#supplier}}

## 参见

- {{Jref java.util.stream.Collector#accumulator}} —— 往这个容器里并入元素
- {{Jref java.util.stream.Collector#combiner}} —— 合并两个这样的容器
- [`Collector`](../index.md) —— 这个接口的全部成员
