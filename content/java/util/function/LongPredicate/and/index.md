---
title: and()
compat: java.util.function.LongPredicate#and
---

# and()

```java
public LongPredicate and(java.util.function.LongPredicate other)
```

## 描述

返回一个新的 `LongPredicate`，表示当前判断与 `other` 的**短路逻辑与**：当前判断为 `false` 时，不再求值 `other`。

对某个 `long` 值求值时，组合判断先调用当前判断：结果为 `false` 就直接返回 `false`，`other` 不会被求值；当前判断为 `true` 时才调用 `other` 并返回其结果。

求值过程中任一判断抛出的异常都会原样传给调用方；如果当前判断抛了异常，`other` 同样不会被求值。

## 参数

<dl class="api-list">
<dt><code>other</code></dt>
<dd>要与当前判断做逻辑与的另一个判断。调用 <code>and</code> 时即检查它是否非 <code>null</code>。</dd>
</dl>

## 返回值

返回一个**新的**组合 `LongPredicate`，当前判断本身不受影响；其 `test` 返回当前判断与 `other` 的短路逻辑与结果。

## 异常

| 情况 | 抛出的异常 |
|---|---|
| `other` 为 `null` | `NullPointerException` |

## 示例

<!-- doctest java/util/function/LongPredicate/LongPredicateBasics.java#and-basic -->
```java
LongPredicate positive = value -> value > 0;
LongPredicate even = value -> value % 2 == 0;
LongPredicate positiveEven = positive.and(even);
System.out.println("and.test(4L): " + positiveEven.test(4L));
// => and.test(4L): true
System.out.println("and.test(3000000001L): " + positiveEven.test(3000000001L));
// => and.test(3000000001L): false
System.out.println("and.test(-2L): " + positiveEven.test(-2L));
// => and.test(-2L): false
```
<!-- /doctest -->

短路行为可以通过记录 `other` 的调用次数来观察：左侧已经是 `false` 时，右侧一次也不会被调用。

<!-- doctest java/util/function/LongPredicate/LongPredicateBasics.java#and-short-circuit -->
```java
final int[] calls = {0};
LongPredicate counting = value -> {
    calls[0]++;
    return value % 2 == 0;
};
LongPredicate alwaysFalse = value -> false;
LongPredicate andComposed = alwaysFalse.and(counting);
System.out.println("and 短路结果: " + andComposed.test(2L) + "，右侧调用次数: " + calls[0]);
// => and 短路结果: false，右侧调用次数: 0
```
<!-- /doctest -->

<!-- doctest java/util/function/LongPredicate/LongPredicateBasics.java#and-null -->
```java
LongPredicate nonNull = value -> value > 0;
try {
    nonNull.and(null);
} catch (NullPointerException e) {
    System.out.println("and(null) 抛出: " + e.getClass().getSimpleName());
// => and(null) 抛出: NullPointerException
}
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.function.LongPredicate#and}}

## 参见

- {{Jref java.util.function.LongPredicate#or}} —— 短路逻辑或
- {{Jref java.util.function.LongPredicate#negate}} —— 结果取反
- {{Jref java.util.function.LongPredicate#test}} —— 单个判断本身
- [`LongPredicate`](../index.md) —— 这个接口的全部成员
