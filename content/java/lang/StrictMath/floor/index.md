---
title: floor()
compat: java.lang.StrictMath#floor
---

# floor()

```java
public static double floor(double value)
```

## 描述

`StrictMath.floor` 返回不大于参数的最大 `double` 值，且该值等于某个数学整数，也就是向下取整。

结果是 `double` 类型。它与 {{Jref java.lang.StrictMath#ceil}} 方向相反：`floor(1.2)` 得 `1.0`，`floor(-1.2)` 得 `-2.0`。

## 参数

<dl class="api-list">
<dt><code>value</code></dt>
<dd>要向下取整的 <code>double</code> 值。</dd>
</dl>

## 返回值

返回 `double`，不大于参数的最大整数值。特殊情况：

| `value` | 结果 |
|---|---|
| 已经是数学整数 | 原样返回 |
| `NaN`、无穷、正零或负零 | 原样返回 |

## 示例

**基本用法**

<!-- doctest java/lang/StrictMath/StrictMathJob019.java#floor-basic -->
```java
System.out.println("floor(1.2)   -> " + StrictMath.floor(1.2));
// => floor(1.2)   -> 1.0
System.out.println("floor(-1.2)  -> " + StrictMath.floor(-1.2));
// => floor(-1.2)  -> -2.0
System.out.println("floor(3.0)   -> " + StrictMath.floor(3.0));
// => floor(3.0)   -> 3.0
System.out.println("floor(-0.0)  -> " + StrictMath.floor(-0.0));
// => floor(-0.0)  -> -0.0
System.out.println("floor(Double.NEGATIVE_INFINITY) -> " + StrictMath.floor(Double.NEGATIVE_INFINITY));
// => floor(Double.NEGATIVE_INFINITY) -> -Infinity
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.lang.StrictMath#floor}}

## 参见

- {{Jref java.lang.StrictMath#ceil}} —— 向上取整
- {{Jref java.lang.StrictMath#rint}} —— 取最近的整数
- {{Jref java.lang.StrictMath#floorDiv}} —— 整数除法向下取整
- [`StrictMath`](../index.md) —— 这个类型的全部成员
