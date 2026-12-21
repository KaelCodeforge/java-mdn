---
title: hypot()
compat: java.lang.StrictMath#hypot
---

# hypot()

```java
public static double hypot(double value, double other)
```

## 描述

`StrictMath.hypot` 计算 `√(x² + y²)`，即直角边长度为 `x`、`y` 的斜边长度，过程中不会出现中间溢出或下溢。

直接算 `sqrt(x * x + y * y)` 在很大的数上会先平方溢出成无穷，或者很小的数平方下溢成零；`hypot` 通过先按比例缩放避免了这个问题。

## 参数

<dl class="api-list">
<dt><code>value</code></dt>
<dd>一条直角边的长度。</dd>
<dt><code>other</code></dt>
<dd>另一条直角边的长度。</dd>
</dl>

## 返回值

返回 `double`，即 `√(value² + other²)`。特殊情况：

| 情况 | 结果 |
|---|---|
| 任一参数是无穷（即使另一个是 `NaN`） | 正无穷 |
| 任一参数是 `NaN` 且两者都不是无穷 | `NaN` |

## 示例

**基本用法与防溢出**

<!-- doctest java/lang/StrictMath/StrictMathJob019.java#hypot-basic -->
```java
System.out.println("hypot(3.0, 4.0) -> " + StrictMath.hypot(3.0, 4.0));
// => hypot(3.0, 4.0) -> 5.0
System.out.println("hypot(5.0, 0.0) -> " + StrictMath.hypot(5.0, 0.0));
// => hypot(5.0, 0.0) -> 5.0
System.out.println("hypot(1e200, 1e200) -> " + StrictMath.hypot(1e200, 1e200));
// => hypot(1e200, 1e200) -> 1.414213562373095E200
System.out.println("sqrt(1e200*1e200 + 1e200*1e200) -> "
        + StrictMath.sqrt(1e200 * 1e200 + 1e200 * 1e200));
// => sqrt(1e200*1e200 + 1e200*1e200) -> Infinity
```
<!-- /doctest -->

最后两行对比：`1e200` 的平方已经超出 `double` 范围，直接用 `sqrt` 计算得到 `Infinity`，而 `hypot(1e200, 1e200)` 正确得到约 `1.414213562373095E200`。

**特殊值**

<!-- doctest java/lang/StrictMath/StrictMathJob019.java#hypot-special -->
```java
System.out.println("hypot(Double.POSITIVE_INFINITY, Double.NaN) -> "
        + StrictMath.hypot(Double.POSITIVE_INFINITY, Double.NaN));
// => hypot(Double.POSITIVE_INFINITY, Double.NaN) -> Infinity
System.out.println("hypot(Double.NaN, 1.0) -> " + StrictMath.hypot(Double.NaN, 1.0));
// => hypot(Double.NaN, 1.0) -> NaN
```
<!-- /doctest -->

只要有一个参数是无穷，另一个即使是 `NaN`，结果也是正无穷。

## 版本兼容性

{{Compat java.lang.StrictMath#hypot}}

## 参见

- {{Jref java.lang.StrictMath#sqrt}} —— 平方根
- {{Jref java.lang.StrictMath#atan2}} —— 由直角坐标求角度
- {{Jref java.lang.StrictMath#pow}} —— 幂运算
- [`StrictMath`](../index.md) —— 这个类型的全部成员
