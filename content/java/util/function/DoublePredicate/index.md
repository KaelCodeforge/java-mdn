---
title: DoublePredicate
compat: java.util.function.DoublePredicate
---

# DoublePredicate

**`DoublePredicate`** 是只接收一个 `double` 参数、返回 `boolean` 的判断函数式接口，是 `Predicate` 面向 `double` 原始类型的特化版本。

## 描述

官方定义：`DoublePredicate` 表示一个接收单个 `double` 值参数的谓词（返回布尔值的函数），是 `Predicate` 针对 `double` 消费原始类型的特化。`Predicate<Double>` 也能判断浮点数，但每次调用都要把 `double` 装箱成 `Double`、再把结果拆箱成 `boolean`。`DoublePredicate` 的入参是原始类型 `double`、返回原始类型 `boolean`，省掉了这层装箱开销，适合在循环、流式处理和数值过滤里反复调用。

```java
public interface DoublePredicate
```

它是一个函数式接口，唯一的抽象方法（函数式方法）是 {{Jref java.util.function.DoublePredicate#test}}：

```java
DoublePredicate isPositive = value -> value > 0.0;
boolean ok = isPositive.test(3.5);   // true
```

`test` 之外的成员都是带实现的 `default` 方法，用来把多个判断拼起来，返回的都是**新的** `DoublePredicate`，原判断保持不变：

| 成员 | 含义 | 什么时候求值右侧 |
|---|---|---|
| {{Jref java.util.function.DoublePredicate#and}} | 逻辑与 | 仅当前判断为 `true` 时（短路） |
| {{Jref java.util.function.DoublePredicate#or}} | 逻辑或 | 仅当前判断为 `false` 时（短路） |
| {{Jref java.util.function.DoublePredicate#negate}} | 逻辑取反 | 没有右侧，对结果取反 |

短路意味着右侧判断有副作用或代价很高时，当前判断的结果已经能决定最终结果就不会再调用右侧；任一判断抛出的异常都会原样传给调用方。`and` 和 `or` 在**组合时**就用 `Objects.requireNonNull` 检查传入的判断，传 `null` 会立刻抛 `NullPointerException`，而不是等到求值时才出错。

浮点数的特殊值要留意：`NaN` 与任何值用 `==`、`<`、`>` 比较都是 `false`，`-0.0 == 0.0` 为 `true`；`DoublePredicate` 本身不替你做任何特殊处理，判断实现看到的就是原始 `double` 值。需要泛型版本时，可以把 `DoublePredicate` 包成 `Predicate<Double>`：`Predicate<Double> boxed = value -> isPositive.test(value);`。

## 示例

<!-- doctest java/util/function/DoublePredicate/DoublePredicateBasics.java#intro -->
```java
DoublePredicate isPositive = value -> value > 0.0;
System.out.println("isPositive.test(3.5): " + isPositive.test(3.5));
// => isPositive.test(3.5): true
System.out.println("isPositive.test(-1.25): " + isPositive.test(-1.25));
// => isPositive.test(-1.25): false
```
<!-- /doctest -->

{{Members java.util.function.DoublePredicate}}

## 版本兼容性

{{Compat java.util.function.DoublePredicate}}

{{MemberCompat java.util.function.DoublePredicate}}

## 参见

- [`IntPredicate`](../IntPredicate/index.md) —— 面向 `int` 的同族判断接口
- [`LongPredicate`](../LongPredicate/index.md) —— 面向 `long` 的同族判断接口
- [`DoubleUnaryOperator`](../DoubleUnaryOperator/index.md) —— 面向 `double` 的一元运算接口
- {{Jref java.util.function.Predicate#test}} —— 泛型版本 `Predicate<T>` 的判断方法
- [`java.util`](../../index.md) —— 上层包 `java.util`
