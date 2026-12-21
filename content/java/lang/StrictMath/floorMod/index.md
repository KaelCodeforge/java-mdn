---
title: floorMod()
compat: java.lang.StrictMath#floorMod
---

# floorMod()

```java
public static int floorMod(int dividend, int divisor)
public static long floorMod(long dividend, long divisor)
```

## 描述

`StrictMath.floorMod` 返回整数参数的取模（floor modulus），定义为 `x - (floorDiv(x, y) * y)`，结果与除数 `y` 同号，并落在 `-abs(y)` 与 `+abs(y)` 之间。

它和 `%` 运算符的区别在于负数：`-7 % 3` 得 `-1`（符号跟随被除数），而 `floorMod(-7, 3)` 得 `2`（符号跟随除数）。两者满足 `floorDiv(x, y) * y + floorMod(x, y) == x`。

## 参数

<dl class="api-list">
<dt><code>dividend</code></dt>
<dd>被除数。</dd>
<dt><code>divisor</code></dt>
<dd>除数，不能为零。</dd>
</dl>

## 返回值

返回与参数同类型（`int` 或 `long`）的余数 `dividend - (floorDiv(dividend, divisor) * divisor)`。

## 异常

| 情况 | 抛出的异常 |
|---|---|
| 除数 `divisor` 为零 | `ArithmeticException` |

## 示例

**与 `%` 运算符的对比**

<!-- doctest java/lang/StrictMath/StrictMathJob019.java#floorMod-basic -->
```java
System.out.println("floorMod(7, 3)   -> " + StrictMath.floorMod(7, 3));
// => floorMod(7, 3)   -> 1
System.out.println("floorMod(-7, 3)  -> " + StrictMath.floorMod(-7, 3));
// => floorMod(-7, 3)  -> 2
System.out.println("floorMod(7, -3)  -> " + StrictMath.floorMod(7, -3));
// => floorMod(7, -3)  -> -2
System.out.println("-7 % 3 (余数运算符) -> " + (-7 % 3));
// => -7 % 3 (余数运算符) -> -1
System.out.println("floorMod(7L, 3L) -> " + StrictMath.floorMod(7L, 3L));
// => floorMod(7L, 3L) -> 1
```
<!-- /doctest -->

**除数为零与边界值**

<!-- doctest java/lang/StrictMath/StrictMathJob019.java#floorMod-special -->
```java
try {
    StrictMath.floorMod(1, 0);
} catch (ArithmeticException ex) {
    System.out.println("floorMod(1, 0) -> " + ex.getClass().getName() + ": " + ex.getMessage());
// => floorMod(1, 0) -> java.lang.ArithmeticException: / by zero
}
System.out.println("floorMod(-1, Integer.MIN_VALUE) -> "
        + StrictMath.floorMod(-1, Integer.MIN_VALUE));
// => floorMod(-1, Integer.MIN_VALUE) -> -1
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.lang.StrictMath#floorMod-int-int, java.lang.StrictMath#floorMod-long-long}}

## 参见

- {{Jref java.lang.StrictMath#floorDiv}} —— 与之配套的向下取整除法
- {{Jref java.lang.StrictMath#abs}} —— 计算范围的边界来源
- [`StrictMath`](../index.md) —— 这个类型的全部成员
