---
title: applyAsLong()
compat: java.util.function.ToLongBiFunction#applyAsLong
---

# applyAsLong()

```java
public abstract long applyAsLong(T value, U other)
```

## 描述

对给定的两个参数应用这个函数，返回 `long` 结果。

`applyAsLong` 是 `ToLongBiFunction` 唯一的抽象方法（函数式方法），写 lambda 如 `(left, right) -> (long) left * right` 就是在实现这个方法。

结果的具体含义由实现决定；接口不限制输入范围，也不约定是否接受 `null`，实现里抛出的异常会原样传给调用方。注意 lambda 里的运算类型：`left * right` 如果两个操作数都是 `int`，会先按 `int` 相乘、溢出回绕后再拓宽成 `long`，要得到精确的 `long` 结果须先写 `(long) left * right`；`long` 自身的溢出同样会回绕而不抛异常。

## 参数

<dl class="api-list">
<dt><code>value</code></dt>
<dd>传给这次调用的第一个参数，类型为 <code>T</code>。</dd>
<dt><code>other</code></dt>
<dd>传给这次调用的第二个参数，类型为 <code>U</code>。</dd>
</dl>

## 返回值

返回函数计算出的 `long` 结果，可以是任意 `long` 值（包括 `Long.MIN_VALUE` 和 `Long.MAX_VALUE`），具体含义由实现决定。

## 示例

<!-- doctest java/util/function/ToLongBiFunction/ToLongBiFunctionBasics.java#apply-as-long-basic -->
```java
ToLongBiFunction<String, Integer> repeatCount = (text, times) -> (long) text.length() * times;
System.out.println("repeatCount.applyAsLong(\"abc\", 1_000_000_000): "
        + repeatCount.applyAsLong("abc", 1_000_000_000));
// => repeatCount.applyAsLong("abc", 1_000_000_000): 3000000000
ToLongBiFunction<Long, Long> max = Math::max;
System.out.println("max.applyAsLong(-5L, 8L): " + max.applyAsLong(-5L, 8L));
// => max.applyAsLong(-5L, 8L): 8
ToLongBiFunction<Integer, Integer> toLongSum = (left, right) -> (long) left + right;
System.out.println("toLongSum.applyAsLong(Integer.MAX_VALUE, Integer.MAX_VALUE): "
        + toLongSum.applyAsLong(Integer.MAX_VALUE, Integer.MAX_VALUE));
// => toLongSum.applyAsLong(Integer.MAX_VALUE, Integer.MAX_VALUE): 4294967294
```
<!-- /doctest -->

**运算类型与溢出**

<!-- doctest java/util/function/ToLongBiFunction/ToLongBiFunctionBasics.java#apply-as-long-overflow -->
```java
ToLongBiFunction<Integer, Integer> intProduct = (left, right) -> left * right;
System.out.println("intProduct.applyAsLong(100000, 100000): " + intProduct.applyAsLong(100000, 100000));
// => intProduct.applyAsLong(100000, 100000): 1410065408
ToLongBiFunction<Long, Long> longAdd = (left, right) -> left + right;
System.out.println("longAdd.applyAsLong(Long.MAX_VALUE, 1L): " + longAdd.applyAsLong(Long.MAX_VALUE, 1L));
// => longAdd.applyAsLong(Long.MAX_VALUE, 1L): -9223372036854775808
ToLongBiFunction<Integer, Integer> powers = (base, exponent) -> {
    long result = 1;
    for (int i = 0; i < exponent; i++) {
        result *= base;
    }
    return result;
};
System.out.println("powers.applyAsLong(2, 10): " + powers.applyAsLong(2, 10));
// => powers.applyAsLong(2, 10): 1024
System.out.println("powers.applyAsLong(2, 63): " + powers.applyAsLong(2, 63));
// => powers.applyAsLong(2, 63): -9223372036854775808
```
<!-- /doctest -->

**null 参数**

<!-- doctest java/util/function/ToLongBiFunction/ToLongBiFunctionBasics.java#apply-as-long-null -->
```java
ToLongBiFunction<String, Long> lengthOrFallback = (text, fallback) -> text == null ? fallback : text.length();
System.out.println("lengthOrFallback.applyAsLong(null, -1L): " + lengthOrFallback.applyAsLong(null, -1L));
// => lengthOrFallback.applyAsLong(null, -1L): -1
System.out.println("lengthOrFallback.applyAsLong(\"abcd\", -1L): " + lengthOrFallback.applyAsLong("abcd", -1L));
// => lengthOrFallback.applyAsLong("abcd", -1L): 4
```
<!-- /doctest -->

**实现抛出异常**

<!-- doctest java/util/function/ToLongBiFunction/ToLongBiFunctionBasics.java#apply-as-long-exception -->
```java
ToLongBiFunction<String, Integer> parseLong = (text, radix) -> {
    if (radix < Character.MIN_RADIX || radix > Character.MAX_RADIX) {
        throw new IllegalArgumentException("基数必须在 2 到 36 之间: " + radix);
    }
    return Long.parseLong(text, radix);
};
System.out.println("parseLong.applyAsLong(\"7fffffffffffffff\", 16): "
        + parseLong.applyAsLong("7fffffffffffffff", 16));
// => parseLong.applyAsLong("7fffffffffffffff", 16): 9223372036854775807
try {
    parseLong.applyAsLong("ffffffffffffffff", 16);
} catch (NumberFormatException e) {
    System.out.println("捕获: " + e.getClass().getSimpleName() + ": " + e.getMessage());
// => 捕获: NumberFormatException: For input string: "ffffffffffffffff"
}
try {
    parseLong.applyAsLong("10", 37);
} catch (IllegalArgumentException e) {
    System.out.println("捕获: " + e.getClass().getSimpleName() + ": " + e.getMessage());
// => 捕获: IllegalArgumentException: 基数必须在 2 到 36 之间: 37
}
try {
    parseLong.applyAsLong("zz", 10);
} catch (NumberFormatException e) {
    System.out.println("捕获: " + e.getClass().getSimpleName() + ": " + e.getMessage());
// => 捕获: NumberFormatException: For input string: "zz"
}
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.function.ToLongBiFunction#applyAsLong}}

## 参见

- [`ToLongBiFunction`](../index.md) —— 这个接口的全部成员
- [`ToLongFunction`](../../ToLongFunction/index.md) —— 只接收一个参数的 `long` 产出函数
- [`BiFunction`](../../BiFunction/index.md) —— 泛型结果的双参数函数
