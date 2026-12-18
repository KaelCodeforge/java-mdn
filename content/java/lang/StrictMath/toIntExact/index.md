---
title: toIntExact()
compat: java.lang.StrictMath#toIntExact
---

# toIntExact()

```java
public static int toIntExact(long value)
```

## 描述

`StrictMath` 的 **`toIntExact(long)`** 把 `long` 参数的值作为 `int` 返回，如果值超出 `int` 的表示范围就抛出 `ArithmeticException`。

直接写 `(int) longValue` 会把高位截掉，得到一个完全不同的数；需要安全地把 `long` 收窄成 `int` 时用 `toIntExact`，越界会以异常报出。

## 参数

<dl class="api-list">
<dt><code>value</code></dt>
<dd>要转成 <code>int</code> 的 <code>long</code> 值。</dd>
</dl>

## 返回值

返回与 `value` 数值相等的 `int`，类型为 `int`。`value` 落在 `[Integer.MIN_VALUE, Integer.MAX_VALUE]` 内时正常返回（边界值本身也在范围内），否则抛出 `ArithmeticException`，不会截断回绕。

## 异常

| 情况 | 异常 |
|---|---|
| `value` 超出 `int` 的表示范围 | `ArithmeticException` |

## 示例

**正常收窄**

<!-- doctest java/lang/StrictMath/StrictMathExactDemo.java#toIntExact-basic -->
```java
System.out.println("StrictMath.toIntExact(42L)           -> " + StrictMath.toIntExact(42L));
// => StrictMath.toIntExact(42L)           -> 42
System.out.println("StrictMath.toIntExact(-42L)          -> " + StrictMath.toIntExact(-42L));
// => StrictMath.toIntExact(-42L)          -> -42
System.out.println("StrictMath.toIntExact(Integer.MAX_VALUE) -> " + StrictMath.toIntExact(Integer.MAX_VALUE));
// => StrictMath.toIntExact(Integer.MAX_VALUE) -> 2147483647
System.out.println("StrictMath.toIntExact(Integer.MIN_VALUE) -> " + StrictMath.toIntExact(Integer.MIN_VALUE));
// => StrictMath.toIntExact(Integer.MIN_VALUE) -> -2147483648
```
<!-- /doctest -->

**越界抛 ArithmeticException**

<!-- doctest java/lang/StrictMath/StrictMathExactDemo.java#toIntExact-overflow -->
```java
try {
    StrictMath.toIntExact(Integer.MAX_VALUE + 1L);
} catch (ArithmeticException ex) {
    System.out.println("超出 int 上界 -> " + ex.getClass().getName() + ": " + ex.getMessage());
// => 超出 int 上界 -> java.lang.ArithmeticException: integer overflow
}
try {
    StrictMath.toIntExact(Integer.MIN_VALUE - 1L);
} catch (ArithmeticException ex) {
    System.out.println("低于 int 下界 -> " + ex.getClass().getName() + ": " + ex.getMessage());
// => 低于 int 下界 -> java.lang.ArithmeticException: integer overflow
}
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.lang.StrictMath#toIntExact}}

## 参见

- {{Jref java.lang.StrictMath#addExact-int-int}} —— 精确加法，溢出时抛异常
- {{Jref java.lang.StrictMath#subtractExact-int-int}} —— 精确减法，溢出时抛异常
- {{Jref java.lang.StrictMath#multiplyExact-int-int}} —— 精确乘法，溢出时抛异常
- [`StrictMath`](../index.md) —— 这个类型的全部成员
