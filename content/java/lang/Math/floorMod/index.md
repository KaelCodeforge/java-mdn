---
title: floorMod()
compat: java.lang.Math#floorMod
---

# floorMod()

```java
public static int floorMod(int dividend, int divisor)
public static long floorMod(long dividend, long divisor)
```

## 描述

返回两个参数的向下取模（floor modulus），定义为 `x - (floorDiv(x, y) * y)`：结果的符号与除数 `y` 相同，取值范围在 `-abs(y)` 与 `+abs(y)` 之间（开区间）。有 `int` 和 `long` 两个重载。

它和 `%` 运算符的差异来自 `floorDiv` 与 `/` 取整方向不同。符号未知而又需要正的模数时，可以写成 `(floorMod(x, y) + abs(y)) % abs(y)`。

## 参数

<dl class="api-list">
<dt><code>dividend</code></dt>
<dd>被除数。</dd>
<dt><code>divisor</code></dt>
<dd>除数。</dd>
</dl>

## 返回值

返回 `int` / `long` 类型的向下取模结果，满足 `floorDiv(x, y) * y + floorMod(x, y) == x`。与 `%` 运算符的对比如下：

| 表达式 | `floorMod` | `%` |
|---|---|---|
| 同号，如 `(4, 3)` | `1` | `1` |
| `(-4, 3)` | `2` | `-1` |
| `(4, -3)` | `-2` | `1` |
| `(-4, -3)` | `-1` | `-1` |

除数为 0 时抛 `ArithmeticException`。

## 异常

| 情况 | 抛出的异常 |
|---|---|
| 除数 `divisor` 为 0 | `ArithmeticException` |

## 示例

**与 % 运算符对比**

<!-- doctest java/lang/Math/MathJob015.java#floorMod-basic -->
```java
{
    System.out.println("floorMod(4, 3) -> " + Math.floorMod(4, 3) + "，4 % 3 -> " + (4 % 3));
// => floorMod(4, 3) -> 1，4 % 3 -> 1
    System.out.println("floorMod(-4, 3) -> " + Math.floorMod(-4, 3) + "，-4 % 3 -> " + (-4 % 3));
// => floorMod(-4, 3) -> 2，-4 % 3 -> -1
    System.out.println("floorMod(4, -3) -> " + Math.floorMod(4, -3) + "，4 % -3 -> " + (4 % -3));
// => floorMod(4, -3) -> -2，4 % -3 -> 1
    System.out.println("floorMod(-4, -3) -> " + Math.floorMod(-4, -3) + "，-4 % -3 -> " + (-4 % -3));
// => floorMod(-4, -3) -> -1，-4 % -3 -> -1
    System.out.println("floorMod(5L, 3L) -> " + Math.floorMod(5L, 3L));
// => floorMod(5L, 3L) -> 2
    System.out.println("floorMod(-5L, 3L) -> " + Math.floorMod(-5L, 3L));
// => floorMod(-5L, 3L) -> 1
    System.out.println("floorDiv * y + floorMod == x -> "
            + (Math.floorDiv(-17, 5) * 5 + Math.floorMod(-17, 5) == -17));
// => floorDiv * y + floorMod == x -> true
}
```
<!-- /doctest -->

**符号跟随除数与除零**

<!-- doctest java/lang/Math/MathJob015.java#floorMod-special -->
```java
{
    try {
        Math.floorMod(1, 0);
    } catch (ArithmeticException ex) {
        System.out.println("除数为 0 -> " + ex.getClass().getName() + ": " + ex.getMessage());
// => 除数为 0 -> java.lang.ArithmeticException: / by zero
    }
    try {
        Math.floorMod(1L, 0L);
    } catch (ArithmeticException ex) {
        System.out.println("long 除数为 0 -> " + ex.getClass().getName() + ": " + ex.getMessage());
// => long 除数为 0 -> java.lang.ArithmeticException: / by zero
    }
    System.out.println("符号跟随除数 -> "
            + (Math.floorMod(4, -3) < 0 && Math.floorMod(-4, 3) > 0));
// => 符号跟随除数 -> true
    System.out.println("floorMod(-8, -3) -> " + Math.floorMod(-8, -3));
// => floorMod(-8, -3) -> -2
}
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.lang.Math#floorMod-int-int, java.lang.Math#floorMod-long-long}}

## 参见

- {{Jref java.lang.Math#floorDiv-int-int}} —— 配套的向下取整除法
- {{Jref java.lang.Math#IEEEremainder}} —— 浮点数的 IEEE 余数
- [`Math`](../index.md) —— 这个类型的全部成员
