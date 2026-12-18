---
title: or()
compat: java.util.function.LongPredicate#or
---

# or()

```java
public LongPredicate or(java.util.function.LongPredicate other)
```

## 描述

返回一个新的 `LongPredicate`，表示当前判断与 `other` 的**短路逻辑或**：当前判断为 `true` 时，不再求值 `other`。

对某个 `long` 值求值时，组合判断先调用当前判断：结果为 `true` 就直接返回 `true`，`other` 不会被求值；当前判断为 `false` 时才调用 `other` 并返回其结果。

求值过程中任一判断抛出的异常都会原样传给调用方；如果当前判断抛了异常，`other` 同样不会被求值。

## 参数

<dl class="api-list">
<dt><code>other</code></dt>
<dd>要与当前判断做逻辑或的另一个判断。调用 <code>or</code> 时即检查它是否非 <code>null</code>。</dd>
</dl>

## 返回值

返回一个**新的**组合 `LongPredicate`，当前判断本身不受影响；其 `test` 返回当前判断与 `other` 的短路逻辑或结果。

## 异常

| 情况 | 抛出的异常 |
|---|---|
| `other` 为 `null` | `NullPointerException` |

## 示例

<!-- doctest java/util/function/LongPredicate/LongPredicateBasics.java#or-basic -->
```java
LongPredicate negative = value -> value < 0;
LongPredicate zero = value -> value == 0;
LongPredicate nonPositive = negative.or(zero);
System.out.println("or.test(-3L): " + nonPositive.test(-3L));
// => or.test(-3L): true
System.out.println("or.test(0L): " + nonPositive.test(0L));
// => or.test(0L): true
System.out.println("or.test(3000000000L): " + nonPositive.test(3000000000L));
// => or.test(3000000000L): false
```
<!-- /doctest -->

短路行为可以通过记录 `other` 的调用次数来观察：左侧已经是 `true` 时，右侧一次也不会被调用。

<!-- doctest java/util/function/LongPredicate/LongPredicateBasics.java#or-short-circuit -->
```java
final int[] orCalls = {0};
LongPredicate orCounting = value -> {
    orCalls[0]++;
    return value < 0;
};
LongPredicate alwaysTrue = value -> true;
LongPredicate orComposed = alwaysTrue.or(orCounting);
System.out.println("or 短路结果: " + orComposed.test(2L) + "，右侧调用次数: " + orCalls[0]);
// => or 短路结果: true，右侧调用次数: 0
```
<!-- /doctest -->

<!-- doctest java/util/function/LongPredicate/LongPredicateBasics.java#or-null -->
```java
LongPredicate nonNullOr = value -> value > 0;
try {
    nonNullOr.or(null);
} catch (NullPointerException e) {
    System.out.println("or(null) 抛出: " + e.getClass().getSimpleName());
// => or(null) 抛出: NullPointerException
}
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.function.LongPredicate#or}}

## 参见

- {{Jref java.util.function.LongPredicate#and}} —— 短路逻辑与
- {{Jref java.util.function.LongPredicate#negate}} —— 结果取反
- {{Jref java.util.function.LongPredicate#test}} —— 单个判断本身
- [`LongPredicate`](../index.md) —— 这个接口的全部成员
