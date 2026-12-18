---
title: LongToDoubleFunction
compat: java.util.function.LongToDoubleFunction
---

# LongToDoubleFunction

**`LongToDoubleFunction`** 是接收一个 `long` 参数、返回一个 `double` 结果的函数式接口，是 `Function<Long, Double>` 面向原始类型的特化版本。

## 描述

`Function<Long, Double>` 也能把 64 位整数映射成浮点数，但入参要装箱成 `Long`、结果要装箱成 `Double`。`LongToDoubleFunction` 两端都是原始类型，`long` 传给 `double` 是拓宽转换，不会抛异常，也没有装箱开销。

```java
public interface LongToDoubleFunction
```

它是函数式接口，唯一的抽象方法（函数式方法）是 {{Jref java.util.function.LongToDoubleFunction#applyAsDouble}}，用 lambda 实现最直接：

```java
LongToDoubleFunction half = v -> v / 2.0;
double result = half.applyAsDouble(5L);   // 2.5
```

注意 lambda 里算术运算的类型：`v / 2.0` 是浮点除法，而 `v / 2` 是整数除法，先算出截断后的 `long` 再拓宽成 `double`，`5L / 2` 得到的是 `2.0` 而不是 `2.5`。

**精度**：`double` 只有 53 位尾数，而 `long` 有 64 位，所以绝对值超过 2 的 53 次方（`9007199254740992L`）之后，相邻的一些 `long` 会被映射到同一个 `double`，转换是有损的。`Long.MAX_VALUE` 转成的 `double` 是一个略大的近似值，强转回 `long` 会饱和成 `Long.MAX_VALUE`，而 `9007199254740993L` 转成 `double` 再转回 `long` 得到的是 `9007199254740992L`。需要整数精确往返时不要经过 `double`。

## 示例

<!-- doctest java/util/function/LongToDoubleFunction/LongToDoubleFunctionBasics.java#intro -->
```java
LongToDoubleFunction half = v -> v / 2.0;
System.out.println("half.applyAsDouble(5L): " + half.applyAsDouble(5L));
// => half.applyAsDouble(5L): 2.5
LongToDoubleFunction truncHalf = v -> v / 2;
System.out.println("truncHalf.applyAsDouble(5L): " + truncHalf.applyAsDouble(5L));
// => truncHalf.applyAsDouble(5L): 2.0
```
<!-- /doctest -->

{{Members java.util.function.LongToDoubleFunction}}

## 版本兼容性

{{Compat java.util.function.LongToDoubleFunction}}

{{MemberCompat java.util.function.LongToDoubleFunction}}

## 参见

- [`LongToIntFunction`](../LongToIntFunction/index.md) —— `long` 到 `int` 的同族接口
- [`LongUnaryOperator`](../LongUnaryOperator/index.md) —— `long` 到 `long` 的一元运算接口
- [`IntToDoubleFunction`](../IntToDoubleFunction/index.md) —— `int` 到 `double` 的同族接口
- [`ToDoubleFunction`](../ToDoubleFunction/index.md) —— 泛型入参 `T` 到 `double` 的接口
- {{Jref java.util.function.LongToDoubleFunction#applyAsDouble}} —— 本接口的函数式方法
- [`java.util`](../../index.md) —— 上层包 `java.util`
