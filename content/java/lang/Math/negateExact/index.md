---
title: negateExact()
compat: java.lang.Math#negateExact
---

# negateExact()

```java
public static int negateExact(int value)
public static long negateExact(long value)
```

## 描述

`Math` 的 **`negateExact`** 返回参数的相反数；如果相反数超出对应整数类型的范围，就抛 `ArithmeticException`。有 `int` 和 `long` 两个重载。

负数的最小值没有对应的正数：`-Integer.MIN_VALUE` 在普通取反下会回绕成 `Integer.MIN_VALUE` 本身。`negateExact` 检测这种情况并抛出异常，`long` 重载对 `Long.MIN_VALUE` 同理。

## 参数

<dl class="api-list">
<dt><code>value</code></dt>
<dd>要取相反数的整数，类型是 <code>int</code> 或 <code>long</code>。</dd>
</dl>

## 返回值

返回 `-value`，类型与参数相同；`0` 取反仍是 `0`。只有参数为对应类型的最小值（`Integer.MIN_VALUE` 或 `Long.MIN_VALUE`）时无法表示，此时不返回而抛异常。

## 异常

| 情况 | 抛出的异常 |
|---|---|
| `int` 重载，`value` 为 `Integer.MIN_VALUE` | `ArithmeticException`，消息为 `integer overflow` |
| `long` 重载，`value` 为 `Long.MIN_VALUE` | `ArithmeticException`，消息为 `long overflow` |

## 示例

**正常取反**

<!-- doctest java/lang/Math/MathExactOverflowDemo.java#negateExact-basic -->
```java
System.out.println("Math.negateExact(5)             -> " + Math.negateExact(5));
// => Math.negateExact(5)             -> -5
System.out.println("Math.negateExact(-5)            -> " + Math.negateExact(-5));
// => Math.negateExact(-5)            -> 5
System.out.println("Math.negateExact(0)             -> " + Math.negateExact(0));
// => Math.negateExact(0)             -> 0
System.out.println("Math.negateExact(Long.MIN_VALUE + 1) -> " + Math.negateExact(Long.MIN_VALUE + 1));
// => Math.negateExact(Long.MIN_VALUE + 1) -> 9223372036854775807
```
<!-- /doctest -->

**最小值取反溢出**

<!-- doctest java/lang/Math/MathExactOverflowDemo.java#negateExact-overflow -->
```java
try {
    Math.negateExact(Integer.MIN_VALUE);
} catch (ArithmeticException ex) {
    System.out.println("negateExact(Integer.MIN_VALUE) -> " + ex.getClass().getName() + ": " + ex.getMessage());
// => negateExact(Integer.MIN_VALUE) -> java.lang.ArithmeticException: integer overflow
}
try {
    Math.negateExact(Long.MIN_VALUE);
} catch (ArithmeticException ex) {
    System.out.println("negateExact(Long.MIN_VALUE)    -> " + ex.getClass().getName() + ": " + ex.getMessage());
// => negateExact(Long.MIN_VALUE)    -> java.lang.ArithmeticException: long overflow
}
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.lang.Math#negateExact-int, java.lang.Math#negateExact-long}}

## 参见

- {{Jref java.lang.Math#abs-int}} —— 绝对值，对最小值有同样的问题
- {{Jref java.lang.Math#subtractExact-int-int}} —— 减法溢出检查
- {{Jref java.lang.Math#incrementExact-int}} —— 加 1 溢出检查
- [`Math`](../index.md) —— 这个类型的全部成员
