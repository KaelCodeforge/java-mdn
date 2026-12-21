---
title: or()
compat: java.util.function.IntPredicate#or
---

# or()

```java
public IntPredicate or(java.util.function.IntPredicate other)
```

## 描述

返回一个新的 `IntPredicate`，表示当前判断与 `other` 的**短路逻辑或**：当前判断为 `true` 时，不再求值 `other`。

对某个 `int` 值求值时，组合判断先调用当前判断：结果为 `true` 就直接返回 `true`，`other` 不会被求值；当前判断为 `false` 时才调用 `other` 并返回其结果。

求值过程中任一判断抛出的异常都会原样传给调用方；如果当前判断抛了异常，`other` 同样不会被求值。

## 参数

<dl class="api-list">
<dt><code>other</code></dt>
<dd>要与当前判断做逻辑或的另一个判断。调用 <code>or</code> 时即检查它是否非 <code>null</code>。</dd>
</dl>

## 返回值

返回一个**新的**组合 `IntPredicate`，当前判断本身不受影响；其 `test` 返回当前判断与 `other` 的短路逻辑或结果。

## 异常

| 情况 | 抛出的异常 |
|---|---|
| `other` 为 `null` | `NullPointerException` |

## 示例

<!-- doctest java/util/function/IntPredicate/IntPredicateBasics.java#or-basic -->
```java
IntPredicate negative = value -> value < 0;
IntPredicate zero = value -> value == 0;
IntPredicate nonPositive = negative.or(zero);
System.out.println("or.test(-3): " + nonPositive.test(-3));
// => or.test(-3): true
System.out.println("or.test(0): " + nonPositive.test(0));
// => or.test(0): true
System.out.println("or.test(3): " + nonPositive.test(3));
// => or.test(3): false
```
<!-- /doctest -->

短路行为可以通过记录 `other` 的调用次数来观察：左侧已经是 `true` 时，右侧一次也不会被调用。

<!-- doctest java/util/function/IntPredicate/IntPredicateBasics.java#or-short-circuit -->
```java
final int[] orCalls = {0};
IntPredicate orCounting = value -> {
    orCalls[0]++;
    return value < 0;
};
IntPredicate alwaysTrue = value -> true;
IntPredicate orComposed = alwaysTrue.or(orCounting);
System.out.println("or 短路结果: " + orComposed.test(2) + "，右侧调用次数: " + orCalls[0]);
// => or 短路结果: true，右侧调用次数: 0
```
<!-- /doctest -->

<!-- doctest java/util/function/IntPredicate/IntPredicateBasics.java#or-null -->
```java
IntPredicate nonNullOr = value -> value > 0;
try {
    nonNullOr.or(null);
} catch (NullPointerException e) {
    System.out.println("or(null) 抛出: " + e.getClass().getSimpleName());
// => or(null) 抛出: NullPointerException
}
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.function.IntPredicate#or}}

## 参见

- {{Jref java.util.function.IntPredicate#and}} —— 短路逻辑与
- {{Jref java.util.function.IntPredicate#negate}} —— 结果取反
- {{Jref java.util.function.IntPredicate#test}} —— 单个判断本身
- [`IntPredicate`](../index.md) —— 这个接口的全部成员
