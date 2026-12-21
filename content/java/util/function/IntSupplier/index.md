---
title: IntSupplier
compat: java.util.function.IntSupplier
---

# IntSupplier

**`IntSupplier`** 是不接收参数、每次调用返回一个 `int` 结果的无参供应函数式接口，是 `Supplier<Integer>` 面向 `int` 原始类型的特化版本。

## 描述

`IntSupplier` 表示 `int` 值结果的供应者（supplier），是 `Supplier` 产出 `int` 结果的原始类型特化版本。`Supplier<Integer>` 也能产出整数，但每次调用都要把结果装箱成 `Integer`。`IntSupplier` 的返回值是原始类型 `int`，没有这层装箱开销，适合在 `IntStream.generate` 这类需要反复取数的场合使用。

```java
public interface IntSupplier
```

它是函数式接口，唯一的抽象方法（函数式方法）是 {{Jref java.util.function.IntSupplier#getAsInt}}：

```java
IntSupplier answer = () -> 42;
int value = answer.getAsInt();   // 42
```

接口**不要求**每次调用都返回不同的结果：常量、计数器、随机数都是合法实现。实现对象可以有状态（例如每次调用递增一个计数器），这时多次 `getAsInt()` 的结果可以不同；实现里的异常会原样传给调用方。

## 示例

<!-- doctest java/util/function/IntSupplier/IntSupplierBasics.java#intro -->
```java
IntSupplier fixed = () -> 42;
System.out.println("fixed.getAsInt(): " + fixed.getAsInt());
// => fixed.getAsInt(): 42
System.out.println("再调一次仍是: " + fixed.getAsInt());
// => 再调一次仍是: 42
```
<!-- /doctest -->

{{Members java.util.function.IntSupplier}}

## 版本兼容性

{{Compat java.util.function.IntSupplier}}

{{MemberCompat java.util.function.IntSupplier}}

## 参见

- [`Supplier`](../Supplier/index.md) —— 泛型版本 `Supplier<T>`
- [`IntFunction`](../IntFunction/index.md) —— 接收 `int`、返回结果的相反方向接口
- [`BooleanSupplier`](../BooleanSupplier/index.md) / [`LongSupplier`](../LongSupplier/index.md) / [`DoubleSupplier`](../DoubleSupplier/index.md) —— 同族原始类型供应接口
- {{Jref java.util.function.IntSupplier#getAsInt}} —— 本接口的函数式方法
- [`java.util`](../../index.md) —— 上层包 `java.util`
