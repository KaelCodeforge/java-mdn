---
title: floorDiv()
compat: java.lang.StrictMath#floorDiv
---

# floorDiv()

```java
public static int floorDiv(int dividend, int divisor)
public static long floorDiv(long dividend, long divisor)
```

## 描述

`StrictMath.floorDiv` 返回不大于两个参数代数商的最大 `int` 或 `long` 值，也就是向负无穷方向取整的整数除法。

它和 `/` 运算符的区别在于负数的处理：`-7 / 2` 向零取整得 `-3`，而 `floorDiv(-7, 2)` 向负无穷取整得 `-4`，满足 `floorDiv(x, y) × y + floorMod(x, y) == x`。

## 参数

<dl class="api-list">
<dt><code>dividend</code></dt>
<dd>被除数。</dd>
<dt><code>divisor</code></dt>
<dd>除数，不能为零。</dd>
</dl>

## 返回值

返回与参数同类型（`int` 或 `long`）的向下取整商。有一个特殊的溢出情况：被除数是 `Integer.MIN_VALUE`（`long` 版本为 `Long.MIN_VALUE`）且除数是 `-1` 时发生整数溢出，结果等于 `Integer.MIN_VALUE`（`Long.MIN_VALUE`），不会抛异常。

## 异常

| 情况 | 抛出的异常 |
|---|---|
| 除数 `divisor` 为零 | `ArithmeticException` |

## 示例

**与普通除法的对比**

<!-- doctest java/lang/StrictMath/StrictMathJob019.java#floorDiv-basic -->
```java
System.out.println("floorDiv(7, 2)   -> " + StrictMath.floorDiv(7, 2));
// => floorDiv(7, 2)   -> 3
System.out.println("floorDiv(-7, 2)  -> " + StrictMath.floorDiv(-7, 2));
// => floorDiv(-7, 2)  -> -4
System.out.println("floorDiv(7, -2)  -> " + StrictMath.floorDiv(7, -2));
// => floorDiv(7, -2)  -> -4
System.out.println("-7 / 2 (普通除法) -> " + (-7 / 2));
// => -7 / 2 (普通除法) -> -3
System.out.println("floorDiv(7L, 2L) -> " + StrictMath.floorDiv(7L, 2L));
// => floorDiv(7L, 2L) -> 3
```
<!-- /doctest -->

**除数为零与最小负数的溢出**

<!-- doctest java/lang/StrictMath/StrictMathJob019.java#floorDiv-special -->
```java
try {
    StrictMath.floorDiv(1, 0);
} catch (ArithmeticException ex) {
    System.out.println("floorDiv(1, 0) -> " + ex.getClass().getName() + ": " + ex.getMessage());
// => floorDiv(1, 0) -> java.lang.ArithmeticException: / by zero
}
System.out.println("floorDiv(Integer.MIN_VALUE, -1) -> "
        + StrictMath.floorDiv(Integer.MIN_VALUE, -1));
// => floorDiv(Integer.MIN_VALUE, -1) -> -2147483648
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.lang.StrictMath#floorDiv-int-int, java.lang.StrictMath#floorDiv-long-long}}

## 参见

- {{Jref java.lang.StrictMath#floorMod}} —— 与之配套的取模，满足 `floorDiv(x, y) * y + floorMod(x, y) == x`
- {{Jref java.lang.StrictMath#floor}} —— 浮点数的向下取整
- [`StrictMath`](../index.md) —— 这个类型的全部成员
