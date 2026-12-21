---
title: accumulator()
compat: java.util.stream.Collector#accumulator
---

# accumulator()

```java
public abstract BiConsumer<A, T> accumulator()
```

## 描述

返回一个函数：它把一个输入元素折叠（并入）到一个可变结果容器中。

## 返回值

返回 `BiConsumer<A, T>`。它的 `accept(container, element)` 接收两个参数：第一个是 `supplier()` 产生的当前结果容器 `A`，第二个是要并入的元素 `T`。累加函数的调用次数等于归约的输入元素个数，它就地修改传入的容器。

## 示例

<!-- doctest java/util/stream/Collector/CollectorJob081.java#accumulator-basic -->
```java
Collector<String, StringBuilder, String> accumulatorJoiner = makeJoiner();
BiConsumer<StringBuilder, String> accumulator = accumulatorJoiner.accumulator();
StringBuilder accumulatorContainer = new StringBuilder();
accumulator.accept(accumulatorContainer, "he");
accumulator.accept(accumulatorContainer, "llo");
System.out.println("依次并入两个元素 -> " + accumulatorContainer);
// => 依次并入两个元素 -> hello
System.out.println("accumulator 修改的是同一个容器 -> " + (accumulatorContainer.toString().equals("hello")));
// => accumulator 修改的是同一个容器 -> true
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.stream.Collector#accumulator}}

## 参见

- {{Jref java.util.stream.Collector#supplier}} —— 先造出要被修改的空容器
- {{Jref java.util.stream.Collector#combiner}} —— 并行时把两份容器合并
- [`Collector`](../index.md) —— 这个接口的全部成员
