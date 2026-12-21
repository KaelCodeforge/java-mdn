---
title: ToDoubleFunction
compat: java.util.function.ToDoubleFunction
---

# ToDoubleFunction

**`ToDoubleFunction<T>`** 是接收一个参数 `T`、产出 `double` 结果的函数式接口，是 `Function` 面向 `double` 结果的原始类型特化版本。

## 描述

官方定义：`ToDoubleFunction<T>` 表示产生 `double` 值结果的函数，是 [`Function`](../Function/index.md) 针对 `double` 产出的原始类型特化：`Function<T, Double>` 也能用，但每次返回都要把结果装箱成 `Double`，而这里直接返回原始类型 `double`。

```java
public interface ToDoubleFunction<T>
```

这是一个函数式接口，唯一的抽象方法（函数式方法）是 {{Jref java.util.function.ToDoubleFunction#applyAsDouble}}，把给定的参数传给它就能得到计算结果。类型参数 `T` 是函数的输入参数类型；结果类型固定为 `double`。因为只有一个抽象方法，可以直接用 lambda 表达式或方法引用创建实例，例如 `ToDoubleFunction<String> length = text -> text.length();`。

`applyAsDouble` 是否接受 `null`、是否可能返回 `NaN` 或无穷、参数为 `null` 时如何处理，都由具体实现决定，接口本身不作约定；实现里抛出的异常会原样传给调用方。接收两个参数的 `double` 产出函数见 [`ToDoubleBiFunction`](../ToDoubleBiFunction/index.md)。

## 示例

<!-- doctest java/util/function/ToDoubleFunction/ToDoubleFunctionBasics.java#class-basics -->
```java
ToDoubleFunction<String> length = text -> text.length();
System.out.println("length.applyAsDouble(\"java\"): " + length.applyAsDouble("java"));
// => length.applyAsDouble("java"): 4.0
ToDoubleFunction<Integer> half = value -> value / 2.0;
System.out.println("half.applyAsDouble(5): " + half.applyAsDouble(5));
// => half.applyAsDouble(5): 2.5
System.out.println("是函数式接口: " + ToDoubleFunction.class.isAnnotationPresent(FunctionalInterface.class));
// => 是函数式接口: true
```
<!-- /doctest -->

{{Members java.util.function.ToDoubleFunction}}

## 版本兼容性

{{Compat java.util.function.ToDoubleFunction}}

{{MemberCompat java.util.function.ToDoubleFunction}}

## 参见

- [`Function`](../Function/index.md) —— 泛型版本 `Function<T, R>`
- [`ToDoubleBiFunction`](../ToDoubleBiFunction/index.md) —— 接收两个参数的 `double` 产出函数
- [`ToIntFunction`](../ToIntFunction/index.md) / [`ToLongFunction`](../ToLongFunction/index.md) —— 同族的 `int` / `long` 产出函数
- {{Jref java.util.function.ToDoubleFunction#applyAsDouble}} —— 本接口的函数式方法
- [`java.util`](../../index.md) —— 上层包 `java.util`
