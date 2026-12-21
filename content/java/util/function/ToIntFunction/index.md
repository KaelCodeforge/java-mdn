---
title: ToIntFunction
compat: java.util.function.ToIntFunction
---

# ToIntFunction

**`ToIntFunction<T>`** 是接收一个参数 `T`、产出 `int` 结果的函数式接口，是 `Function` 面向 `int` 结果的原始类型特化版本。

## 描述

官方定义：`ToIntFunction<T>` 表示产生 `int` 值结果的函数，是 [`Function`](../Function/index.md) 针对 `int` 产出的原始类型特化：`Function<T, Integer>` 也能用，但每次返回都要把结果装箱成 `Integer`，而这里直接返回原始类型 `int`。

```java
public interface ToIntFunction<T>
```

这是一个函数式接口，唯一的抽象方法（函数式方法）是 {{Jref java.util.function.ToIntFunction#applyAsInt}}，把给定的参数传给它就能得到计算结果。类型参数 `T` 是函数的输入参数类型；结果类型固定为 `int`。因为只有一个抽象方法，可以直接用 lambda 表达式或方法引用创建实例，例如 `ToIntFunction<String> length = String::length;`。

`applyAsInt` 是否接受 `null`、参数为 `null` 时如何处理，都由具体实现决定，接口本身不作约定；实现里抛出的异常会原样传给调用方。接收两个参数的 `int` 产出函数见 [`ToIntBiFunction`](../ToIntBiFunction/index.md)。

## 示例

<!-- doctest java/util/function/ToIntFunction/ToIntFunctionBasics.java#class-basics -->
```java
ToIntFunction<String> length = String::length;
System.out.println("length.applyAsInt(\"java\"): " + length.applyAsInt("java"));
// => length.applyAsInt("java"): 4
System.out.println("length.applyAsInt(\"\"): " + length.applyAsInt(""));
// => length.applyAsInt(""): 0
ToIntFunction<Integer> doubleIt = value -> value * 2;
System.out.println("doubleIt.applyAsInt(21): " + doubleIt.applyAsInt(21));
// => doubleIt.applyAsInt(21): 42
System.out.println("是函数式接口: " + ToIntFunction.class.isAnnotationPresent(FunctionalInterface.class));
// => 是函数式接口: true
```
<!-- /doctest -->

{{Members java.util.function.ToIntFunction}}

## 版本兼容性

{{Compat java.util.function.ToIntFunction}}

{{MemberCompat java.util.function.ToIntFunction}}

## 参见

- [`Function`](../Function/index.md) —— 泛型版本 `Function<T, R>`
- [`ToIntBiFunction`](../ToIntBiFunction/index.md) —— 接收两个参数的 `int` 产出函数
- [`ToDoubleFunction`](../ToDoubleFunction/index.md) / [`ToLongFunction`](../ToLongFunction/index.md) —— 同族的 `double` / `long` 产出函数
- {{Jref java.util.function.ToIntFunction#applyAsInt}} —— 本接口的函数式方法
- [`java.util`](../../index.md) —— 上层包 `java.util`
