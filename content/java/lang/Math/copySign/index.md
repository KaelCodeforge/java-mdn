---
title: copySign()
compat: java.lang.Math#copySign
---

# copySign()

```java
public static double copySign(double magnitude, double sign)
public static float copySign(float magnitude, float sign)
```

## 描述

返回第一个参数的值，但把符号换成第二个参数的符号。有 `double` 和 `float` 两个重载。

与 `StrictMath.copySign` 不同，`Math.copySign` 不要求把作为 `sign` 传入的 NaN 当作正数：实现可以把某些 NaN 当作正、某些当作负以换取性能，所以不要依赖 NaN 作符号参数时的结果。

## 参数

<dl class="api-list">
<dt><code>magnitude</code></dt>
<dd>提供结果数值大小的参数。</dd>
<dt><code>sign</code></dt>
<dd>提供结果正负号的参数。</dd>
</dl>

## 返回值

返回一个大小等于 `magnitude` 的绝对值、符号与 `sign` 相同的值。

## 示例

**复制符号**

<!-- doctest java/lang/Math/MathJob015.java#copySign-basic -->
```java
{
    System.out.println("copySign(3.0, -1.0) -> " + Math.copySign(3.0, -1.0));
// => copySign(3.0, -1.0) -> -3.0
    System.out.println("copySign(-3.0, 1.0) -> " + Math.copySign(-3.0, 1.0));
// => copySign(-3.0, 1.0) -> 3.0
    System.out.println("copySign(3.0, -0.0) -> " + Math.copySign(3.0, -0.0));
// => copySign(3.0, -0.0) -> -3.0
    System.out.println("copySign(2.5f, -1.0f) -> " + Math.copySign(2.5f, -1.0f));
// => copySign(2.5f, -1.0f) -> -2.5
    System.out.println("copySign(-2.5f, 1.0f) -> " + Math.copySign(-2.5f, 1.0f));
// => copySign(-2.5f, 1.0f) -> 2.5
}
```
<!-- /doctest -->

**无穷大、负零与 NaN**

<!-- doctest java/lang/Math/MathJob015.java#copySign-special -->
```java
{
    System.out.println("copySign(5.0, -Infinity) -> " + Math.copySign(5.0, Double.NEGATIVE_INFINITY));
// => copySign(5.0, -Infinity) -> -5.0
    System.out.println("copySign(-5.0, Infinity) -> " + Math.copySign(-5.0, Double.POSITIVE_INFINITY));
// => copySign(-5.0, Infinity) -> 5.0
    System.out.println("copySign(0.0, -1.0) 的倒数 -> " + (1.0 / Math.copySign(0.0, -1.0)));
// => copySign(0.0, -1.0) 的倒数 -> -Infinity
    System.out.println("copySign(NaN, -1.0) 仍是 NaN -> " + Double.isNaN(Math.copySign(Double.NaN, -1.0)));
// => copySign(NaN, -1.0) 仍是 NaN -> true
    System.out.println("copySign(1.0, 0.0) -> " + Math.copySign(1.0, 0.0));
// => copySign(1.0, 0.0) -> 1.0
}
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.lang.Math#copySign-double-double, java.lang.Math#copySign-float-float}}

## 参见

- {{Jref java.lang.Math#abs}} —— 取绝对值
- {{Jref java.lang.Math#signum-double}} —— 符号函数
- [`Math`](../index.md) —— 这个类型的全部成员
