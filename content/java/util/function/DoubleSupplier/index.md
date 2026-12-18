---
title: DoubleSupplier
compat: java.util.function.DoubleSupplier
---

# DoubleSupplier

**`DoubleSupplier`** 是不接收参数、每次调用返回一个 `double` 结果的无参供应函数式接口，是 `Supplier<Double>` 面向 `double` 原始类型的特化版本。

## 描述

`Supplier<Double>` 也能产出浮点数，但每次调用都要把结果装箱成 `Double`。`DoubleSupplier` 的返回值是原始类型 `double`，没有这层装箱开销，适合在 `DoubleStream.generate` 这类需要反复取数的场合使用。

```java
public interface DoubleSupplier
```

它是函数式接口，唯一的抽象方法（函数式方法）是 {{Jref java.util.function.DoubleSupplier#getAsDouble}}：

```java
DoubleSupplier pi = () -> 3.14;
double value = pi.getAsDouble();   // 3.14
```

接口**不要求**每次调用都返回不同的结果：常量、计数器、随机数都是合法实现。实现对象可以有状态（例如每次调用递减一个成员变量），这时多次 `getAsDouble()` 的结果可以不同；结果也可以是 `NaN`、正负无穷或 `-0.0`，实现里的异常会原样传给调用方。

## 示例

<!-- doctest java/util/function/DoubleSupplier/DoubleSupplierBasics.java#intro -->
```java
DoubleSupplier pi = () -> 3.14;
System.out.println("pi.getAsDouble(): " + pi.getAsDouble());
// => pi.getAsDouble(): 3.14
```
<!-- /doctest -->

{{Members java.util.function.DoubleSupplier}}

## 版本兼容性

{{Compat java.util.function.DoubleSupplier}}

{{MemberCompat java.util.function.DoubleSupplier}}

## 参见

- [`Supplier`](../Supplier/index.md) —— 泛型版本 `Supplier<T>`
- [`DoubleConsumer`](../DoubleConsumer/index.md) —— 接收 `double`、不返回结果的相反方向接口
- [`IntSupplier`](../IntSupplier/index.md) / [`LongSupplier`](../LongSupplier/index.md) / [`BooleanSupplier`](../BooleanSupplier/index.md) —— 同族原始类型供应接口
- {{Jref java.util.function.DoubleSupplier#getAsDouble}} —— 本接口的函数式方法
- [`java.util`](../../index.md) —— 上层包 `java.util`
