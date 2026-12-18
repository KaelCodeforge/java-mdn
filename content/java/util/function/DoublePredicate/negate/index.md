---
title: negate()
compat: java.util.function.DoublePredicate#negate
---

# negate()

```java
public DoublePredicate negate()
```

## 描述

返回一个新的 `DoublePredicate`，其判断结果与当前判断**正好相反**：对任意 `double` 值，原判断为 `true` 时得 `false`，原判断为 `false` 时得 `true`。

当前判断抛出的异常不会被吞掉，会在求值新判断时原样传给调用方。

## 返回值

返回一个**新的** `DoublePredicate`，当前判断本身不受影响；对任意 `double` 值，新判断的 `test` 返回 `!当前判断.test(值)`。

## 示例

<!-- doctest java/util/function/DoublePredicate/DoublePredicateBasics.java#negate-basic -->
```java
DoublePredicate isEvenNegate = value -> value == Math.rint(value) && Math.abs(value % 2.0) == 0.0;
DoublePredicate isNotEven = isEvenNegate.negate();
System.out.println("原判断(4.0): " + isEvenNegate.test(4.0) + "，取反(4.0): " + isNotEven.test(4.0));
// => 原判断(4.0): true，取反(4.0): false
System.out.println("原判断(3.0): " + isEvenNegate.test(3.0) + "，取反(3.0): " + isNotEven.test(3.0));
// => 原判断(3.0): false，取反(3.0): true
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.function.DoublePredicate#negate}}

## 参见

- {{Jref java.util.function.DoublePredicate#and}} —— 短路逻辑与
- {{Jref java.util.function.DoublePredicate#or}} —— 短路逻辑或
- {{Jref java.util.function.DoublePredicate#test}} —— 单个判断本身
- [`DoublePredicate`](../index.md) —— 这个接口的全部成员
