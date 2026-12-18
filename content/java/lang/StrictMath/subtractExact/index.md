---
title: subtractExact()
compat: java.lang.StrictMath#subtractExact
---

# subtractExact()

```java
public static int subtractExact(int value, int other)
public static long subtractExact(long value, long other)
```

## 描述

`StrictMath` 的 **`subtractExact`** 返回两个参数的差，如果结果超出 `int` 或 `long` 的表示范围就抛出 `ArithmeticException`，而不是静默回绕。

普通的 `value - other` 溢出后会按二进制补码回绕；需要保证减法结果正确时用 `subtractExact`，让溢出立刻以异常暴露。

## 参数

<dl class="api-list">
<dt><code>value</code></dt>
<dd>被减数。</dd>
<dt><code>other</code></dt>
<dd>减数。</dd>
</dl>

## 返回值

返回 `value - other` 的精确结果，类型与参数相同（`int` 重载返回 `int`，`long` 重载返回 `long`）。结果在目标类型范围内时正常返回（包括下界 `Integer.MIN_VALUE` / `Long.MIN_VALUE`）；超出范围时抛出 `ArithmeticException`。

## 异常

| 情况 | 异常 |
|---|---|
| `int` 重载的差溢出 `int` | `ArithmeticException` |
| `long` 重载的差溢出 `long` | `ArithmeticException` |

## 示例

**正常相减**

<!-- doctest java/lang/StrictMath/StrictMathExactDemo.java#subtractExact-basic -->
```java
System.out.println("StrictMath.subtractExact(10, 3)        -> " + StrictMath.subtractExact(10, 3));
// => StrictMath.subtractExact(10, 3)        -> 7
System.out.println("StrictMath.subtractExact(3, 10)        -> " + StrictMath.subtractExact(3, 10));
// => StrictMath.subtractExact(3, 10)        -> -7
System.out.println("StrictMath.subtractExact(0L, Long.MIN_VALUE + 1) -> " + StrictMath.subtractExact(0L, Long.MIN_VALUE + 1));
// => StrictMath.subtractExact(0L, Long.MIN_VALUE + 1) -> 9223372036854775807
System.out.println("StrictMath.subtractExact(Integer.MIN_VALUE, 0) -> " + StrictMath.subtractExact(Integer.MIN_VALUE, 0));
// => StrictMath.subtractExact(Integer.MIN_VALUE, 0) -> -2147483648
```
<!-- /doctest -->

**溢出抛 ArithmeticException**

<!-- doctest java/lang/StrictMath/StrictMathExactDemo.java#subtractExact-overflow -->
```java
try {
    StrictMath.subtractExact(Integer.MIN_VALUE, 1);
} catch (ArithmeticException ex) {
    System.out.println("int 溢出 -> " + ex.getClass().getName() + ": " + ex.getMessage());
// => int 溢出 -> java.lang.ArithmeticException: integer overflow
}
try {
    StrictMath.subtractExact(Long.MIN_VALUE, 1L);
} catch (ArithmeticException ex) {
    System.out.println("long 溢出 -> " + ex.getClass().getName() + ": " + ex.getMessage());
// => long 溢出 -> java.lang.ArithmeticException: long overflow
}
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.lang.StrictMath#subtractExact-int-int, java.lang.StrictMath#subtractExact-long-long}}

## 参见

- {{Jref java.lang.StrictMath#addExact-int-int}} —— 精确加法，溢出时抛异常
- {{Jref java.lang.StrictMath#multiplyExact-int-int}} —— 精确乘法，溢出时抛异常
- {{Jref java.lang.StrictMath#toIntExact}} —— 把 `long` 精确收窄为 `int`
- [`StrictMath`](../index.md) —— 这个类型的全部成员
