---
title: test()
compat: java.util.function.BiPredicate#test
---

# test()

```java
public abstract boolean test(T value, U other)
```

## 描述

对给定的两个参数求值，返回判断结果。

`test` 是 `BiPredicate` 唯一的抽象方法（函数式方法），写 lambda 如 `(first, second) -> first.length() == second.length()` 就是在实现这个方法。

## 参数

<dl class="api-list">
<dt><code>value</code></dt>
<dd>第一个输入参数，类型为 <code>T</code>。JDK 源码里叫 <code>t</code>。</dd>
<dt><code>other</code></dt>
<dd>第二个输入参数，类型为 <code>U</code>。JDK 源码里叫 <code>u</code>。</dd>
</dl>

## 返回值

返回 `boolean`：两个参数符合本判断条件时为 `true`，否则为 `false`。什么算符合条件完全由实现决定，接口本身不限制参数取值；实现中抛出的异常会原样传给调用方。

## 示例

<!-- doctest java/util/function/BiPredicate/BiPredicateBasics.java#test-basic -->
```java
BiPredicate<Integer, Integer> greaterThan = (first, second) -> first > second;
System.out.println("greaterThan.test(5, 3): " + greaterThan.test(5, 3));
// => greaterThan.test(5, 3): true
System.out.println("greaterThan.test(3, 5): " + greaterThan.test(3, 5));
// => greaterThan.test(3, 5): false
System.out.println("greaterThan.test(4, 4): " + greaterThan.test(4, 4));
// => greaterThan.test(4, 4): false
BiPredicate<String, Integer> longerThan = (text, length) -> text.length() > length;
System.out.println("longerThan.test(\"hello\", 3): " + longerThan.test("hello", 3));
// => longerThan.test("hello", 3): true
System.out.println("longerThan.test(\"hi\", 3): " + longerThan.test("hi", 3));
// => longerThan.test("hi", 3): false
```
<!-- /doctest -->

实现自己抛出的异常不会被接口吞掉，而是直接传给调用方。

<!-- doctest java/util/function/BiPredicate/BiPredicateBasics.java#test-exception -->
```java
BiPredicate<Integer, Integer> divides = (dividend, divisor) -> dividend % divisor == 0;
System.out.println("divides.test(10, 2): " + divides.test(10, 2));
// => divides.test(10, 2): true
try {
    divides.test(10, 0);
} catch (ArithmeticException e) {
    System.out.println("test(10, 0) 抛出: " + e.getClass().getSimpleName());
// => test(10, 0) 抛出: ArithmeticException
}
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.function.BiPredicate#test}}

## 参见

- {{Jref java.util.function.BiPredicate#and}} —— 把两个判断做短路逻辑与
- {{Jref java.util.function.BiPredicate#negate}} —— 把判断结果取反
- {{Jref java.util.function.BiPredicate#or}} —— 把两个判断做短路逻辑或
- [`BiPredicate`](../index.md) —— 这个接口的全部成员
