---
title: IntPredicate
compat: java.util.function.IntPredicate
---

# IntPredicate

**`IntPredicate`** 是只接收一个 `int` 参数、返回 `boolean` 的判断函数式接口，是 `Predicate` 面向 `int` 原始类型的特化版本。

## 描述

`Predicate<Integer>` 也能判断整数，但每次调用都要把 `int` 装箱成 `Integer`、再把结果拆箱成 `boolean`。`IntPredicate` 的两个类型都是原始类型，省掉了这层装箱开销，适合在循环、流式处理和数值过滤里反复调用。

```java
public interface IntPredicate
```

它是一个函数式接口，唯一的抽象方法（函数式方法）是 {{Jref java.util.function.IntPredicate#test}}：

```java
IntPredicate isPositive = value -> value > 0;
boolean ok = isPositive.test(7);   // true
```

`test` 之外的成员都是带实现的 `default` 方法，用来把多个判断拼起来，返回的都是**新的** `IntPredicate`，原判断保持不变：

| 成员 | 含义 | 什么时候求值右侧 |
|---|---|---|
| {{Jref java.util.function.IntPredicate#and}} | 逻辑与 | 仅当前判断为 `true` 时（短路） |
| {{Jref java.util.function.IntPredicate#or}} | 逻辑或 | 仅当前判断为 `false` 时（短路） |
| {{Jref java.util.function.IntPredicate#negate}} | 逻辑取反 | 没有右侧，对结果取反 |

短路意味着右侧判断有副作用或代价很高时，当前判断的结果已经能决定最终结果就不会再调用右侧；任一判断抛出的异常都会原样传给调用方。`and` 和 `or` 在**组合时**就用 `Objects.requireNonNull` 检查传入的判断，传 `null` 会立刻抛 `NullPointerException`，而不是等到求值时才出错。

也可以用方法引用代替 lambda，例如把现成的 `static boolean` 方法直接写成 `IntPredicate`。需要泛型版本时，可以把 `IntPredicate` 包成 `Predicate<Integer>`：`Predicate<Integer> boxed = p -> isPositive.test(p);`。

## 示例

<!-- doctest java/util/function/IntPredicate/IntPredicateBasics.java#intro -->
```java
IntPredicate isPositive = value -> value > 0;
System.out.println("isPositive.test(7): " + isPositive.test(7));
// => isPositive.test(7): true
System.out.println("isPositive.test(-1): " + isPositive.test(-1));
// => isPositive.test(-1): false
```
<!-- /doctest -->

{{Members java.util.function.IntPredicate}}

## 版本兼容性

{{Compat java.util.function.IntPredicate}}

{{MemberCompat java.util.function.IntPredicate}}

## 参见

- [`LongPredicate`](../LongPredicate/index.md) —— 面向 `long` 的同族判断接口
- [`IntUnaryOperator`](../IntUnaryOperator/index.md) —— 同样面向 `int` 的一元运算接口
- {{Jref java.util.function.Predicate#test}} —— 泛型版本 `Predicate<T>` 的判断方法
- [`java.util`](../../index.md) —— 上层包 `java.util`
