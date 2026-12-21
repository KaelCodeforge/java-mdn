---
title: ceil()
compat: java.lang.Math#ceil
---

# ceil()

```java
public static double ceil(double value)
```

## 描述

向上取整：返回大于或等于参数、且等于某个数学整数的最小 `double` 值（最接近负无穷的那个）。特殊情况：

- 如果参数值已经等于某个数学整数，则结果与参数相同。
- 如果参数为 `NaN`、无穷大、正零或负零，则结果与参数相同。
- 如果参数值小于零但大于 `-1.0`，则结果为负零。

注意 `Math.ceil(x)` 的值恰好等于 `-Math.floor(-x)` 的值。

## 参数

<dl class="api-list">
<dt><code>value</code></dt>
<dd>要向上取整的值。</dd>
</dl>

## 返回值

返回 `double` 类型的最小整数值。特殊情况：参数本身已经是数学整数时返回原值；参数为 NaN、无穷大、正零或负零时也原样返回；参数在 -1.0 与 0 之间（不含 -1.0）时返回负零。`Math.ceil(x)` 恒等于 `-Math.floor(-x)`。

## 示例

**正数与负数的取整**

<!-- doctest java/lang/Math/MathJob015.java#ceil-basic -->
```java
{
    System.out.println("ceil(2.1) -> " + Math.ceil(2.1));
// => ceil(2.1) -> 3.0
    System.out.println("ceil(2.0) -> " + Math.ceil(2.0));
// => ceil(2.0) -> 2.0
    System.out.println("ceil(-2.1) -> " + Math.ceil(-2.1));
// => ceil(-2.1) -> -2.0
    System.out.println("ceil(-2.9) -> " + Math.ceil(-2.9));
// => ceil(-2.9) -> -2.0
    System.out.println("ceil(1.0 / 3) 约等于 1 -> " + fmt(Math.ceil(1.0 / 3)));
// => ceil(1.0 / 3) 约等于 1 -> 1.000000
}
```
<!-- /doctest -->

**负零与特殊值**

<!-- doctest java/lang/Math/MathJob015.java#ceil-special -->
```java
{
    System.out.println("ceil(-0.5) 是负零，倒数 -> " + (1.0 / Math.ceil(-0.5)));
// => ceil(-0.5) 是负零，倒数 -> -Infinity
    System.out.println("ceil(-0.0) 的倒数 -> " + (1.0 / Math.ceil(-0.0)));
// => ceil(-0.0) 的倒数 -> -Infinity
    System.out.println("ceil(NaN) -> " + Math.ceil(Double.NaN));
// => ceil(NaN) -> NaN
    System.out.println("ceil(Infinity) -> " + Math.ceil(Double.POSITIVE_INFINITY));
// => ceil(Infinity) -> Infinity
    System.out.println("ceil(x) == -floor(-x) -> "
            + (Math.ceil(2.3) == -Math.floor(-2.3)));
// => ceil(x) == -floor(-x) -> true
}
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.lang.Math#ceil}}

## 参见

- {{Jref java.lang.Math#floor}} —— 向下取整
- {{Jref java.lang.Math#rint}} —— 取最接近的整数
- {{Jref java.lang.Math#round-double}} —— 四舍五入到整数
- [`Math`](../index.md) —— 这个类型的全部成员
