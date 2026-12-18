---
title: multiplyExact()
compat: java.lang.Math#multiplyExact
---

# multiplyExact()

```java
public static int multiplyExact(int value, int other)
public static long multiplyExact(long value, long other)
```

## 描述

`Math` 的 **`multiplyExact`** 返回两个参数的乘积；如果乘积超出对应整数类型的范围，就抛 `ArithmeticException`。有 `int` 和 `long` 两个重载。

普通乘法 `*` 溢出时会静默截断为低位，结果看起来完全合法。金额、计数、容量这类不能悄悄算错的场景，用 `multiplyExact` 让溢出立刻暴露。

## 参数

<dl class="api-list">
<dt><code>value</code></dt>
<dd>第一个乘数，类型是 <code>int</code> 或 <code>long</code>。</dd>
<dt><code>other</code></dt>
<dd>第二个乘数，类型与 <code>value</code> 相同。</dd>
</dl>

## 返回值

返回 `value * other` 的乘积，类型与参数相同（`int` 重载返回 `int`，`long` 重载返回 `long`）。乘积能被对应类型精确表示时返回该结果；溢出时不返回而抛异常。

`Long.MIN_VALUE * -1` 也会溢出（结果 `9223372036854775808` 超出 `long` 上限），同样抛异常。

## 异常

| 情况 | 抛出的异常 |
|---|---|
| `int` 重载，乘积超出 `int` 范围（如 `Integer.MAX_VALUE * 2`、`Integer.MIN_VALUE * -1`） | `ArithmeticException`，消息为 `integer overflow` |
| `long` 重载，乘积超出 `long` 范围 | `ArithmeticException`，消息为 `long overflow` |

## 示例

**正常相乘**

<!-- doctest java/lang/Math/MathExactOverflowDemo.java#multiplyExact-basic -->
```java
System.out.println("Math.multiplyExact(6, 7)                 -> " + Math.multiplyExact(6, 7));
// => Math.multiplyExact(6, 7)                 -> 42
System.out.println("Math.multiplyExact(-6, 7)                -> " + Math.multiplyExact(-6, 7));
// => Math.multiplyExact(-6, 7)                -> -42
System.out.println("Math.multiplyExact(100000L, 100000L)     -> " + Math.multiplyExact(100000L, 100000L));
// => Math.multiplyExact(100000L, 100000L)     -> 10000000000
System.out.println("Math.multiplyExact(Long.MIN_VALUE, 1L)   -> " + Math.multiplyExact(Long.MIN_VALUE, 1L));
// => Math.multiplyExact(Long.MIN_VALUE, 1L)   -> -9223372036854775808
```
<!-- /doctest -->

**溢出时抛出 ArithmeticException**

<!-- doctest java/lang/Math/MathExactOverflowDemo.java#multiplyExact-overflow -->
```java
try {
    Math.multiplyExact(Integer.MAX_VALUE, 2);
} catch (ArithmeticException ex) {
    System.out.println("multiplyExact(Integer.MAX_VALUE, 2) -> " + ex.getClass().getName() + ": " + ex.getMessage());
// => multiplyExact(Integer.MAX_VALUE, 2) -> java.lang.ArithmeticException: integer overflow
}
try {
    Math.multiplyExact(Integer.MIN_VALUE, -1);
} catch (ArithmeticException ex) {
    System.out.println("multiplyExact(Integer.MIN_VALUE, -1) -> " + ex.getClass().getName() + ": " + ex.getMessage());
// => multiplyExact(Integer.MIN_VALUE, -1) -> java.lang.ArithmeticException: integer overflow
}
try {
    Math.multiplyExact(Long.MAX_VALUE, 2L);
} catch (ArithmeticException ex) {
    System.out.println("multiplyExact(Long.MAX_VALUE, 2L) -> " + ex.getClass().getName() + ": " + ex.getMessage());
// => multiplyExact(Long.MAX_VALUE, 2L) -> java.lang.ArithmeticException: long overflow
}
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.lang.Math#multiplyExact-int-int, java.lang.Math#multiplyExact-long-long}}

## 参见

- {{Jref java.lang.Math#addExact-int-int}} —— 加法溢出检查
- {{Jref java.lang.Math#subtractExact-int-int}} —— 减法溢出检查
- {{Jref java.lang.Math#negateExact-int}} —— 取反溢出检查
- {{Jref java.lang.Math#toIntExact}} —— `long` 收窄为 `int` 时检查溢出
- [`Math`](../index.md) —— 这个类型的全部成员
