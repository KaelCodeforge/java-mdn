---
title: ToDoubleBiFunction
compat: java.util.function.ToDoubleBiFunction
---

# ToDoubleBiFunction

**`ToDoubleBiFunction<T, U>`** 是接收两个参数 `T` 和 `U`、产出 `double` 结果的函数式接口，是 `BiFunction` 面向 `double` 结果的原始类型特化版本。

## 描述

`ToDoubleBiFunction<T, U>` 表示接受两个参数并产生 `double` 结果的函数，是 [`BiFunction`](../BiFunction/index.md) 的 `double` 产出特化：`BiFunction<T, U, Double>` 也能用，但每次返回都要把结果装箱成 `Double`，而这里直接返回原始类型 `double`。

```java
public interface ToDoubleBiFunction<T, U>
```

这是一个函数式接口，唯一的抽象方法（函数式方法）是 {{Jref java.util.function.ToDoubleBiFunction#applyAsDouble}}，把给定的两个参数传给它就能得到计算结果。类型参数 `T` 是函数的第一个参数类型，`U` 是第二个参数类型；结果类型固定为 `double`。因为只有一个抽象方法，可以直接用 lambda 表达式或方法引用创建实例，例如 `ToDoubleBiFunction<Integer, Integer> average = (left, right) -> (left + right) / 2.0;`。

`applyAsDouble` 是否接受 `null`、是否可能返回 `NaN` 或无穷、参数为 `null` 时如何处理，都由具体实现决定，接口本身不作约定；实现里抛出的异常会原样传给调用方。只接收一个参数的 `double` 产出函数见 [`ToDoubleFunction`](../ToDoubleFunction/index.md)。

## 示例

<!-- doctest java/util/function/ToDoubleBiFunction/ToDoubleBiFunctionBasics.java#class-basics -->
```java
ToDoubleBiFunction<Integer, Integer> average = (left, right) -> (left + right) / 2.0;
System.out.println("average.applyAsDouble(3, 4): " + average.applyAsDouble(3, 4));
// => average.applyAsDouble(3, 4): 3.5
ToDoubleBiFunction<Double, Double> divide = (dividend, divisor) -> dividend / divisor;
System.out.println("divide.applyAsDouble(7.0, 2.0): " + divide.applyAsDouble(7.0, 2.0));
// => divide.applyAsDouble(7.0, 2.0): 3.5
System.out.println("是函数式接口: " + ToDoubleBiFunction.class.isAnnotationPresent(FunctionalInterface.class));
// => 是函数式接口: true
```
<!-- /doctest -->

{{Members java.util.function.ToDoubleBiFunction}}

## 版本兼容性

{{Compat java.util.function.ToDoubleBiFunction}}

{{MemberCompat java.util.function.ToDoubleBiFunction}}

## 参见

- [`BiFunction`](../BiFunction/index.md) —— 泛型版本 `BiFunction<T, U, R>`
- [`ToDoubleFunction`](../ToDoubleFunction/index.md) —— 只接收一个参数的 `double` 产出函数
- [`ToIntBiFunction`](../ToIntBiFunction/index.md) / [`ToLongBiFunction`](../ToLongBiFunction/index.md) —— 同族的 `int` / `long` 产出双参数函数
- {{Jref java.util.function.ToDoubleBiFunction#applyAsDouble}} —— 本接口的函数式方法
- [`java.util`](../../index.md) —— 上层包 `java.util`
