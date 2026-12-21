---
title: test()
compat: java.util.function.Predicate#test
---

# test()

```java
public abstract boolean test(T value)
```

## 描述

`Predicate` 的抽象方法 `test` 在给定参数上评估这个谓词：参数满足条件返回 `true`，否则返回 `false`。它是接口唯一的抽象方法，也就是函数式接口的函数式方法。

实现时通常用 lambda 表达式直接写出判断条件，例如 `Predicate<Integer> positive = n -> n > 0;`，也可以写成匿名子类或方法引用。

具体行为取决于实现，例如 `n -> n > 0` 对正数返回 `true`、对 0 和负数返回 `false`；`Predicate.isEqual(target)` 返回的谓词在参数与目标相等时返回 `true`。实现内部若对参数解引用而参数为 `null`，会由该实现抛出 `NullPointerException`。

## 参数

<dl class="api-list">
<dt><code>value</code></dt>
<dd>要判断的输入参数，类型为 <code>T</code>。</dd>
</dl>

## 返回值

返回 `boolean`：输入参数符合谓词定义的条件时返回 `true`，否则返回 `false`。

## 示例

**基本判断**

<!-- doctest java/util/function/Predicate/PredicateBasics.java#test-basic -->
```java
Predicate<Integer> positive = n -> n > 0;
System.out.println("test(5): " + positive.test(5));
// => test(5): true
System.out.println("test(0): " + positive.test(0));
// => test(0): false
System.out.println("test(-3): " + positive.test(-3));
// => test(-3): false
Predicate<String> startsWithA = s -> s.startsWith("A");
System.out.println("test(\"Apple\"): " + startsWithA.test("Apple"));
// => test("Apple"): true
System.out.println("test(\"banana\"): " + startsWithA.test("banana"));
// => test("banana"): false
```
<!-- /doctest -->

**参数为 null**

<!-- doctest java/util/function/Predicate/PredicateBasics.java#test-null -->
```java
Predicate<String> isNull = s -> s == null;
System.out.println("isNull.test(null): " + isNull.test(null));
// => isNull.test(null): true
System.out.println("startsWithA.test(null): ");
// => startsWithA.test(null): 
try {
    startsWithA.test(null);
} catch (NullPointerException e) {
    System.out.println("  lambda 内部解引用 null 抛出: " + e.getClass().getSimpleName());
// =>   lambda 内部解引用 null 抛出: NullPointerException
}
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.function.Predicate#test}}

## 参见

- {{Jref java.util.function.Predicate#and}} —— 用短路与组合两个谓词
- {{Jref java.util.function.Predicate#or}} —— 用短路或组合两个谓词
- {{Jref java.util.function.Predicate#negate}} —— 对结果取反
- [`Predicate`](../index.md) —— 这个类型的全部成员
