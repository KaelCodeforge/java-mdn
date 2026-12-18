---
title: and()
compat: java.util.function.BiPredicate#and
---

# and()

```java
public BiPredicate<T, U> and(java.util.function.BiPredicate<? super T, ? super U> other)
```

## 描述

返回一个新的 `BiPredicate`，表示当前判断与 `other` 的**短路逻辑与**：当前判断为 `false` 时，不再求值 `other`。对某组参数求值时，组合判断先调用当前判断：结果为 `false` 就直接返回 `false`，`other` 不会被求值；当前判断为 `true` 时才调用 `other` 并返回其结果。求值过程中任一判断抛出的异常都会原样传给调用方；如果当前判断抛了异常，`other` 同样不会被求值。

## 参数

<dl class="api-list">
<dt><code>other</code></dt>
<dd>要与当前判断做逻辑与的另一个判断。两个参数类型用 <code>? super</code> 声明，所以能接受参数类型更宽（是 <code>T</code>、<code>U</code> 父类型）的判断。调用 <code>and</code> 时即检查它是否非 <code>null</code>。</dd>
</dl>

## 返回值

返回一个**新的**组合 `BiPredicate`，当前判断本身不受影响。

## 异常

| 情况 | 抛出的异常 |
|---|---|
| `other` 为 `null` | `NullPointerException` |

## 示例

<!-- doctest java/util/function/BiPredicate/BiPredicateBasics.java#and-basic -->
```java
BiPredicate<Integer, Integer> greater = (first, second) -> first > second;
BiPredicate<Integer, Integer> evenSum = (first, second) -> (first + second) % 2 == 0;
BiPredicate<Integer, Integer> greaterAndEvenSum = greater.and(evenSum);
System.out.println("and.test(5, 3): " + greaterAndEvenSum.test(5, 3));
// => and.test(5, 3): true
System.out.println("and.test(5, 4): " + greaterAndEvenSum.test(5, 4));
// => and.test(5, 4): false
System.out.println("and.test(2, 5): " + greaterAndEvenSum.test(2, 5));
// => and.test(2, 5): false
```
<!-- /doctest -->

短路行为可以通过记录 `other` 的调用次数来观察：左侧已经是 `false` 时，右侧一次也不会被调用。

<!-- doctest java/util/function/BiPredicate/BiPredicateBasics.java#and-short-circuit -->
```java
final int[] calls = {0};
BiPredicate<String, String> counting = (first, second) -> {
    calls[0]++;
    return first.length() == second.length();
};
BiPredicate<String, String> alwaysFalse = (first, second) -> false;
BiPredicate<String, String> andComposed = alwaysFalse.and(counting);
System.out.println("and 短路结果: " + andComposed.test("cat", "dog") + "，右侧调用次数: " + calls[0]);
// => and 短路结果: false，右侧调用次数: 0
```
<!-- /doctest -->

<!-- doctest java/util/function/BiPredicate/BiPredicateBasics.java#and-null -->
```java
BiPredicate<String, String> nonNull = (first, second) -> true;
try {
    nonNull.and(null);
} catch (NullPointerException e) {
    System.out.println("and(null) 抛出: " + e.getClass().getSimpleName());
// => and(null) 抛出: NullPointerException
}
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.function.BiPredicate#and}}

## 参见

- {{Jref java.util.function.BiPredicate#or}} —— 短路逻辑或
- {{Jref java.util.function.BiPredicate#negate}} —— 结果取反
- {{Jref java.util.function.BiPredicate#test}} —— 单个判断本身
- [`BiPredicate`](../index.md) —— 这个接口的全部成员
