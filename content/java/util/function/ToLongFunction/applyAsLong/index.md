---
title: applyAsLong()
compat: java.util.function.ToLongFunction#applyAsLong
---

# applyAsLong()

```java
public abstract long applyAsLong(T value)
```

## 描述

对给定的参数应用这个函数，返回 `long` 结果。

`applyAsLong` 是 `ToLongFunction` 唯一的抽象方法（函数式方法），写 lambda 如 `text -> text.length()` 就是在实现这个方法。

接口不限制输入范围，也不约定是否接受 `null`，实现里抛出的异常会原样传给调用方。实现里做类型转换时要注意：`int` 到 `long` 是宽化转换，数值不变；`double`、`float` 到 `long` 是窄化转换，小数部分被直接截断（`(long) 3.9` 得 `3`，`(long) -3.9` 得 `-3`），`NaN` 得 `0`，正无穷得 `Long.MAX_VALUE`，负无穷得 `Long.MIN_VALUE`。`long` 运算溢出时按二进制补码回绕，不抛异常。

## 参数

<dl class="api-list">
<dt><code>value</code></dt>
<dd>传给这次调用的函数参数，类型为 <code>T</code>。</dd>
</dl>

## 返回值

返回函数计算出的 `long` 结果，可以是任意 `long` 值（包括 `Long.MIN_VALUE` 和 `Long.MAX_VALUE`）。返回的是原始类型 `long`，不会装箱。

## 示例

**基本用法**

<!-- doctest java/util/function/ToLongFunction/ToLongFunctionJob113.java#apply-as-long-basic -->
```java
ToLongFunction<String> parse = Long::parseLong;
System.out.println("parse.applyAsLong(\"1234567890123\"): " + parse.applyAsLong("1234567890123"));
// => parse.applyAsLong("1234567890123"): 1234567890123
ToLongFunction<Integer> factorial = value -> {
    long result = 1;
    for (int i = 2; i <= value; i++) {
        result *= i;
    }
    return result;
};
System.out.println("factorial.applyAsLong(10): " + factorial.applyAsLong(10));
// => factorial.applyAsLong(10): 3628800
System.out.println("factorial.applyAsLong(20): " + factorial.applyAsLong(20));
// => factorial.applyAsLong(20): 2432902008176640000
```
<!-- /doctest -->

**宽化、窄化与溢出**

<!-- doctest java/util/function/ToLongFunction/ToLongFunctionJob113.java#apply-as-long-conversion -->
```java
ToLongFunction<Integer> widen = value -> value;
System.out.println("widen.applyAsLong(42): " + widen.applyAsLong(42));
// => widen.applyAsLong(42): 42
System.out.println("widen.applyAsLong(Integer.MAX_VALUE): " + widen.applyAsLong(Integer.MAX_VALUE));
// => widen.applyAsLong(Integer.MAX_VALUE): 2147483647
ToLongFunction<Double> truncate = value -> (long) (double) value;
System.out.println("truncate.applyAsLong(3.9): " + truncate.applyAsLong(3.9));
// => truncate.applyAsLong(3.9): 3
System.out.println("truncate.applyAsLong(-3.9): " + truncate.applyAsLong(-3.9));
// => truncate.applyAsLong(-3.9): -3
System.out.println("truncate.applyAsLong(Double.NaN): " + truncate.applyAsLong(Double.NaN));
// => truncate.applyAsLong(Double.NaN): 0
System.out.println("truncate.applyAsLong(Double.POSITIVE_INFINITY): " + truncate.applyAsLong(Double.POSITIVE_INFINITY));
// => truncate.applyAsLong(Double.POSITIVE_INFINITY): 9223372036854775807
```
<!-- /doctest -->

<!-- doctest java/util/function/ToLongFunction/ToLongFunctionJob113.java#apply-as-long-overflow -->
```java
ToLongFunction<Long> increment = value -> value + 1;
System.out.println("increment.applyAsLong(Long.MAX_VALUE): " + increment.applyAsLong(Long.MAX_VALUE));
// => increment.applyAsLong(Long.MAX_VALUE): -9223372036854775808
System.out.println("increment.applyAsLong(Long.MIN_VALUE): " + increment.applyAsLong(Long.MIN_VALUE));
// => increment.applyAsLong(Long.MIN_VALUE): -9223372036854775807
```
<!-- /doctest -->

**null 参数**

<!-- doctest java/util/function/ToLongFunction/ToLongFunctionJob113.java#apply-as-long-null -->
```java
ToLongFunction<String> safeLength = text -> text == null ? 0L : text.length();
System.out.println("safeLength.applyAsLong(null): " + safeLength.applyAsLong(null));
// => safeLength.applyAsLong(null): 0
try {
    length.applyAsLong(null);
} catch (NullPointerException e) {
    System.out.println("捕获: " + e.getClass().getSimpleName());
// => 捕获: NullPointerException
}
```
<!-- /doctest -->

**实现抛出异常**

<!-- doctest java/util/function/ToLongFunction/ToLongFunctionJob113.java#apply-as-long-exception -->
```java
try {
    parse.applyAsLong("12.5");
} catch (NumberFormatException e) {
    System.out.println("捕获: " + e.getClass().getSimpleName() + ": " + e.getMessage());
// => 捕获: NumberFormatException: For input string: "12.5"
}
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.function.ToLongFunction#applyAsLong}}

## 参见

- [`ToLongFunction`](../index.md) —— 这个接口的全部成员
- [`ToLongBiFunction`](../../ToLongBiFunction/index.md) —— 接收两个参数的 `long` 产出函数
- [`Function`](../../Function/index.md) —— 泛型结果的单参数函数
- [`ToIntFunction`](../../ToIntFunction/index.md) / [`ToDoubleFunction`](../../ToDoubleFunction/index.md) —— 同族的 `int` / `double` 产出函数
