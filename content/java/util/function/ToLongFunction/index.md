---
title: ToLongFunction
compat: java.util.function.ToLongFunction
---

# ToLongFunction

**`ToLongFunction<T>`** 是接收一个参数 `T`、产出 `long` 结果的函数式接口，是 `Function` 面向 `long` 结果的原始类型特化版本。

## 描述

`ToLongFunction<T>` 表示产生 `long` 结果的函数，是 [`Function`](../Function/index.md) 的 `long` 产出特化：`Function<T, Long>` 也能表示同样的函数，但每次返回都要把结果装箱成 `Long`，而这里直接返回原始类型 `long`。

```java
public interface ToLongFunction<T>
```

这是一个函数式接口，唯一的抽象方法（函数式方法）是 {{Jref java.util.function.ToLongFunction#applyAsLong}}，把给定的参数传给它就能得到计算结果。类型参数 `T` 是函数的输入参数类型；结果类型固定为 `long`。因为只有一个抽象方法，可以直接用 lambda 表达式或方法引用创建实例，例如 `ToLongFunction<String> length = String::length;`。

`applyAsLong` 是否接受 `null`、参数为 `null` 时如何处理，都由具体实现决定，接口本身不作约定；实现里抛出的异常会原样传给调用方。接收两个参数的 `long` 产出函数见 [`ToLongBiFunction`](../ToLongBiFunction/index.md)；接收一个参数、产出其他原始类型结果的同族接口见 [`ToIntFunction`](../ToIntFunction/index.md)、[`ToDoubleFunction`](../ToDoubleFunction/index.md)。

## 示例

<!-- doctest java/util/function/ToLongFunction/ToLongFunctionJob113.java#class-basics -->
```java
ToLongFunction<String> length = String::length;
System.out.println("length.applyAsLong(\"java\"): " + length.applyAsLong("java"));
// => length.applyAsLong("java"): 4
System.out.println("length.applyAsLong(\"\"): " + length.applyAsLong(""));
// => length.applyAsLong(""): 0
ToLongFunction<Integer> squared = value -> (long) value * value;
System.out.println("squared.applyAsLong(10): " + squared.applyAsLong(10));
// => squared.applyAsLong(10): 100
System.out.println("是函数式接口: " + ToLongFunction.class.isAnnotationPresent(FunctionalInterface.class));
// => 是函数式接口: true
java.util.List<String> words = java.util.Arrays.asList("a", "bb", "ccc");
System.out.println("mapToLong 求和: " + words.stream().mapToLong(length).sum());
// => mapToLong 求和: 6
```
<!-- /doctest -->

{{Members java.util.function.ToLongFunction}}

## 版本兼容性

{{Compat java.util.function.ToLongFunction}}

{{MemberCompat java.util.function.ToLongFunction}}

## 参见

- [`Function`](../Function/index.md) —— 泛型版本 `Function<T, R>`
- [`ToLongBiFunction`](../ToLongBiFunction/index.md) —— 接收两个参数的 `long` 产出函数
- [`ToIntFunction`](../ToIntFunction/index.md) / [`ToDoubleFunction`](../ToDoubleFunction/index.md) —— 同族的 `int` / `double` 产出函数
- [`LongFunction`](../LongFunction/index.md) —— 以 `long` 为输入的函数
- {{Jref java.util.function.ToLongFunction#applyAsLong}} —— 本接口的函数式方法
- [`java.util`](../../index.md) —— 上层包 `java.util`
