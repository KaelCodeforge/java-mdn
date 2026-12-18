---
title: negate()
compat: java.util.function.LongPredicate#negate
---

# negate()

```java
public LongPredicate negate()
```

## 描述

返回一个新的 `LongPredicate`，其判断结果与当前判断**正好相反**：对任意 `long` 值，原判断为 `true` 时得 `false`，原判断为 `false` 时得 `true`。

当前判断抛出的异常不会被吞掉，会在求值新判断时原样传给调用方。

## 返回值

返回一个**新的** `LongPredicate`，当前判断本身不受影响；对任意 `long` 值，新判断的 `test` 返回 `!当前判断.test(值)`。

## 示例

<!-- doctest java/util/function/LongPredicate/LongPredicateBasics.java#negate-basic -->
```java
LongPredicate isEvenNegate = value -> value % 2 == 0;
LongPredicate isOdd = isEvenNegate.negate();
System.out.println("原判断(4L): " + isEvenNegate.test(4L) + "，取反(4L): " + isOdd.test(4L));
// => 原判断(4L): true，取反(4L): false
System.out.println("原判断(3000000001L): " + isEvenNegate.test(3000000001L) + "，取反: " + isOdd.test(3000000001L));
// => 原判断(3000000001L): false，取反: true
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.function.LongPredicate#negate}}

## 参见

- {{Jref java.util.function.LongPredicate#and}} —— 短路逻辑与
- {{Jref java.util.function.LongPredicate#or}} —— 短路逻辑或
- {{Jref java.util.function.LongPredicate#test}} —— 单个判断本身
- [`LongPredicate`](../index.md) —— 这个接口的全部成员
