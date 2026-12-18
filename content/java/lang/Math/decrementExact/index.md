---
title: decrementExact()
compat: java.lang.Math#decrementExact
---

# decrementExact()

```java
public static int decrementExact(int value)
public static long decrementExact(long value)
```

## 描述

返回参数减一的结果，并在结果溢出时抛出 `ArithmeticException`。有 `int` 和 `long` 两个重载，适用于需要用 `--` 语义但不想悄悄回绕的场景。

## 参数

<dl class="api-list">
<dt><code>value</code></dt>
<dd>要减一的值。</dd>
</dl>

## 返回值

返回 `value - 1`，`int` 重载返回 `int`，`long` 重载返回 `long`。当 `value` 是该类型的最小值时减一会下溢，抛 `ArithmeticException`（消息分别是 `integer overflow` 和 `long overflow`）。

## 异常

| 情况 | 抛出的异常 |
|---|---|
| `int` 重载的参数为 `Integer.MIN_VALUE`，结果溢出 | `ArithmeticException` |
| `long` 重载的参数为 `Long.MIN_VALUE`，结果溢出 | `ArithmeticException` |

## 示例

**正常减一**

<!-- doctest java/lang/Math/MathJob015.java#decrementExact-basic -->
```java
{
    System.out.println("decrementExact(10) -> " + Math.decrementExact(10));
// => decrementExact(10) -> 9
    System.out.println("decrementExact(0) -> " + Math.decrementExact(0));
// => decrementExact(0) -> -1
    System.out.println("decrementExact(-5) -> " + Math.decrementExact(-5));
// => decrementExact(-5) -> -6
    System.out.println("decrementExact(10L) -> " + Math.decrementExact(10L));
// => decrementExact(10L) -> 9
    System.out.println("decrementExact(Integer.MIN_VALUE + 1) -> "
            + Math.decrementExact(Integer.MIN_VALUE + 1));
// => decrementExact(Integer.MIN_VALUE + 1) -> -2147483648
}
```
<!-- /doctest -->

**下溢抛异常**

<!-- doctest java/lang/Math/MathJob015.java#decrementExact-overflow -->
```java
{
    try {
        Math.decrementExact(Integer.MIN_VALUE);
        System.out.println("未抛异常");
// => int 溢出 -> java.lang.ArithmeticException: integer overflow
    } catch (ArithmeticException ex) {
        System.out.println("int 溢出 -> " + ex.getClass().getName() + ": " + ex.getMessage());
// => long 溢出 -> java.lang.ArithmeticException: long overflow
    }
    try {
        Math.decrementExact(Long.MIN_VALUE);
        System.out.println("未抛异常");
    } catch (ArithmeticException ex) {
        System.out.println("long 溢出 -> " + ex.getClass().getName() + ": " + ex.getMessage());
    }
}
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.lang.Math#decrementExact-int, java.lang.Math#decrementExact-long}}

## 参见

- {{Jref java.lang.Math#incrementExact-int}} —— 溢出时抛异常的加一
- {{Jref java.lang.Math#addExact-int-int}} —— 溢出时抛异常的加法
- {{Jref java.lang.Math#negateExact-int}} —— 溢出时抛异常的取负
- [`Math`](../index.md) —— 这个类型的全部成员
