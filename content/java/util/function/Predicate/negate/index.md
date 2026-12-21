---
title: negate()
compat: java.util.function.Predicate#negate
---

# negate()

```java
public Predicate<T> negate()
```

## 描述

`Predicate` 的 `negate` 返回一个**逻辑取反**的谓词：对参数求值时调用当前谓词的 `test`，再把结果取反。

## 返回值

返回一个新的谓词 `Predicate<T>`（不是当前对象本身）。对它调用 `test(t)` 的结果等于 `!this.test(t)`：当前谓词返回 `true` 时得到 `false`，返回 `false` 时得到 `true`。当前谓词求值时抛出的异常会原样传出。

## 示例

**基本取反**

<!-- doctest java/util/function/Predicate/PredicateBasics.java#negate-basic -->
```java
Predicate<String> negIsEmpty = s -> s.isEmpty();
Predicate<String> notEmpty = negIsEmpty.negate();
System.out.println("isEmpty.test(\"\"): " + negIsEmpty.test(""));
// => isEmpty.test(""): true
System.out.println("notEmpty.test(\"\"): " + notEmpty.test(""));
// => notEmpty.test(""): false
System.out.println("notEmpty.test(\"abc\"): " + notEmpty.test("abc"));
// => notEmpty.test("abc"): true
Predicate<String> doubleNegate = notEmpty.negate();
System.out.println("取反两次等价于原判断: " + (doubleNegate.test("") == negIsEmpty.test("")));
// => 取反两次等价于原判断: true
```
<!-- /doctest -->

**与 `and` 组合出「不满足某条件」**

<!-- doctest java/util/function/Predicate/PredicateBasics.java#negate-compose -->
```java
Predicate<Integer> composePositive = n -> n > 0;
Predicate<Integer> composeEven = n -> n % 2 == 0;
Predicate<Integer> positiveOdd = composePositive.and(composeEven.negate());
System.out.println("positive.and(even.negate()).test(3): " + positiveOdd.test(3));
// => positive.and(even.negate()).test(3): true
System.out.println("positive.and(even.negate()).test(4): " + positiveOdd.test(4));
// => positive.and(even.negate()).test(4): false
System.out.println("positive.and(even.negate()).test(-3): " + positiveOdd.test(-3));
// => positive.and(even.negate()).test(-3): false
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.function.Predicate#negate}}

## 参见

- {{Jref java.util.function.Predicate#and}} —— 短路逻辑与
- {{Jref java.util.function.Predicate#or}} —— 短路逻辑或
- {{Jref java.util.function.Predicate#isEqual}} —— 相等判断谓词
- [`Predicate`](../index.md) —— 这个类型的全部成员
