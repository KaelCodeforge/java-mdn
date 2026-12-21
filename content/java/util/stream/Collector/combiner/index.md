---
title: combiner()
compat: java.util.stream.Collector#combiner
---

# combiner()

```java
public abstract BinaryOperator<A> combiner()
```

## 描述

返回一个函数：接收两个部分结果并合并它们，用于并行归约。

串行归约不会调用合并函数；只有并行归约把输入分片处理后，才需要用 `combiner()` 把各分片的容器合并成最终容器。它也用于合并过程中产生的"空容器与部分结果"（恒等约束），所以必须能正确处理空容器。

## 返回值

返回 `BinaryOperator<A>`，它的 `apply(left, right)` 把两个部分累加结果合并成一个。合并函数既可以把其中一个参数的状态折叠进另一个并返回这个容器，也可以返回一个全新的结果容器。

## 示例

<!-- doctest java/util/stream/Collector/CollectorJob081.java#combiner-basic -->
```java
Collector<String, StringBuilder, String> combinerJoiner = makeJoiner();
BinaryOperator<StringBuilder> combiner = combinerJoiner.combiner();
StringBuilder leftContainer = new StringBuilder("abc");
StringBuilder rightContainer = new StringBuilder("def");
StringBuilder merged = combiner.apply(leftContainer, rightContainer);
System.out.println("合并结果 -> " + merged);
// => 合并结果 -> abcdef
System.out.println("返回的就是左容器 -> " + (merged == leftContainer));
// => 返回的就是左容器 -> true
System.out.println("并行流也走 combiner -> "
        + Stream.of("a", "b", "c", "d").parallel().collect(combinerJoiner));
// => 并行流也走 combiner -> abcd
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.stream.Collector#combiner}}

## 参见

- {{Jref java.util.stream.Collector#accumulator}} —— 单线程内并入单个元素
- {{Jref java.util.stream.Collector#finisher}} —— 合并完后再做最终转换
- [`Collector`](../index.md) —— 这个接口的全部成员
