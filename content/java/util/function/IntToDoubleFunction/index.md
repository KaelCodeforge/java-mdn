---
title: IntToDoubleFunction
compat: java.util.function.IntToDoubleFunction
---

# IntToDoubleFunction

**`IntToDoubleFunction`** 是接收一个 `int` 参数、返回一个 `double` 结果的函数式接口，是 `Function<Integer, Double>` 面向原始类型的特化版本。

## 描述

`Function<Integer, Double>` 也能把整数转成浮点数，但入参要装箱成 `Integer`、结果要装箱成 `Double`。`IntToDoubleFunction` 两端都是原始类型，`int` 传给 `double` 是拓宽转换，不会丢精度，也没有装箱开销。

```java
public interface IntToDoubleFunction
```

它是函数式接口，唯一的抽象方法（函数式方法）是 {{Jref java.util.function.IntToDoubleFunction#applyAsDouble}}，用 lambda 实现最直接：

```java
IntToDoubleFunction half = v -> v / 2.0;
double result = half.applyAsDouble(5);   // 2.5
```

注意 lambda 里算术运算的类型：`v / 2.0` 是浮点除法，而 `v / 2` 是整数除法，先算出截断后的 `int` 再拓宽成 `double`，`5 / 2` 得到的是 `2.0` 而不是 `2.5`。`int` 的全部取值（包括 `Integer.MIN_VALUE` 和 `Integer.MAX_VALUE`）都能被 `double` 精确表示。

## 示例

<!-- doctest java/util/function/IntToDoubleFunction/IntToDoubleFunctionBasics.java#intro -->
```java
IntToDoubleFunction half = v -> v / 2.0;
System.out.println("half.applyAsDouble(5): " + half.applyAsDouble(5));
// => half.applyAsDouble(5): 2.5
IntToDoubleFunction truncHalf = v -> v / 2;
System.out.println("truncHalf.applyAsDouble(5): " + truncHalf.applyAsDouble(5));
// => truncHalf.applyAsDouble(5): 2.0
```
<!-- /doctest -->

{{Members java.util.function.IntToDoubleFunction}}

## 版本兼容性

{{Compat java.util.function.IntToDoubleFunction}}

{{MemberCompat java.util.function.IntToDoubleFunction}}

## 参见

- [`IntToLongFunction`](../IntToLongFunction/index.md) —— `int` 到 `long` 的同族接口
- [`IntUnaryOperator`](../IntUnaryOperator/index.md) —— `int` 到 `int` 的一元运算接口
- [`ToDoubleFunction`](../ToDoubleFunction/index.md) —— 泛型入参 `T` 到 `double` 的接口
- {{Jref java.util.function.IntToDoubleFunction#applyAsDouble}} —— 本接口的函数式方法
- [`java.util`](../../index.md) —— 上层包 `java.util`
