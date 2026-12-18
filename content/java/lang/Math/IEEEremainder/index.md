---
title: IEEEremainder()
compat: java.lang.Math#IEEEremainder
---

# IEEEremainder()

```java
public static double IEEEremainder(double dividend, double divisor)
```

## 描述

按 IEEE 754 标准计算两个参数的余数。数学上余数等于 `f1 - f2 * n`，其中 `n` 是最接近精确商 `f1 / f2` 的整数；如果 `f1 / f2` 恰好夹在两个整数正中间，则 `n` 取偶数。余数为零时，符号与被除数 `f1` 相同。

它和 `%` 运算符不同：`%` 的商向零截断，`IEEEremainder` 的商取最接近的整数（整中点取偶），例如 `IEEEremainder(5.0, 3.0)` 是 `-1.0`，而 `5.0 % 3.0` 是 `2.0`。

## 参数

<dl class="api-list">
<dt><code>dividend</code></dt>
<dd>被除数（规范记作 f1）。</dd>
<dt><code>divisor</code></dt>
<dd>除数（规范记作 f2）。</dd>
</dl>

## 返回值

返回 `double` 类型的余数。

特殊情况：

- 任一参数为 NaN、被除数为无穷大，或除数为正零或负零时，结果为 NaN。
- 被除数为有限值而除数为无穷大时，结果等于被除数。

## 示例

**与 % 运算符的差异**

<!-- doctest java/lang/Math/MathJob015.java#IEEEremainder-basic -->
```java
{
    System.out.println("IEEEremainder(5.0, 2.0) -> " + Math.IEEEremainder(5.0, 2.0));
// => IEEEremainder(5.0, 2.0) -> 1.0
    System.out.println("IEEEremainder(5.0, 3.0) -> " + Math.IEEEremainder(5.0, 3.0));
// => IEEEremainder(5.0, 3.0) -> -1.0
    System.out.println("IEEEremainder(-5.0, 3.0) -> " + Math.IEEEremainder(-5.0, 3.0));
// => IEEEremainder(-5.0, 3.0) -> 1.0
    System.out.println("IEEEremainder(5.0, 2.5) -> " + Math.IEEEremainder(5.0, 2.5));
// => IEEEremainder(5.0, 2.5) -> 0.0
    System.out.println("IEEEremainder(7.0, 3.0) -> " + Math.IEEEremainder(7.0, 3.0));
// => IEEEremainder(7.0, 3.0) -> 1.0
    System.out.println("对比 % 运算符 5.0 % 3.0 -> " + (5.0 % 3.0));
// => 对比 % 运算符 5.0 % 3.0 -> 2.0
    System.out.println("对比 % 运算符 7.0 % 3.0 -> " + (7.0 % 3.0));
// => 对比 % 运算符 7.0 % 3.0 -> 1.0
}
```
<!-- /doctest -->

**零的符号与特殊值**

<!-- doctest java/lang/Math/MathJob015.java#IEEEremainder-special -->
```java
{
    System.out.println("被除数为 -5.0、余数为零时带负号 -> " + Math.IEEEremainder(-5.0, 2.5));
// => 被除数为 -5.0、余数为零时带负号 -> -0.0
    System.out.println("其倒数 -> " + (1.0 / Math.IEEEremainder(-5.0, 2.5)));
// => 其倒数 -> -Infinity
    System.out.println("除数为无限大 -> " + Math.IEEEremainder(5.0, Double.POSITIVE_INFINITY));
// => 除数为无限大 -> 5.0
    System.out.println("被除数为 NaN -> " + Math.IEEEremainder(Double.NaN, 2.0));
// => 被除数为 NaN -> NaN
    System.out.println("除数为 0 -> " + Math.IEEEremainder(5.0, 0.0));
// => 除数为 0 -> NaN
    System.out.println("被除数为无限大 -> " + Math.IEEEremainder(Double.POSITIVE_INFINITY, 2.0));
// => 被除数为无限大 -> NaN
}
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.lang.Math#IEEEremainder}}

## 参见

- {{Jref java.lang.Math#floorMod-int-int}} —— 符号跟随除数的取模
- {{Jref java.lang.Math#floorDiv-int-int}} —— 向负无穷取整的除法
- {{Jref java.lang.Math#rint}} —— 取最接近的整数（中点取偶）
- [`Math`](../index.md) —— 这个类型的全部成员
