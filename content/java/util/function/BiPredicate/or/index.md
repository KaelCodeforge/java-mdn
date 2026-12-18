---
title: or()
compat: java.util.function.BiPredicate#or
---

# or()

```java
public BiPredicate<T, U> or(java.util.function.BiPredicate<? super T, ? super U> other)
```

## 描述

返回一个新的 `BiPredicate`，表示当前判断与 `other` 的**短路逻辑或**：当前判断为 `true` 时，不再求值 `other`。

对某组参数求值时，组合判断先调用当前判断：结果为 `true` 就直接返回 `true`，`other` 不会被求值；当前判断为 `false` 时才调用 `other` 并返回其结果。

求值过程中任一判断抛出的异常都会原样传给调用方；如果当前判断抛了异常，`other` 同样不会被求值。

## 参数

<dl class="api-list">
<dt><code>other</code></dt>
<dd>要与当前判断做逻辑或的另一个判断。两个参数类型用 <code>? super</code> 声明，所以能接受参数类型更宽（是 <code>T</code>、<code>U</code> 父类型）的判断。调用 <code>or</code> 时即检查它是否非 <code>null</code>。</dd>
</dl>

## 返回值

返回一个**新的**组合 `BiPredicate`，当前判断本身不受影响；其 `test` 返回当前判断与 `other` 的短路逻辑或结果。

## 异常

| 情况 | 抛出的异常 |
|---|---|
| `other` 为 `null` | `NullPointerException` |

## 示例

<!-- doctest java/util/function/BiPredicate/BiPredicateBasics.java#or-basic -->
```java
BiPredicate<Integer, Integer> hasNegative = (first, second) -> first < 0 || second < 0;
BiPredicate<Integer, Integer> bothZero = (first, second) -> first == 0 && second == 0;
BiPredicate<Integer, Integer> negativeOrBothZero = hasNegative.or(bothZero);
System.out.println("or.test(1, -2): " + negativeOrBothZero.test(1, -2));
// => or.test(1, -2): true
System.out.println("or.test(0, 0): " + negativeOrBothZero.test(0, 0));
// => or.test(0, 0): true
System.out.println("or.test(1, 2): " + negativeOrBothZero.test(1, 2));
// => or.test(1, 2): false
```
<!-- /doctest -->

短路行为可以通过记录 `other` 的调用次数来观察：左侧已经是 `true` 时，右侧一次也不会被调用。

<!-- doctest java/util/function/BiPredicate/BiPredicateBasics.java#or-short-circuit -->
```java
final int[] orCalls = {0};
BiPredicate<String, String> orCounting = (first, second) -> {
    orCalls[0]++;
    return first.isEmpty();
};
BiPredicate<String, String> alwaysTrue = (first, second) -> true;
BiPredicate<String, String> orComposed = alwaysTrue.or(orCounting);
System.out.println("or 短路结果: " + orComposed.test("x", "y") + "，右侧调用次数: " + orCalls[0]);
// => or 短路结果: true，右侧调用次数: 0
```
<!-- /doctest -->

<!-- doctest java/util/function/BiPredicate/BiPredicateBasics.java#or-null -->
```java
BiPredicate<String, String> nonNullOr = (first, second) -> true;
try {
    nonNullOr.or(null);
} catch (NullPointerException e) {
    System.out.println("or(null) 抛出: " + e.getClass().getSimpleName());
// => or(null) 抛出: NullPointerException
}
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.function.BiPredicate#or}}

## 参见

- {{Jref java.util.function.BiPredicate#and}} —— 短路逻辑与
- {{Jref java.util.function.BiPredicate#negate}} —— 结果取反
- {{Jref java.util.function.BiPredicate#test}} —— 单个判断本身
- [`BiPredicate`](../index.md) —— 这个接口的全部成员
