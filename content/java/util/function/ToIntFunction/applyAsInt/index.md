---
title: applyAsInt()
compat: java.util.function.ToIntFunction#applyAsInt
---

# applyAsInt()

```java
public abstract int applyAsInt(T value)
```

## 描述

对给定的参数应用这个函数，返回 `int` 结果。

`applyAsInt` 是 `ToIntFunction` 唯一的抽象方法（函数式方法），写 lambda 如 `text -> text.length()` 就是在实现这个方法。

接口不限制输入范围，也不约定是否接受 `null`；实现里抛出的异常会原样传给调用方。把 `double` 或 `long` 转成 `int` 时是窄化转换：`double` 的小数部分被截断（`(int) 3.9` 得 `3`，`(int) -3.9` 得 `-3`），超出 `int` 范围时只保留低 32 位；两个 `int` 相加溢出时按二进制补码回绕，不抛异常。

## 参数

<dl class="api-list">
<dt><code>value</code></dt>
<dd>传给这次调用的函数参数，类型为 <code>T</code>。</dd>
</dl>

## 返回值

返回函数计算出的 `int` 结果，可以是任意 `int` 值（包括 `Integer.MIN_VALUE` 和 `Integer.MAX_VALUE`）。

## 示例

<!-- doctest java/util/function/ToIntFunction/ToIntFunctionBasics.java#apply-as-int-basic -->
```java
ToIntFunction<String> hashCode = String::hashCode;
System.out.println("hashCode.applyAsInt(\"abc\"): " + hashCode.applyAsInt("abc"));
// => hashCode.applyAsInt("abc"): 96354
System.out.println("hashCode.applyAsInt(\"abc\") 再算一次: " + hashCode.applyAsInt("abc"));
// => hashCode.applyAsInt("abc") 再算一次: 96354
ToIntFunction<Character> digit = c -> Character.isDigit(c) ? Character.getNumericValue(c) : -1;
System.out.println("digit.applyAsInt('7'): " + digit.applyAsInt('7'));
// => digit.applyAsInt('7'): 7
System.out.println("digit.applyAsInt('x'): " + digit.applyAsInt('x'));
// => digit.applyAsInt('x'): -1
```
<!-- /doctest -->

**窄化转换与溢出**

<!-- doctest java/util/function/ToIntFunction/ToIntFunctionBasics.java#apply-as-int-narrowing -->
```java
ToIntFunction<Double> truncate = value -> (int) (double) value;
System.out.println("truncate.applyAsInt(3.9): " + truncate.applyAsInt(3.9));
// => truncate.applyAsInt(3.9): 3
System.out.println("truncate.applyAsInt(-3.9): " + truncate.applyAsInt(-3.9));
// => truncate.applyAsInt(-3.9): -3
ToIntFunction<Long> narrow = value -> (int) (long) value;
System.out.println("narrow.applyAsInt(4294967296L): " + narrow.applyAsInt(4294967296L));
// => narrow.applyAsInt(4294967296L): 0
System.out.println("narrow.applyAsInt(Long.MAX_VALUE): " + narrow.applyAsInt(Long.MAX_VALUE));
// => narrow.applyAsInt(Long.MAX_VALUE): -1
ToIntFunction<Integer> overflow = value -> value + 1;
System.out.println("overflow.applyAsInt(Integer.MAX_VALUE): " + overflow.applyAsInt(Integer.MAX_VALUE));
// => overflow.applyAsInt(Integer.MAX_VALUE): -2147483648
System.out.println("overflow.applyAsInt(Integer.MIN_VALUE): " + overflow.applyAsInt(Integer.MIN_VALUE));
// => overflow.applyAsInt(Integer.MIN_VALUE): -2147483647
```
<!-- /doctest -->

**null 参数**

<!-- doctest java/util/function/ToIntFunction/ToIntFunctionBasics.java#apply-as-int-null -->
```java
ToIntFunction<String> safeLength = text -> text == null ? 0 : text.length();
System.out.println("safeLength.applyAsInt(null): " + safeLength.applyAsInt(null));
// => safeLength.applyAsInt(null): 0
System.out.println("safeLength.applyAsInt(\"abcd\"): " + safeLength.applyAsInt("abcd"));
// => safeLength.applyAsInt("abcd"): 4
try {
    length.applyAsInt(null);
} catch (NullPointerException e) {
    System.out.println("捕获: " + e.getClass().getSimpleName());
// => 捕获: NullPointerException
}
```
<!-- /doctest -->

**实现抛出异常**

<!-- doctest java/util/function/ToIntFunction/ToIntFunctionBasics.java#apply-as-int-exception -->
```java
ToIntFunction<String> parse = Integer::parseInt;
System.out.println("parse.applyAsInt(\"123\"): " + parse.applyAsInt("123"));
// => parse.applyAsInt("123"): 123
try {
    parse.applyAsInt("12.5");
} catch (NumberFormatException e) {
    System.out.println("捕获: " + e.getClass().getSimpleName() + ": " + e.getMessage());
// => 捕获: NumberFormatException: For input string: "12.5"
}
ToIntFunction<String> checked = text -> {
    if (text.isEmpty()) {
        throw new IllegalArgumentException("输入不能为空");
    }
    return text.length();
};
try {
    checked.applyAsInt("");
} catch (IllegalArgumentException e) {
    System.out.println("捕获: " + e.getClass().getSimpleName() + ": " + e.getMessage());
// => 捕获: IllegalArgumentException: 输入不能为空
}
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.function.ToIntFunction#applyAsInt}}

## 参见

- [`ToIntFunction`](../index.md) —— 这个接口的全部成员
- [`ToIntBiFunction`](../../ToIntBiFunction/index.md) —— 接收两个参数的 `int` 产出函数
- [`Function`](../../Function/index.md) —— 泛型结果的单参数函数
