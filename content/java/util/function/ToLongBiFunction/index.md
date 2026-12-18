---
title: ToLongBiFunction
compat: java.util.function.ToLongBiFunction
---

# ToLongBiFunction

**`ToLongBiFunction<T, U>`** 是接收两个参数 `T` 和 `U`、产出 `long` 结果的函数式接口，是 `BiFunction` 面向 `long` 结果的原始类型特化版本。

## 描述

`ToLongBiFunction<T, U>` 表示接受两个参数并产生 `long` 结果的函数，是 [`BiFunction`](../BiFunction/index.md) 的 `long` 产出特化：`BiFunction<T, U, Long>` 也能用，但每次返回都要把结果装箱成 `Long`，而这里直接返回原始类型 `long`。

```java
public interface ToLongBiFunction<T, U>
```

这是一个函数式接口，唯一的抽象方法（函数式方法）是 {{Jref java.util.function.ToLongBiFunction#applyAsLong}}，把给定的两个参数传给它就能得到计算结果。类型参数 `T` 是函数的第一个参数类型，`U` 是第二个参数类型；结果类型固定为 `long`。因为只有一个抽象方法，可以直接用 lambda 表达式或方法引用创建实例，例如 `ToLongBiFunction<Integer, Integer> product = (left, right) -> (long) left * right;`。

`applyAsLong` 是否接受 `null`、参数为 `null` 时如何处理，都由具体实现决定，接口本身不作约定；实现里抛出的异常会原样传给调用方。只接收一个参数的 `long` 产出函数见 [`ToLongFunction`](../ToLongFunction/index.md)。

## 示例

<!-- doctest java/util/function/ToLongBiFunction/ToLongBiFunctionBasics.java#class-basics -->
```java
ToLongBiFunction<Integer, Integer> product = (left, right) -> (long) left * right;
System.out.println("product.applyAsLong(100000, 100000): " + product.applyAsLong(100000, 100000));
// => product.applyAsLong(100000, 100000): 10000000000
System.out.println("是函数式接口: " + ToLongBiFunction.class.isAnnotationPresent(FunctionalInterface.class));
// => 是函数式接口: true
```
<!-- /doctest -->

{{Members java.util.function.ToLongBiFunction}}

## 版本兼容性

{{Compat java.util.function.ToLongBiFunction}}

{{MemberCompat java.util.function.ToLongBiFunction}}

## 参见

- [`BiFunction`](../BiFunction/index.md) —— 泛型版本 `BiFunction<T, U, R>`
- [`ToLongFunction`](../ToLongFunction/index.md) —— 只接收一个参数的 `long` 产出函数
- [`ToDoubleBiFunction`](../ToDoubleBiFunction/index.md) / [`ToIntBiFunction`](../ToIntBiFunction/index.md) —— 同族的 `double` / `int` 产出双参数函数
- {{Jref java.util.function.ToLongBiFunction#applyAsLong}} —— 本接口的函数式方法
- [`java.util`](../../index.md) —— 上层包 `java.util`
