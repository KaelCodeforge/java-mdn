---
title: and()
compat: java.util.function.Predicate#and
---

# and()

```java
public Predicate<T> and(java.util.function.Predicate<? super T> other)
```

## 描述

`Predicate` 的 `and` 返回一个**组合谓词**，表示当前谓词与另一个谓词的**短路逻辑与**：当前谓词为 `false` 时不再评估另一个谓词。

两个谓词中任意一个在求值时抛出异常，异常都会原样传递给调用方；如果当前谓词抛出异常，`other` 不会被评估。

## 参数

<dl class="api-list">
<dt><code>other</code></dt>
<dd>要与当前谓词做逻辑与的谓词，类型为 <code>Predicate&lt;? super T&gt;</code>，即可以接受 <code>T</code> 或其父类型的谓词。</dd>
</dl>

## 返回值

返回一个新的组合谓词 `Predicate<T>`（不是当前对象本身）。对它调用 `test(t)` 时：先调用当前谓词的 `test(t)`，结果为 `false` 就直接返回 `false`、不调用 `other`；当前谓词为 `true` 时才调用 `other.test(t)`，并返回其结果。

## 异常

| 情况 | 抛出的异常 |
|---|---|
| `other` 为 `null` | `NullPointerException` |
| 求值过程中当前谓词或 `other` 自身抛出异常 | 原样传出给调用方；当前谓词先抛出时 `other` 不会被调用 |

## 示例

**基本组合**

<!-- doctest java/util/function/Predicate/PredicateBasics.java#and-basic -->
```java
Predicate<Integer> andPositive = n -> n > 0;
Predicate<Integer> andEven = n -> n % 2 == 0;
Predicate<Integer> positiveEven = andPositive.and(andEven);
System.out.println("and.test(4): " + positiveEven.test(4));
// => and.test(4): true
System.out.println("and.test(3): " + positiveEven.test(3));
// => and.test(3): false
System.out.println("and.test(-2): " + positiveEven.test(-2));
// => and.test(-2): false
```
<!-- /doctest -->

**短路：左侧为 false 时不评估右侧**

<!-- doctest java/util/function/Predicate/PredicateBasics.java#and-short-circuit -->
```java
final int[] calls = {0};
Predicate<Integer> counting = n -> {
    calls[0]++;
    return n % 2 == 0;
};
Predicate<Integer> alwaysFalse = n -> false;
Predicate<Integer> leftFalse = alwaysFalse.and(counting);
System.out.println("左侧为 false 时结果: " + leftFalse.test(2) + "，右侧调用次数: " + calls[0]);
// => 左侧为 false 时结果: false，右侧调用次数: 0
Predicate<Integer> alwaysTrue = n -> true;
final int[] calls2 = {0};
Predicate<Integer> counting2 = n -> {
    calls2[0]++;
    return n > 0;
};
Predicate<Integer> leftTrue = alwaysTrue.and(counting2);
System.out.println("左侧为 true 时结果: " + leftTrue.test(2) + "，右侧调用次数: " + calls2[0]);
// => 左侧为 true 时结果: true，右侧调用次数: 1
```
<!-- /doctest -->

**`other` 为 null 时抛异常**

<!-- doctest java/util/function/Predicate/PredicateBasics.java#and-null -->
```java
Predicate<Integer> positiveForNull = n -> n > 0;
try {
    positiveForNull.and(null);
} catch (NullPointerException e) {
    System.out.println("and(null) 抛出: " + e.getClass().getSimpleName());
// => and(null) 抛出: NullPointerException
}
```
<!-- /doctest -->

**异常传递与短路**

<!-- doctest java/util/function/Predicate/PredicateBasics.java#and-exception -->
```java
Predicate<String> boom = s -> {
    throw new IllegalStateException("右侧出错");
};
Predicate<String> alwaysTrueStr = s -> true;
try {
    alwaysTrueStr.and(boom).test("x");
} catch (IllegalStateException e) {
    System.out.println("右侧抛出的异常原样传递: " + e.getClass().getSimpleName() + ": " + e.getMessage());
// => 右侧抛出的异常原样传递: IllegalStateException: 右侧出错
}
final int[] rightCalls = {0};
Predicate<String> leftBoom = s -> {
    throw new IllegalStateException("左侧出错");
};
Predicate<String> rightCounting = s -> {
    rightCalls[0]++;
    return true;
};
try {
    leftBoom.and(rightCounting).test("x");
} catch (IllegalStateException e) {
    System.out.println("左侧抛异常原样传递: " + e.getMessage() + "，右侧调用次数: " + rightCalls[0]);
// => 左侧抛异常原样传递: 左侧出错，右侧调用次数: 0
}
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.function.Predicate#and}}

## 参见

- {{Jref java.util.function.Predicate#or}} —— 短路逻辑或
- {{Jref java.util.function.Predicate#negate}} —— 结果取反
- {{Jref java.util.function.Predicate#test}} —— 组合里调用的求值方法
- [`Predicate`](../index.md) —— 这个类型的全部成员
