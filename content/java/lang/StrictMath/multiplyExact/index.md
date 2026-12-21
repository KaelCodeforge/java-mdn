---
title: multiplyExact()
compat: java.lang.StrictMath#multiplyExact
---

# multiplyExact()

```java
public static int multiplyExact(int value, int other)
public static long multiplyExact(long value, long other)
```

## 描述

`StrictMath` 的 **`multiplyExact`** 返回两个参数的乘积，如果结果超出 `int` 或 `long` 的表示范围就抛出 `ArithmeticException`，而不是静默回绕。

普通的 `value * other` 溢出后会按二进制补码回绕成一个错误但“看似正常”的数，事后很难发现；需要保证算术结果正确时用 `multiplyExact`，让溢出立刻以异常暴露。

## 参数

<dl class="api-list">
<dt><code>value</code></dt>
<dd>第一个乘数。</dd>
<dt><code>other</code></dt>
<dd>第二个乘数。</dd>
</dl>

## 返回值

返回 `value * other` 的精确结果，类型与参数相同（`int` 重载返回 `int`，`long` 重载返回 `long`）。结果可以精确表示（包括恰好等于 `Integer.MIN_VALUE` / `Long.MIN_VALUE` 等边界值）时正常返回；超出范围时抛出 `ArithmeticException`。

## 异常

| 情况 | 异常 |
|---|---|
| `int` 重载的乘积溢出 `int` | `ArithmeticException` |
| `long` 重载的乘积溢出 `long` | `ArithmeticException` |

## 示例

**正常相乘**

<!-- doctest java/lang/StrictMath/StrictMathExactDemo.java#multiplyExact-basic -->
```java
System.out.println("StrictMath.multiplyExact(6, 7)      -> " + StrictMath.multiplyExact(6, 7));
// => StrictMath.multiplyExact(6, 7)      -> 42
System.out.println("StrictMath.multiplyExact(-6, 7)     -> " + StrictMath.multiplyExact(-6, 7));
// => StrictMath.multiplyExact(-6, 7)     -> -42
System.out.println("StrictMath.multiplyExact(100000L, 100000L) -> " + StrictMath.multiplyExact(100000L, 100000L));
// => StrictMath.multiplyExact(100000L, 100000L) -> 10000000000
System.out.println("StrictMath.multiplyExact(Integer.MAX_VALUE, 1) -> " + StrictMath.multiplyExact(Integer.MAX_VALUE, 1));
// => StrictMath.multiplyExact(Integer.MAX_VALUE, 1) -> 2147483647
```
<!-- /doctest -->

**溢出抛 ArithmeticException**

<!-- doctest java/lang/StrictMath/StrictMathExactDemo.java#multiplyExact-overflow -->
```java
try {
    StrictMath.multiplyExact(Integer.MAX_VALUE, 2);
} catch (ArithmeticException ex) {
    System.out.println("int 溢出 -> " + ex.getClass().getName() + ": " + ex.getMessage());
// => int 溢出 -> java.lang.ArithmeticException: integer overflow
}
try {
    StrictMath.multiplyExact(Long.MAX_VALUE, 2L);
} catch (ArithmeticException ex) {
    System.out.println("long 溢出 -> " + ex.getClass().getName() + ": " + ex.getMessage());
// => long 溢出 -> java.lang.ArithmeticException: long overflow
}
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.lang.StrictMath#multiplyExact-int-int, java.lang.StrictMath#multiplyExact-long-long}}

## 参见

- {{Jref java.lang.StrictMath#addExact-int-int}} —— 精确加法，溢出时抛异常
- {{Jref java.lang.StrictMath#subtractExact-int-int}} —— 精确减法，溢出时抛异常
- {{Jref java.lang.StrictMath#toIntExact}} —— 把 `long` 精确收窄为 `int`
- [`StrictMath`](../index.md) —— 这个类型的全部成员
