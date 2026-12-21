---
title: incrementExact()
compat: java.lang.Math#incrementExact
---

# incrementExact()

```java
public static int incrementExact(int value)
public static long incrementExact(long value)
```

## 描述

`Math` 的 **`incrementExact`** 返回参数加 1 的结果；如果结果超出对应整数类型的范围，就抛 `ArithmeticException`，而不是像 `++` 那样静默回绕。有 `int` 和 `long` 两个重载。

`++` 在 `Integer.MAX_VALUE` 上加一会变成 `Integer.MIN_VALUE`，溢出没有任何提示。需要确认运算没溢出时用这个方法，把隐藏的错误变成显眼的异常。

## 参数

<dl class="api-list">
<dt><code>value</code></dt>
<dd>要加 1 的整数，类型是 <code>int</code> 或 <code>long</code>。</dd>
</dl>

## 返回值

返回 `value + 1` 的结果，类型与参数相同（`int` 重载返回 `int`，`long` 重载返回 `long`）。只有 `Integer.MAX_VALUE`（`int` 重载）和 `Long.MAX_VALUE`（`long` 重载）会溢出，溢出时不返回而抛异常；最小值 `Integer.MIN_VALUE`、`Long.MIN_VALUE` 加 1 是安全的。

## 异常

| 情况 | 抛出的异常 |
|---|---|
| `int` 重载，`value` 为 `Integer.MAX_VALUE`，结果超出 `int` 范围 | `ArithmeticException`，消息为 `integer overflow` |
| `long` 重载，`value` 为 `Long.MAX_VALUE`，结果超出 `long` 范围 | `ArithmeticException`，消息为 `long overflow` |

## 示例

**正常递增**

<!-- doctest java/lang/Math/MathExactOverflowDemo.java#incrementExact-basic -->
```java
System.out.println("Math.incrementExact(41)   -> " + Math.incrementExact(41));
// => Math.incrementExact(41)   -> 42
System.out.println("Math.incrementExact(-1)   -> " + Math.incrementExact(-1));
// => Math.incrementExact(-1)   -> 0
System.out.println("Math.incrementExact(41L)  -> " + Math.incrementExact(41L));
// => Math.incrementExact(41L)  -> 42
System.out.println("Math.incrementExact(Long.MIN_VALUE) -> " + Math.incrementExact(Long.MIN_VALUE));
// => Math.incrementExact(Long.MIN_VALUE) -> -9223372036854775807
```
<!-- /doctest -->

**溢出时抛出 ArithmeticException**

<!-- doctest java/lang/Math/MathExactOverflowDemo.java#incrementExact-overflow -->
```java
try {
    Math.incrementExact(Integer.MAX_VALUE);
} catch (ArithmeticException ex) {
    System.out.println("incrementExact(Integer.MAX_VALUE) -> " + ex.getClass().getName() + ": " + ex.getMessage());
// => incrementExact(Integer.MAX_VALUE) -> java.lang.ArithmeticException: integer overflow
}
try {
    Math.incrementExact(Long.MAX_VALUE);
} catch (ArithmeticException ex) {
    System.out.println("incrementExact(Long.MAX_VALUE)    -> " + ex.getClass().getName() + ": " + ex.getMessage());
// => incrementExact(Long.MAX_VALUE)    -> java.lang.ArithmeticException: long overflow
}
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.lang.Math#incrementExact-int, java.lang.Math#incrementExact-long}}

## 参见

- {{Jref java.lang.Math#decrementExact-int}} —— 反向操作：减 1 并检查下溢
- {{Jref java.lang.Math#addExact-int-int}} —— 通用的加法溢出检查
- {{Jref java.lang.Math#negateExact-int}} —— 取相反数并检查溢出
- [`Math`](../index.md) —— 这个类型的全部成员
