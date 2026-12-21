---
title: sqrt()
compat: java.lang.Math#sqrt
---

# sqrt()

```java
public static double sqrt(double value)
```

## 描述

`Math` 的 **`sqrt`** 返回 `double` 值的正平方根，而且是**正确舍入**的：结果与真实数学平方根最接近的那个 `double`。

它是 `Math` 里少数保证正确舍入（误差不超过 0.5 ulp）的方法。对负数不抛异常，而是返回 `NaN`；调用前若需要区分“负数错误”和“正常 `NaN`”，要自行检查参数符号。

## 参数

<dl class="api-list">
<dt><code>value</code></dt>
<dd>被开方的值，类型为 <code>double</code>；有效实数范围是非负数，负数返回 <code>NaN</code>。</dd>
</dl>

## 返回值

返回 `value` 的正平方根，类型为 `double`。其他情况按以下规则返回，结果是最接近真实数学平方根的 `double`：

| `value` | 结果 |
|---|---|
| `NaN` 或小于 `0` | `NaN` |
| `Double.POSITIVE_INFINITY` | `Double.POSITIVE_INFINITY` |
| `+0.0` 或 `-0.0` | 原样返回（`-0.0` 返回 `-0.0`） |
| 其余非负数 | 最接近真实平方根的那个 `double` |

## 示例

**基本用法**

<!-- doctest java/lang/Math/MathLogTrigDemo.java#sqrt-basic -->
```java
System.out.println("Math.sqrt(16.0) -> " + Math.sqrt(16.0));
// => Math.sqrt(16.0) -> 4.0
System.out.println("Math.sqrt(2.0)  -> " + Math.sqrt(2.0));
// => Math.sqrt(2.0)  -> 1.4142135623730951
System.out.println("Math.sqrt(0.0)  -> " + Math.sqrt(0.0));
// => Math.sqrt(0.0)  -> 0.0
System.out.println("Math.sqrt(-0.0) -> " + Math.sqrt(-0.0));
// => Math.sqrt(-0.0) -> -0.0
```
<!-- /doctest -->

`sqrt(-0.0)` 打印为 `-0.0`，负零被原样保留。

**负数、NaN 与无穷**

<!-- doctest java/lang/Math/MathLogTrigDemo.java#sqrt-special -->
```java
System.out.println("Math.sqrt(-4.0) -> " + Math.sqrt(-4.0));
// => Math.sqrt(-4.0) -> NaN
System.out.println("Math.sqrt(Double.NaN) -> " + Math.sqrt(Double.NaN));
// => Math.sqrt(Double.NaN) -> NaN
System.out.println("Math.sqrt(Double.POSITIVE_INFINITY) -> " + Math.sqrt(Double.POSITIVE_INFINITY));
// => Math.sqrt(Double.POSITIVE_INFINITY) -> Infinity
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.lang.Math#sqrt}}

## 参见

- {{Jref java.lang.Math#pow}} —— 一般幂运算，`pow(x, 0.5)` 不如 `sqrt` 精确
- {{Jref java.lang.Math#cbrt}} —— 立方根
- {{Jref java.lang.Math#hypot}} —— 直角三角形的斜边，避免中间结果溢出
- [`Math`](../index.md) —— 这个类型的全部成员
