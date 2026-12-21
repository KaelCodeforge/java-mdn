---
title: or()
compat: java.util.function.Predicate#or
---

# or()

```java
public Predicate<T> or(java.util.function.Predicate<? super T> other)
```

## 描述

`Predicate` 的 `or` 返回一个**组合谓词**，表示当前谓词与另一个谓词的**短路逻辑或**：当前谓词为 `true` 时不再评估另一个谓词。

两个谓词中任意一个在求值时抛出异常，异常都会原样传递给调用方；如果当前谓词抛出异常，`other` 不会被评估。

## 参数

<dl class="api-list">
<dt><code>other</code></dt>
<dd>要与当前谓词做逻辑或的谓词，类型为 <code>Predicate&lt;? super T&gt;</code>，即可以接受 <code>T</code> 或其父类型的谓词。</dd>
</dl>

## 返回值

返回一个新的组合谓词 `Predicate<T>`（不是当前对象本身）。对它调用 `test(t)` 时：先调用当前谓词的 `test(t)`，结果为 `true` 就直接返回 `true`、不调用 `other`；当前谓词为 `false` 时才调用 `other.test(t)`，并返回其结果。

## 异常

| 情况 | 抛出的异常 |
|---|---|
| `other` 为 `null` | `NullPointerException` |
| 求值过程中当前谓词或 `other` 自身抛出异常 | 原样传出给调用方；当前谓词先抛出时 `other` 不会被调用 |

## 示例

**基本组合**

<!-- doctest java/util/function/Predicate/PredicateBasics.java#or-basic -->
```java
Predicate<Integer> negative = n -> n < 0;
Predicate<Integer> zero = n -> n == 0;
Predicate<Integer> nonPositive = negative.or(zero);
System.out.println("or.test(-3): " + nonPositive.test(-3));
// => or.test(-3): true
System.out.println("or.test(0): " + nonPositive.test(0));
// => or.test(0): true
System.out.println("or.test(3): " + nonPositive.test(3));
// => or.test(3): false
```
<!-- /doctest -->

**短路：左侧为 true 时不评估右侧**

<!-- doctest java/util/function/Predicate/PredicateBasics.java#or-short-circuit -->
```java
final int[] orCalls = {0};
Predicate<Integer> orCounting = n -> {
    orCalls[0]++;
    return n < 0;
};
Predicate<Integer> alwaysTrueOr = n -> true;
Predicate<Integer> leftTrueOr = alwaysTrueOr.or(orCounting);
System.out.println("左侧为 true 时结果: " + leftTrueOr.test(5) + "，右侧调用次数: " + orCalls[0]);
// => 左侧为 true 时结果: true，右侧调用次数: 0
final int[] orCalls2 = {0};
Predicate<Integer> orCounting2 = n -> {
    orCalls2[0]++;
    return n < 0;
};
Predicate<Integer> alwaysFalseOr = n -> false;
Predicate<Integer> leftFalseOr = alwaysFalseOr.or(orCounting2);
System.out.println("左侧为 false 时结果: " + leftFalseOr.test(5) + "，右侧调用次数: " + orCalls2[0]);
// => 左侧为 false 时结果: false，右侧调用次数: 1
```
<!-- /doctest -->

**`other` 为 null 时抛异常**

<!-- doctest java/util/function/Predicate/PredicateBasics.java#or-null -->
```java
Predicate<Integer> negativeForNull = n -> n < 0;
try {
    negativeForNull.or(null);
} catch (NullPointerException e) {
    System.out.println("or(null) 抛出: " + e.getClass().getSimpleName());
// => or(null) 抛出: NullPointerException
}
```
<!-- /doctest -->

**异常传递与短路**

<!-- doctest java/util/function/Predicate/PredicateBasics.java#or-exception -->
```java
final int[] orRightCalls = {0};
Predicate<String> orLeftBoom = s -> {
    throw new IllegalStateException("左侧出错");
};
Predicate<String> orRightCounting = s -> {
    orRightCalls[0]++;
    return true;
};
try {
    orLeftBoom.or(orRightCounting).test("x");
} catch (IllegalStateException e) {
    System.out.println("左侧抛异常原样传递: " + e.getMessage() + "，右侧调用次数: " + orRightCalls[0]);
// => 左侧抛异常原样传递: 左侧出错，右侧调用次数: 0
}
Predicate<String> orBoom = s -> {
    throw new IllegalStateException("右侧出错");
};
Predicate<String> orAlwaysFalse = s -> false;
try {
    orAlwaysFalse.or(orBoom).test("x");
} catch (IllegalStateException e) {
    System.out.println("右侧抛出的异常原样传递: " + e.getClass().getSimpleName() + ": " + e.getMessage());
// => 右侧抛出的异常原样传递: IllegalStateException: 右侧出错
}
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.function.Predicate#or}}

## 参见

- {{Jref java.util.function.Predicate#and}} —— 短路逻辑与
- {{Jref java.util.function.Predicate#negate}} —— 结果取反
- {{Jref java.util.function.Predicate#test}} —— 组合里调用的求值方法
- [`Predicate`](../index.md) —— 这个类型的全部成员
