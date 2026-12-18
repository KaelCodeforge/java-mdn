---
title: subtractExact()
compat: java.lang.Math#subtractExact
---

# subtractExact()

```java
public static int subtractExact(int value, int other)
public static long subtractExact(long value, long other)
```

## 描述

`Math` 的 **`subtractExact`** 返回两个参数的差；如果差超出对应整数类型的范围，就抛 `ArithmeticException`。有 `int` 和 `long` 两个重载。

普通减法 `value - other` 溢出时会静默回绕。`subtractExact` 在差值无法用该类型表示时抛出异常，适合对结果范围有严格要求的计算。

## 参数

<dl class="api-list">
<dt><code>value</code></dt>
<dd>被减数，类型是 <code>int</code> 或 <code>long</code>。</dd>
<dt><code>other</code></dt>
<dd>减数，从 <code>value</code> 中减去。</dd>
</dl>

## 返回值

返回 `value - other` 的差，类型与参数相同（`int` 重载返回 `int`，`long` 重载返回 `long`）。差值能被对应类型精确表示时返回；溢出时不返回而抛异常。

## 异常

| 情况 | 抛出的异常 |
|---|---|
| `int` 重载，差值超出 `int` 范围（如 `Integer.MIN_VALUE - 1`、`Integer.MAX_VALUE - (-1)`） | `ArithmeticException`，消息为 `integer overflow` |
| `long` 重载，差值超出 `long` 范围 | `ArithmeticException`，消息为 `long overflow` |

## 示例

**正常相减**

<!-- doctest java/lang/Math/MathExactOverflowDemo.java#subtractExact-basic -->
```java
System.out.println("Math.subtractExact(10, 3)           -> " + Math.subtractExact(10, 3));
// => Math.subtractExact(10, 3)           -> 7
System.out.println("Math.subtractExact(3, 10)           -> " + Math.subtractExact(3, 10));
// => Math.subtractExact(3, 10)           -> -7
System.out.println("Math.subtractExact(10L, 3L)         -> " + Math.subtractExact(10L, 3L));
// => Math.subtractExact(10L, 3L)         -> 7
System.out.println("Math.subtractExact(Integer.MIN_VALUE, Integer.MIN_VALUE) -> " + Math.subtractExact(Integer.MIN_VALUE, Integer.MIN_VALUE));
// => Math.subtractExact(Integer.MIN_VALUE, Integer.MIN_VALUE) -> 0
```
<!-- /doctest -->

**溢出时抛出 ArithmeticException**

<!-- doctest java/lang/Math/MathExactOverflowDemo.java#subtractExact-overflow -->
```java
try {
    Math.subtractExact(Integer.MIN_VALUE, 1);
} catch (ArithmeticException ex) {
    System.out.println("subtractExact(Integer.MIN_VALUE, 1) -> " + ex.getClass().getName() + ": " + ex.getMessage());
// => subtractExact(Integer.MIN_VALUE, 1) -> java.lang.ArithmeticException: integer overflow
}
try {
    Math.subtractExact(Integer.MAX_VALUE, -1);
} catch (ArithmeticException ex) {
    System.out.println("subtractExact(Integer.MAX_VALUE, -1) -> " + ex.getClass().getName() + ": " + ex.getMessage());
// => subtractExact(Integer.MAX_VALUE, -1) -> java.lang.ArithmeticException: integer overflow
}
try {
    Math.subtractExact(Long.MIN_VALUE, 1L);
} catch (ArithmeticException ex) {
    System.out.println("subtractExact(Long.MIN_VALUE, 1L) -> " + ex.getClass().getName() + ": " + ex.getMessage());
// => subtractExact(Long.MIN_VALUE, 1L) -> java.lang.ArithmeticException: long overflow
}
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.lang.Math#subtractExact-int-int, java.lang.Math#subtractExact-long-long}}

## 参见

- {{Jref java.lang.Math#addExact-int-int}} —— 加法溢出检查
- {{Jref java.lang.Math#multiplyExact-int-int}} —— 乘法溢出检查
- {{Jref java.lang.Math#negateExact-int}} —— 取反溢出检查
- {{Jref java.lang.Math#decrementExact-int}} —— 减 1 溢出检查
- [`Math`](../index.md) —— 这个类型的全部成员
