---
title: applyAsInt()
compat: java.util.function.ToIntBiFunction#applyAsInt
---

# applyAsInt()

```java
public abstract int applyAsInt(T value, U other)
```

## 描述

对给定的两个参数应用这个函数，返回 `int` 结果。

`applyAsInt` 是 `ToIntBiFunction` 唯一的抽象方法（函数式方法），写 lambda 如 `(left, right) -> left + right` 就是在实现这个方法。

结果的具体含义由实现决定；接口不限制输入范围，也不约定是否接受 `null`，实现里抛出的异常会原样传给调用方。注意 `int` 算术溢出会按二进制补码回绕，不抛异常：`Integer.MAX_VALUE + 1` 得到 `Integer.MIN_VALUE`；需要更宽的结果时应在实现内部用 `long` 计算再决定是否转换。

## 参数

<dl class="api-list">
<dt><code>value</code></dt>
<dd>传给这次调用的第一个参数，类型为 <code>T</code>。</dd>
<dt><code>other</code></dt>
<dd>传给这次调用的第二个参数，类型为 <code>U</code>。</dd>
</dl>

## 返回值

返回函数计算出的 `int` 结果，可以是任意 `int` 值（包括 `Integer.MIN_VALUE` 和 `Integer.MAX_VALUE`），具体含义由实现决定。

## 示例

<!-- doctest java/util/function/ToIntBiFunction/ToIntBiFunctionBasics.java#apply-as-int-basic -->
```java
ToIntBiFunction<String, String> compareLength = (left, right) -> left.length() - right.length();
System.out.println("compareLength.applyAsInt(\"apple\", \"fig\"): " + compareLength.applyAsInt("apple", "fig"));
// => compareLength.applyAsInt("apple", "fig"): 2
ToIntBiFunction<String, String> indexOf = String::indexOf;
System.out.println("indexOf.applyAsInt(\"hello\", \"l\"): " + indexOf.applyAsInt("hello", "l"));
// => indexOf.applyAsInt("hello", "l"): 2
System.out.println("indexOf.applyAsInt(\"hello\", \"z\"): " + indexOf.applyAsInt("hello", "z"));
// => indexOf.applyAsInt("hello", "z"): -1
ToIntBiFunction<String, Integer> digitFrom = (text, index) -> text.charAt(index) - '0';
System.out.println("digitFrom.applyAsInt(\"7up\", 0): " + digitFrom.applyAsInt("7up", 0));
// => digitFrom.applyAsInt("7up", 0): 7
```
<!-- /doctest -->

**溢出与回绕**

<!-- doctest java/util/function/ToIntBiFunction/ToIntBiFunctionBasics.java#apply-as-int-overflow -->
```java
ToIntBiFunction<Integer, Integer> multiply = (left, right) -> left * right;
System.out.println("multiply.applyAsInt(100000, 100000): " + multiply.applyAsInt(100000, 100000));
// => multiply.applyAsInt(100000, 100000): 1410065408
System.out.println("multiply.applyAsInt(Integer.MAX_VALUE, 2): " + multiply.applyAsInt(Integer.MAX_VALUE, 2));
// => multiply.applyAsInt(Integer.MAX_VALUE, 2): -2
ToIntBiFunction<Integer, Integer> max = Math::max;
System.out.println("max.applyAsInt(-3, -9): " + max.applyAsInt(-3, -9));
// => max.applyAsInt(-3, -9): -3
```
<!-- /doctest -->

**null 参数**

<!-- doctest java/util/function/ToIntBiFunction/ToIntBiFunctionBasics.java#apply-as-int-null -->
```java
ToIntBiFunction<String, Integer> lengthOrZero = (text, fallback) -> text == null ? fallback : text.length();
System.out.println("lengthOrZero.applyAsInt(null, -1): " + lengthOrZero.applyAsInt(null, -1));
// => lengthOrZero.applyAsInt(null, -1): -1
System.out.println("lengthOrZero.applyAsInt(\"abc\", -1): " + lengthOrZero.applyAsInt("abc", -1));
// => lengthOrZero.applyAsInt("abc", -1): 3
```
<!-- /doctest -->

**实现抛出异常**

<!-- doctest java/util/function/ToIntBiFunction/ToIntBiFunctionBasics.java#apply-as-int-exception -->
```java
ToIntBiFunction<String, Integer> parse = (text, radix) -> Integer.parseInt(text, radix);
System.out.println("parse.applyAsInt(\"ff\", 16): " + parse.applyAsInt("ff", 16));
// => parse.applyAsInt("ff", 16): 255
try {
    parse.applyAsInt("12x", 10);
} catch (NumberFormatException e) {
    System.out.println("捕获: " + e.getClass().getSimpleName() + ": " + e.getMessage());
// => 捕获: NumberFormatException: For input string: "12x"
}
try {
    parse.applyAsInt("10", 1);
} catch (NumberFormatException e) {
    System.out.println("捕获: " + e.getClass().getSimpleName() + ": " + e.getMessage());
// => 捕获: NumberFormatException: radix 1 less than Character.MIN_RADIX
}
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.function.ToIntBiFunction#applyAsInt}}

## 参见

- [`ToIntBiFunction`](../index.md) —— 这个接口的全部成员
- [`ToIntFunction`](../../ToIntFunction/index.md) —— 只接收一个参数的 `int` 产出函数
- [`BiFunction`](../../BiFunction/index.md) —— 泛型结果的双参数函数
