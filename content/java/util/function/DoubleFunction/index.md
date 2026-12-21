---
title: DoubleFunction
compat: java.util.function.DoubleFunction
---

# DoubleFunction

**`DoubleFunction<R>`** 是接收一个 `double` 参数、产出一个对象结果（类型为 `R`）的函数式接口，是 `Function<Double, R>` 面向 `double` 入参的特化版本。

## 描述

`DoubleFunction<R>` 表示接受一个 `double` 值参数并产生结果的函数，是 `Function` 的消费 `double` 的原始类型特化。

`Function<Double, R>` 每次调用都要把 `double` 入参装箱成 `Double`。`DoubleFunction<R>` 的入参是原始类型 `double`，省掉了这一侧的开销；返回值 `R` 仍是引用类型，可以是任意对象类型，也可以是 `Double` 或 `null`。

```java
public interface DoubleFunction<R>
```

类型参数 `R` 是函数结果类型。它是函数式接口，唯一的抽象方法（函数式方法）是 {{Jref java.util.function.DoubleFunction#apply}}，用 lambda 实现最直接：

```java
DoubleFunction<String> label = value -> "value=" + value;
String text = label.apply(2.5);   // value=2.5
```

如果入参和返回值都是 `double`，用 `DoubleUnaryOperator` 可以连返回值这一侧也免去装箱；如果只需要消费 `double` 而不返回结果，用 `DoubleConsumer`。入参可以是 `NaN`、正负无穷或 `-0.0`，由实现在 `apply` 里按普通 `double` 规则处理；实现返回 `null` 或抛出异常都由实现决定，接口不做限制。

## 示例

<!-- doctest java/util/function/DoubleFunction/DoubleFunctionBasics.java#intro -->
```java
DoubleFunction<String> label = value -> "value=" + value;
System.out.println("label.apply(2.5): " + label.apply(2.5));
// => label.apply(2.5): value=2.5
DoubleFunction<Double> square = value -> value * value;
System.out.println("square.apply(3.0): " + square.apply(3.0));
// => square.apply(3.0): 9.0
```
<!-- /doctest -->

{{Members java.util.function.DoubleFunction}}

## 版本兼容性

{{Compat java.util.function.DoubleFunction}}

{{MemberCompat java.util.function.DoubleFunction}}

## 参见

- [`Function`](../Function/index.md) —— 泛型版本 `Function<T, R>`
- [`IntFunction`](../IntFunction/index.md) / [`LongFunction`](../LongFunction/index.md) —— 接收原始整数、返回对象的同族接口
- [`ToDoubleFunction`](../ToDoubleFunction/index.md) —— 相反方向：接收对象、返回 `double`
- [`DoubleUnaryOperator`](../DoubleUnaryOperator/index.md) —— `double` 到 `double` 的一元运算接口
- {{Jref java.util.function.DoubleFunction#apply}} —— 本接口的函数式方法
- [`java.util`](../../index.md) —— 上层包 `java.util`
