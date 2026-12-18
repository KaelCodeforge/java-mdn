---
title: floorDiv()
compat: java.lang.Math#floorDiv
---

# floorDiv()

```java
public static int floorDiv(int dividend, int divisor)
public static long floorDiv(long dividend, long divisor)
```

## 描述

返回小于或等于两参数代数商的最大整数，也就是向下取整（向负无穷取整）的整数除法。有 `int` 和 `long` 两个重载。

普通的 `/` 向零截断，`floorDiv` 向负无穷取整，因此两参数异号且不能整除时结果不同：

- 两参数同号时与 `/` 结果相同，例如 `floorDiv(4, 3) == 1`、`4 / 3 == 1`。
- 两参数异号时商会是负数，`floorDiv` 返回小于或等于商的那个更小的整数，例如 `floorDiv(-4, 3) == -2`，而 `-4 / 3 == -1`。

## 参数

<dl class="api-list">
<dt><code>dividend</code></dt>
<dd>被除数。</dd>
<dt><code>divisor</code></dt>
<dd>除数。</dd>
</dl>

## 返回值

返回小于或等于代数商的最大 `int` / `long` 值。有一个特殊情况：被除数为 `Integer.MIN_VALUE`（或 `Long.MIN_VALUE`）且除数为 `-1` 时发生整数溢出，结果是 `Integer.MIN_VALUE`（或 `Long.MIN_VALUE`）。除数为 0 时抛 `ArithmeticException`。

## 异常

| 情况 | 抛出的异常 |
|---|---|
| 除数 `divisor` 为 0 | `ArithmeticException` |

## 示例

**与 `/` 运算符对比**

<!-- doctest java/lang/Math/MathJob015.java#floorDiv-basic -->
```java
{
    System.out.println("floorDiv(4, 3) -> " + Math.floorDiv(4, 3) + "，4 / 3 -> " + (4 / 3));
// => floorDiv(4, 3) -> 1，4 / 3 -> 1
    System.out.println("floorDiv(-4, 3) -> " + Math.floorDiv(-4, 3) + "，-4 / 3 -> " + (-4 / 3));
// => floorDiv(-4, 3) -> -2，-4 / 3 -> -1
    System.out.println("floorDiv(4, -3) -> " + Math.floorDiv(4, -3) + "，4 / -3 -> " + (4 / -3));
// => floorDiv(4, -3) -> -2，4 / -3 -> -1
    System.out.println("floorDiv(-4, -3) -> " + Math.floorDiv(-4, -3));
// => floorDiv(-4, -3) -> 1
    System.out.println("floorDiv(6, 3) -> " + Math.floorDiv(6, 3));
// => floorDiv(6, 3) -> 2
    System.out.println("floorDiv(7L, 2L) -> " + Math.floorDiv(7L, 2L));
// => floorDiv(7L, 2L) -> 3
    System.out.println("floorDiv(-7L, 2L) -> " + Math.floorDiv(-7L, 2L));
// => floorDiv(-7L, 2L) -> -4
}
```
<!-- /doctest -->

**溢出边界与除零**

<!-- doctest java/lang/Math/MathJob015.java#floorDiv-special -->
```java
{
    System.out.println("floorDiv(Integer.MIN_VALUE, -1) 溢出得 MIN_VALUE -> "
            + (Math.floorDiv(Integer.MIN_VALUE, -1) == Integer.MIN_VALUE));
// => floorDiv(Integer.MIN_VALUE, -1) 溢出得 MIN_VALUE -> true
    System.out.println("floorDiv(Long.MIN_VALUE, -1L) 溢出得 MIN_VALUE -> "
            + (Math.floorDiv(Long.MIN_VALUE, -1L) == Long.MIN_VALUE));
// => floorDiv(Long.MIN_VALUE, -1L) 溢出得 MIN_VALUE -> true
    try {
        Math.floorDiv(1, 0);
    } catch (ArithmeticException ex) {
        System.out.println("除数为 0 -> " + ex.getClass().getName() + ": " + ex.getMessage());
// => 除数为 0 -> java.lang.ArithmeticException: / by zero
    }
    try {
        Math.floorDiv(1L, 0L);
    } catch (ArithmeticException ex) {
        System.out.println("long 除数为 0 -> " + ex.getClass().getName() + ": " + ex.getMessage());
// => long 除数为 0 -> java.lang.ArithmeticException: / by zero
    }
}
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.lang.Math#floorDiv-int-int, java.lang.Math#floorDiv-long-long}}

## 参见

- {{Jref java.lang.Math#floorMod-int-int}} —— 配套的向下取模
- {{Jref java.lang.Math#floor}} —— 浮点数的向下取整
- [`Math`](../index.md) —— 这个类型的全部成员
