---
title: signum()
compat: java.lang.StrictMath#signum
---

# signum()

```java
public static double signum(double value)
public static float signum(float value)
```

## 描述

`StrictMath` 的 **`signum`** 返回参数的符号函数：参数为零时返回零，大于零时返回 `1.0`，小于零时返回 `-1.0`。

它有 `double` 与 `float` 两个重载，返回值类型分别与参数相同（`float` 重载返回 `1.0f` / `-1.0f`）。与 `x > 0 ? 1 : (x < 0 ? -1 : 0)` 的差别在于：`NaN` 会原样返回 `NaN`，`±0.0` 会保留原来的零符号。`StrictMath.signum` 直接委托给 `Math.signum`。

## 参数

<dl class="api-list">
<dt><code>value</code></dt>
<dd>要取符号函数的浮点值。</dd>
</dl>

## 返回值

返回参数的符号函数，类型与参数相同：正数返回 `1.0`（`float` 重载为 `1.0f`），负数返回 `-1.0`（`-1.0f`），零返回零。特殊情况：

| `value` | 结果 |
|---|---|
| `NaN` | `NaN` |
| `+0.0` | `+0.0` |
| `-0.0` | `-0.0`（保留负号） |
| `+Infinity` | `1.0` |
| `-Infinity` | `-1.0` |

## 示例

**基本用法**

<!-- doctest java/lang/StrictMath/StrictMathMinMaxSignumDemo.java#signum-basic -->
```java
System.out.println("StrictMath.signum(12.5)  -> " + StrictMath.signum(12.5));
// => StrictMath.signum(12.5)  -> 1.0
System.out.println("StrictMath.signum(-12.5) -> " + StrictMath.signum(-12.5));
// => StrictMath.signum(-12.5) -> -1.0
System.out.println("StrictMath.signum(0.0)   -> " + StrictMath.signum(0.0));
// => StrictMath.signum(0.0)   -> 0.0
System.out.println("StrictMath.signum(-0.0)  -> " + StrictMath.signum(-0.0) + "，1.0 / 结果 = " + (1.0 / StrictMath.signum(-0.0)));
// => StrictMath.signum(-0.0)  -> -0.0，1.0 / 结果 = -Infinity
System.out.println("StrictMath.signum(3.0f)  -> " + StrictMath.signum(3.0f));
// => StrictMath.signum(3.0f)  -> 1.0
System.out.println("StrictMath.signum(-3.0f) -> " + StrictMath.signum(-3.0f));
// => StrictMath.signum(-3.0f) -> -1.0
```
<!-- /doctest -->

**特殊值**

<!-- doctest java/lang/StrictMath/StrictMathMinMaxSignumDemo.java#signum-special -->
```java
System.out.println("StrictMath.signum(Double.NaN) -> " + StrictMath.signum(Double.NaN));
// => StrictMath.signum(Double.NaN) -> NaN
System.out.println("StrictMath.signum(Float.NaN)  -> " + StrictMath.signum(Float.NaN));
// => StrictMath.signum(Float.NaN)  -> NaN
System.out.println("StrictMath.signum(Double.POSITIVE_INFINITY) -> " + StrictMath.signum(Double.POSITIVE_INFINITY));
// => StrictMath.signum(Double.POSITIVE_INFINITY) -> 1.0
System.out.println("StrictMath.signum(Double.NEGATIVE_INFINITY) -> " + StrictMath.signum(Double.NEGATIVE_INFINITY));
// => StrictMath.signum(Double.NEGATIVE_INFINITY) -> -1.0
float zf = StrictMath.signum(-0.0f);
System.out.println("StrictMath.signum(-0.0f) -> " + zf + "，1.0f / 结果 = " + (1.0f / zf));
// => StrictMath.signum(-0.0f) -> -0.0，1.0f / 结果 = -Infinity
```
<!-- /doctest -->

对 `-0.0` 取倒数得到 `-Infinity`，可以用来说明 `signum(-0.0)` 保留的是负零而不是正零。

## 版本兼容性

{{Compat java.lang.StrictMath#signum-double, java.lang.StrictMath#signum-float}}

## 参见

- {{Jref java.lang.StrictMath#abs-double}} —— 取绝对值，与 `signum` 配合可还原原数
- {{Jref java.lang.StrictMath#copySign-double-double}} —— 复制另一个数的符号
- {{Jref java.lang.StrictMath#max-double-double}} —— 取较大值
- [`StrictMath`](../index.md) —— 这个类型的全部成员
