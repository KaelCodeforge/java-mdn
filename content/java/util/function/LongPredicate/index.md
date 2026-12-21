---
title: LongPredicate
compat: java.util.function.LongPredicate
---

# LongPredicate

**`LongPredicate`** 是只接收一个 `long` 参数、返回 `boolean` 的判断函数式接口，是 `Predicate` 面向 `long` 原始类型的特化版本。

## 描述

`LongPredicate` 表示一个接受单个 `long` 值参数的谓词（返回 boolean 值的函数），是 `Predicate` 的消费 `long` 的原始类型特化。

`Predicate<Long>` 也能判断 64 位整数，但每次调用都要把 `long` 装箱成 `Long`、再把结果拆箱成 `boolean`。`LongPredicate` 的入参和返回类型都是原始类型，省掉了这层装箱开销，而且可以直接接收超过 `int` 范围的 `long` 数值做判断。

```java
public interface LongPredicate
```

它是一个函数式接口，唯一的抽象方法（函数式方法）是 {{Jref java.util.function.LongPredicate#test}}：

```java
LongPredicate isLarge = value -> value > 1_000_000_000L;
boolean ok = isLarge.test(3_000_000_000L);   // true
```

`test` 之外的成员都是带实现的 `default` 方法，用来把多个判断拼起来，返回的都是**新的** `LongPredicate`，原判断保持不变：

| 成员 | 含义 | 什么时候求值右侧 |
|---|---|---|
| {{Jref java.util.function.LongPredicate#and}} | 逻辑与 | 仅当前判断为 `true` 时（短路） |
| {{Jref java.util.function.LongPredicate#or}} | 逻辑或 | 仅当前判断为 `false` 时（短路） |
| {{Jref java.util.function.LongPredicate#negate}} | 逻辑取反 | 没有右侧，对结果取反 |

短路意味着右侧判断有副作用或代价很高时，当前判断的结果已经能决定最终结果就不会再调用右侧；任一判断抛出的异常都会原样传给调用方。`and` 和 `or` 在**组合时**就用 `Objects.requireNonNull` 检查传入的判断，传 `null` 会立刻抛 `NullPointerException`，而不是等到求值时才出错。

需要泛型版本时，可以把 `LongPredicate` 包成 `Predicate<Long>`：`Predicate<Long> boxed = value -> isLarge.test(value);`。

## 示例

<!-- doctest java/util/function/LongPredicate/LongPredicateBasics.java#intro -->
```java
LongPredicate isLarge = value -> value > 1_000_000_000L;
System.out.println("isLarge.test(3_000_000_000L): " + isLarge.test(3_000_000_000L));
// => isLarge.test(3_000_000_000L): true
System.out.println("isLarge.test(42L): " + isLarge.test(42L));
// => isLarge.test(42L): false
```
<!-- /doctest -->

{{Members java.util.function.LongPredicate}}

## 版本兼容性

{{Compat java.util.function.LongPredicate}}

{{MemberCompat java.util.function.LongPredicate}}

## 参见

- [`IntPredicate`](../IntPredicate/index.md) —— 面向 `int` 的同族判断接口
- [`LongUnaryOperator`](../LongUnaryOperator/index.md) —— 同样面向 `long` 的一元运算接口
- {{Jref java.util.function.Predicate#test}} —— 泛型版本 `Predicate<T>` 的判断方法
- [`java.util`](../../index.md) —— 上层包 `java.util`
