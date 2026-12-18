---
title: Supplier
compat: java.util.function.Supplier
---

# Supplier

**`Supplier<T>`** 是不接收参数、每次调用产出一个 `T` 类型结果的函数式接口（供应者），常用来延迟计算或提供常量、序列值。

## 描述

`Supplier<T>` 表示结果的供应者：它没有任何入参，调用一次就返回一个结果。

接口**不要求**每次调用都返回新的或不同的结果：返回同一个常量、同一个对象的引用，或者每次调用重新计算都是合法实现。实现对象也可以带状态，让连续调用返回不同的值。

```java
public interface Supplier<T>
```

这是一个函数式接口，唯一的抽象方法（函数式方法）是 {{Jref java.util.function.Supplier#get}}：

```java
Supplier<String> greeting = () -> "你好";
String value = greeting.get();   // 你好
```

类型参数 `T` 是这个供应者所供应结果的类型。因为只有一个抽象方法，可以直接用 lambda 表达式或方法引用创建实例，例如 `Supplier<Double> pi = () -> 3.14;`。`Stream.generate` 接收一个 `Supplier` 反复取数以生成无限流；需要「不接收参数、返回结果」但省去装箱开销时，可以用面向原始类型的特化接口如 [`IntSupplier`](../IntSupplier/index.md)。实现里抛出的异常会原样传给调用方。

## 示例

<!-- doctest java/util/function/Supplier/SupplierBasics.java#class-basics -->
```java
Supplier<String> greeting = () -> "你好";
System.out.println("greeting.get(): " + greeting.get());
// => greeting.get(): 你好
Supplier<Integer> answer = () -> 42;
System.out.println("answer.get(): " + answer.get());
// => answer.get(): 42
System.out.println("Supplier 是函数式接口: " + Supplier.class.isAnnotationPresent(FunctionalInterface.class));
// => Supplier 是函数式接口: true
System.out.println("Supplier 是接口: " + Supplier.class.isInterface());
// => Supplier 是接口: true
```
<!-- /doctest -->

{{Members java.util.function.Supplier}}

## 版本兼容性

{{Compat java.util.function.Supplier}}

{{MemberCompat java.util.function.Supplier}}

## 参见

- [`IntSupplier`](../IntSupplier/index.md) —— 返回 `int` 的原始类型特化供应接口
- [`LongSupplier`](../LongSupplier/index.md) / [`DoubleSupplier`](../DoubleSupplier/index.md) —— 返回 `long` / `double` 的同族接口
- [`BooleanSupplier`](../BooleanSupplier/index.md) —— 返回 `boolean` 的供应接口
- [`Consumer`](../Consumer/index.md) —— 接收一个参数、不返回结果的相反方向接口
- {{Jref java.util.function.Supplier#get}} —— 本接口的函数式方法
- [`java.util`](../../index.md) —— 上层包 `java.util`
