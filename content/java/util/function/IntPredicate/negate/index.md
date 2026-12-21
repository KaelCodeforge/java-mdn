---
title: negate()
compat: java.util.function.IntPredicate#negate
---

# negate()

```java
public IntPredicate negate()
```

## 描述

返回一个新的 `IntPredicate`，其判断结果与当前判断**正好相反**：对任意 `int` 值，原判断为 `true` 时得 `false`，原判断为 `false` 时得 `true`。

当前判断抛出的异常不会被吞掉，会在求值新判断时原样传给调用方。

## 返回值

返回一个**新的** `IntPredicate`，当前判断本身不受影响；对任意 `int` 值，新判断的 `test` 返回 `!当前判断.test(值)`。

## 示例

<!-- doctest java/util/function/IntPredicate/IntPredicateBasics.java#negate-basic -->
```java
IntPredicate isEvenNegate = value -> value % 2 == 0;
IntPredicate isOdd = isEvenNegate.negate();
System.out.println("原判断(4): " + isEvenNegate.test(4) + "，取反(4): " + isOdd.test(4));
// => 原判断(4): true，取反(4): false
System.out.println("原判断(3): " + isEvenNegate.test(3) + "，取反(3): " + isOdd.test(3));
// => 原判断(3): false，取反(3): true
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.function.IntPredicate#negate}}

## 参见

- {{Jref java.util.function.IntPredicate#and}} —— 短路逻辑与
- {{Jref java.util.function.IntPredicate#or}} —— 短路逻辑或
- {{Jref java.util.function.IntPredicate#test}} —— 单个判断本身
- [`IntPredicate`](../index.md) —— 这个接口的全部成员
