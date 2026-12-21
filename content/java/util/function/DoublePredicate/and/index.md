---
title: and()
compat: java.util.function.DoublePredicate#and
---

# and()

```java
public DoublePredicate and(java.util.function.DoublePredicate other)
```

## 描述

返回一个新的 `DoublePredicate`，表示当前判断与 `other` 的**短路逻辑与**：当前判断为 `false` 时，不再求值 `other`。

对某个 `double` 值求值时，组合判断先调用当前判断：结果为 `false` 就直接返回 `false`，`other` 不会被求值；当前判断为 `true` 时才调用 `other` 并返回其结果。

求值过程中任一判断抛出的异常都会原样传给调用方；如果当前判断抛了异常，`other` 同样不会被求值。

## 参数

<dl class="api-list">
<dt><code>other</code></dt>
<dd>要与当前判断做逻辑与的另一个判断。调用 <code>and</code> 时即检查它是否非 <code>null</code>。</dd>
</dl>

## 返回值

返回一个**新的**组合 `DoublePredicate`，当前判断本身不受影响；其 `test` 返回当前判断与 `other` 的短路逻辑与结果。

## 异常

| 情况 | 抛出的异常 |
|---|---|
| `other` 为 `null` | `NullPointerException` |

## 示例

<!-- doctest java/util/function/DoublePredicate/DoublePredicateBasics.java#and-basic -->
```java
DoublePredicate positive = value -> value > 0.0;
DoublePredicate belowTen = value -> value < 10.0;
DoublePredicate positiveBelowTen = positive.and(belowTen);
System.out.println("and.test(5.5): " + positiveBelowTen.test(5.5));
// => and.test(5.5): true
System.out.println("and.test(12.0): " + positiveBelowTen.test(12.0));
// => and.test(12.0): false
System.out.println("and.test(-3.0): " + positiveBelowTen.test(-3.0));
// => and.test(-3.0): false
```
<!-- /doctest -->

短路行为可以通过记录 `other` 的调用次数来观察：左侧已经是 `false` 时，右侧一次也不会被调用。

<!-- doctest java/util/function/DoublePredicate/DoublePredicateBasics.java#and-short-circuit -->
```java
final int[] calls = {0};
DoublePredicate counting = value -> {
    calls[0]++;
    return value < 10.0;
};
DoublePredicate alwaysFalse = value -> false;
DoublePredicate andComposed = alwaysFalse.and(counting);
System.out.println("and 短路结果: " + andComposed.test(5.0) + "，右侧调用次数: " + calls[0]);
// => and 短路结果: false，右侧调用次数: 0
```
<!-- /doctest -->

<!-- doctest java/util/function/DoublePredicate/DoublePredicateBasics.java#and-null -->
```java
DoublePredicate nonNull = value -> value > 0.0;
try {
    nonNull.and(null);
} catch (NullPointerException e) {
    System.out.println("and(null) 抛出: " + e.getClass().getSimpleName());
// => and(null) 抛出: NullPointerException
}
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.function.DoublePredicate#and}}

## 参见

- {{Jref java.util.function.DoublePredicate#or}} —— 短路逻辑或
- {{Jref java.util.function.DoublePredicate#negate}} —— 结果取反
- {{Jref java.util.function.DoublePredicate#test}} —— 单个判断本身
- [`DoublePredicate`](../index.md) —— 这个接口的全部成员
