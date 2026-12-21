---
title: test()
compat: java.util.function.DoublePredicate#test
---

# test()

```java
public abstract boolean test(double value)
```

## 描述

判断给定的 `double` 值是否满足本判断条件。

`test` 是 `DoublePredicate` 唯一的抽象方法（函数式方法），写 lambda 如 `value -> value > 0.0` 就是在实现这个方法。

## 参数

<dl class="api-list">
<dt><code>value</code></dt>
<dd>要判断的 <code>double</code> 值。可能是 <code>NaN</code>、正负无穷或 <code>-0.0</code>，是否算满足条件由实现决定。</dd>
</dl>

## 返回值

返回 `boolean`：`value` 满足条件时为 `true`，否则为 `false`。什么算满足条件由实现决定，接口本身不限制输入范围；实现中抛出的异常会原样传给调用方。

## 示例

<!-- doctest java/util/function/DoublePredicate/DoublePredicateBasics.java#test-basic -->
```java
DoublePredicate isEvenInteger = value -> value == Math.rint(value) && Math.abs(value % 2.0) == 0.0;
System.out.println("isEvenInteger.test(4.0): " + isEvenInteger.test(4.0));
// => isEvenInteger.test(4.0): true
System.out.println("isEvenInteger.test(4.5): " + isEvenInteger.test(4.5));
// => isEvenInteger.test(4.5): false
System.out.println("isEvenInteger.test(3.0): " + isEvenInteger.test(3.0));
// => isEvenInteger.test(3.0): false
```
<!-- /doctest -->

`double` 的边界值如 `-0.0`、`NaN` 和无穷大原样传给判断实现，按普通的 `double` 比较规则处理（例如 `-0.0 == 0.0` 为 `true`，`NaN` 与任何值比较都为 `false`）。

<!-- doctest java/util/function/DoublePredicate/DoublePredicateBasics.java#test-special-values -->
```java
DoublePredicate isZero = value -> value == 0.0;
System.out.println("isZero.test(0.0): " + isZero.test(0.0));
// => isZero.test(0.0): true
System.out.println("isZero.test(-0.0): " + isZero.test(-0.0));
// => isZero.test(-0.0): true
System.out.println("isZero.test(Double.NaN): " + isZero.test(Double.NaN));
// => isZero.test(Double.NaN): false
System.out.println("isZero.test(Double.POSITIVE_INFINITY): " + isZero.test(Double.POSITIVE_INFINITY));
// => isZero.test(Double.POSITIVE_INFINITY): false
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.function.DoublePredicate#test}}

## 参见

- {{Jref java.util.function.DoublePredicate#and}} —— 把两个判断做短路逻辑与
- {{Jref java.util.function.DoublePredicate#negate}} —— 把判断结果取反
- {{Jref java.util.function.DoublePredicate#or}} —— 把两个判断做短路逻辑或
- [`DoublePredicate`](../index.md) —— 这个接口的全部成员
