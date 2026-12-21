---
title: and()
compat: java.util.function.IntPredicate#and
---

# and()

```java
public IntPredicate and(java.util.function.IntPredicate other)
```

## 描述

返回一个新的 `IntPredicate`，表示当前判断与 `other` 的**短路逻辑与**：当前判断为 `false` 时，不再求值 `other`。

对某个 `int` 值求值时，组合判断先调用当前判断：结果为 `false` 就直接返回 `false`，`other` 不会被求值；当前判断为 `true` 时才调用 `other` 并返回其结果。

求值过程中任一判断抛出的异常都会原样传给调用方；如果当前判断抛了异常，`other` 同样不会被求值。

## 参数

<dl class="api-list">
<dt><code>other</code></dt>
<dd>要与当前判断做逻辑与的另一个判断。调用 <code>and</code> 时即检查它是否非 <code>null</code>。</dd>
</dl>

## 返回值

返回一个**新的**组合 `IntPredicate`，当前判断本身不受影响；其 `test` 返回当前判断与 `other` 的短路逻辑与结果。

## 异常

| 情况 | 抛出的异常 |
|---|---|
| `other` 为 `null` | `NullPointerException` |

## 示例

<!-- doctest java/util/function/IntPredicate/IntPredicateBasics.java#and-basic -->
```java
IntPredicate positive = value -> value > 0;
IntPredicate even = value -> value % 2 == 0;
IntPredicate positiveEven = positive.and(even);
System.out.println("and.test(4): " + positiveEven.test(4));
// => and.test(4): true
System.out.println("and.test(3): " + positiveEven.test(3));
// => and.test(3): false
System.out.println("and.test(-2): " + positiveEven.test(-2));
// => and.test(-2): false
```
<!-- /doctest -->

短路行为可以通过记录 `other` 的调用次数来观察：左侧已经是 `false` 时，右侧一次也不会被调用。

<!-- doctest java/util/function/IntPredicate/IntPredicateBasics.java#and-short-circuit -->
```java
final int[] calls = {0};
IntPredicate counting = value -> {
    calls[0]++;
    return value % 2 == 0;
};
IntPredicate alwaysFalse = value -> false;
IntPredicate andComposed = alwaysFalse.and(counting);
System.out.println("and 短路结果: " + andComposed.test(2) + "，右侧调用次数: " + calls[0]);
// => and 短路结果: false，右侧调用次数: 0
```
<!-- /doctest -->

<!-- doctest java/util/function/IntPredicate/IntPredicateBasics.java#and-null -->
```java
IntPredicate nonNull = value -> value > 0;
try {
    nonNull.and(null);
} catch (NullPointerException e) {
    System.out.println("and(null) 抛出: " + e.getClass().getSimpleName());
// => and(null) 抛出: NullPointerException
}
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.function.IntPredicate#and}}

## 参见

- {{Jref java.util.function.IntPredicate#or}} —— 短路逻辑或
- {{Jref java.util.function.IntPredicate#negate}} —— 结果取反
- {{Jref java.util.function.IntPredicate#test}} —— 单个判断本身
- [`IntPredicate`](../index.md) —— 这个接口的全部成员
