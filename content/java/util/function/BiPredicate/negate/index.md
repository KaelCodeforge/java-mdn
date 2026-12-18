---
title: negate()
compat: java.util.function.BiPredicate#negate
---

# negate()

```java
public BiPredicate<T, U> negate()
```

## 描述

返回一个新的 `BiPredicate`，其判断结果与当前判断**正好相反**：对任意一组参数，原判断为 `true` 时得 `false`，原判断为 `false` 时得 `true`。

当前判断抛出的异常不会被吞掉，会在求值新判断时原样传给调用方。

## 返回值

返回一个**新的** `BiPredicate`，当前判断本身不受影响；对任意一组参数，新判断的 `test` 返回 `!当前判断.test(参数)`。

## 示例

<!-- doctest java/util/function/BiPredicate/BiPredicateBasics.java#negate-basic -->
```java
BiPredicate<String, String> sameLengthNegate = (first, second) -> first.length() == second.length();
BiPredicate<String, String> differentLength = sameLengthNegate.negate();
System.out.println("原判断(\"cat\", \"dog\"): " + sameLengthNegate.test("cat", "dog")
        + "，取反: " + differentLength.test("cat", "dog"));
// => 原判断("cat", "dog"): true，取反: false
System.out.println("原判断(\"cat\", \"bird\"): " + sameLengthNegate.test("cat", "bird")
        + "，取反: " + differentLength.test("cat", "bird"));
// => 原判断("cat", "bird"): false，取反: true
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.function.BiPredicate#negate}}

## 参见

- {{Jref java.util.function.BiPredicate#and}} —— 短路逻辑与
- {{Jref java.util.function.BiPredicate#or}} —— 短路逻辑或
- {{Jref java.util.function.BiPredicate#test}} —— 单个判断本身
- [`BiPredicate`](../index.md) —— 这个接口的全部成员
