---
title: LongSupplier
compat: java.util.function.LongSupplier
---

# LongSupplier

**`LongSupplier`** 是不接收参数、每次调用返回一个 `long` 结果的无参供应函数式接口，是 `Supplier<Long>` 面向 `long` 原始类型的特化版本。

## 描述

`LongSupplier` 表示 `long` 值结果的供应者，是 `Supplier` 的产生 `long` 的原始类型特化。

`Supplier<Long>` 也能产出 64 位整数，但每次调用都要把结果装箱成 `Long`。`LongSupplier` 的返回值是原始类型 `long`，没有这层装箱开销，适合在 `LongStream.generate` 这类需要反复取数的场合使用。

```java
public interface LongSupplier
```

它是函数式接口，唯一的抽象方法（函数式方法）是 {{Jref java.util.function.LongSupplier#getAsLong}}：

```java
LongSupplier answer = () -> 9000000000L;
long value = answer.getAsLong();   // 9000000000
```

接口**不要求**每次调用都返回不同的结果：常量、计数器、随机数都是合法实现。实现对象可以有状态（例如每次调用递增一个计数器），这时多次 `getAsLong()` 的结果可以不同；实现里的异常会原样传给调用方。

## 示例

<!-- doctest java/util/function/LongSupplier/LongSupplierBasics.java#intro -->
```java
LongSupplier fixed = () -> 9000000000L;
System.out.println("fixed.getAsLong(): " + fixed.getAsLong());
// => fixed.getAsLong(): 9000000000
System.out.println("再调一次仍是: " + fixed.getAsLong());
// => 再调一次仍是: 9000000000
```
<!-- /doctest -->

{{Members java.util.function.LongSupplier}}

## 版本兼容性

{{Compat java.util.function.LongSupplier}}

{{MemberCompat java.util.function.LongSupplier}}

## 参见

- [`Supplier`](../Supplier/index.md) —— 泛型版本 `Supplier<T>`
- [`LongFunction`](../LongFunction/index.md) —— 接收 `long`、返回结果的相反方向接口
- [`IntSupplier`](../IntSupplier/index.md) / [`DoubleSupplier`](../DoubleSupplier/index.md) —— 同族原始类型供应接口
- {{Jref java.util.function.LongSupplier#getAsLong}} —— 本接口的函数式方法
- [`java.util`](../../index.md) —— 上层包 `java.util`
