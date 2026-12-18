---
title: LongFunction
compat: java.util.function.LongFunction
---

# LongFunction

**`LongFunction<R>`** 是接收一个 `long` 参数、产出任意类型结果 `R` 的函数式接口，是 `Function<Long, R>` 面向 `long` 原始类型的特化版本。

## 描述

`Function<Long, R>` 也能把 64 位整数映射成结果，但入参要先装箱成 `Long`。`LongFunction<R>` 的入参保持为原始类型 `long`，省掉了这一层装箱开销；返回类型 `R` 仍是引用类型，可以是对象、数组，也可以是装箱后的 `Long`、`Integer` 等。能直接处理超出 `int` 范围的数值是它和 `IntFunction` 的一个区别。

```java
public interface LongFunction<R>
```

它是函数式接口，唯一的抽象方法（函数式方法）是 {{Jref java.util.function.LongFunction#apply}}，用 lambda 实现最直接：

```java
LongFunction<String> format = v -> "值=" + v;
String s = format.apply(9000000000L);   // "值=9000000000"
```

类型参数 `R` 是函数结果的类型，由使用方在赋值或传参时确定。`apply` 不对输入范围或返回值做任何限制：实现可以返回 `null`；对 `long` 做算术时溢出会静默回绕，`Long.MIN_VALUE` 取负仍是它自己；要把 `long` 收窄成 `int` 可用 `Math.toIntExact`，超出范围时抛 `ArithmeticException`。实现里抛出的异常会原样传给调用方。

## 示例

<!-- doctest java/util/function/LongFunction/LongFunctionBasics.java#intro -->
```java
LongFunction<String> format = v -> "值=" + v;
System.out.println("format.apply(9000000000L): " + format.apply(9000000000L));
// => format.apply(9000000000L): 值=9000000000
LongFunction<Long> plusOne = v -> v + 1;
System.out.println("plusOne.apply(41L): " + plusOne.apply(41L));
// => plusOne.apply(41L): 42
```
<!-- /doctest -->

{{Members java.util.function.LongFunction}}

## 版本兼容性

{{Compat java.util.function.LongFunction}}

{{MemberCompat java.util.function.LongFunction}}

## 参见

- [`Function`](../Function/index.md) —— 泛型版本 `Function<T, R>`，两端都是引用类型
- [`IntFunction`](../IntFunction/index.md) —— 面向 `int` 的同族接口
- [`LongUnaryOperator`](../LongUnaryOperator/index.md) —— `long` 到 `long` 的一元运算接口
- {{Jref java.util.function.LongFunction#apply}} —— 本接口的函数式方法
- [`java.util`](../../index.md) —— 上层包 `java.util`
