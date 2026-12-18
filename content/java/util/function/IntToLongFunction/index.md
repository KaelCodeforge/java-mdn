---
title: IntToLongFunction
compat: java.util.function.IntToLongFunction
---

# IntToLongFunction

**`IntToLongFunction`** 是接收一个 `int` 参数、返回一个 `long` 结果的函数式接口，是 `Function<Integer, Long>` 面向原始类型的特化版本。

## 描述

`Function<Integer, Long>` 也能把整数转成 64 位整数，但入参要装箱成 `Integer`、结果要装箱成 `Long`。`IntToLongFunction` 两端都是原始类型，`int` 到 `long` 是拓宽转换，不丢精度，也没有装箱开销。

```java
public interface IntToLongFunction
```

它是函数式接口，唯一的抽象方法（函数式方法）是 {{Jref java.util.function.IntToLongFunction#applyAsLong}}，用 lambda 实现最直接：

```java
IntToLongFunction square = v -> (long) v * v;
long big = square.applyAsLong(100000);   // 10000000000
```

在 lambda 里运算时注意先拓宽再计算：`(long) v * v` 按 `long` 相乘，结果不会溢出；而 `v * v` 先按 `int` 相乘（可能溢出回绕），再把结果拓宽成 `long`。`int` 转 `long` 总是精确的，所以 `Integer.MIN_VALUE` 这类边界值也不用特殊处理；但 `-(long) v` 与 `-v` 不同，后者对 `Integer.MIN_VALUE` 会溢出成自身。

## 示例

<!-- doctest java/util/function/IntToLongFunction/IntToLongFunctionBasics.java#intro -->
```java
IntToLongFunction square = v -> (long) v * v;
System.out.println("square.applyAsLong(100000): " + square.applyAsLong(100000));
// => square.applyAsLong(100000): 10000000000
```
<!-- /doctest -->

{{Members java.util.function.IntToLongFunction}}

## 版本兼容性

{{Compat java.util.function.IntToLongFunction}}

{{MemberCompat java.util.function.IntToLongFunction}}

## 参见

- [`IntToDoubleFunction`](../IntToDoubleFunction/index.md) —— `int` 到 `double` 的同族接口
- [`ToLongFunction`](../ToLongFunction/index.md) —— 泛型入参 `T` 到 `long` 的接口
- [`LongFunction`](../LongFunction/index.md) —— `long` 到对象的反向接口
- {{Jref java.util.function.IntToLongFunction#applyAsLong}} —— 本接口的函数式方法
- [`java.util`](../../index.md) —— 上层包 `java.util`
