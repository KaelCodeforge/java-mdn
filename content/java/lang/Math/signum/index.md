---
title: signum()
compat: java.lang.Math#signum
---

# signum()

```java
public static double signum(double value)
public static float signum(float value)
```

## 描述

`Math` 的 **`signum`** 返回参数的符号函数值：大于 0 返回 `1.0`，小于 0 返回 `-1.0`，等于 0 返回参数本身（保留 `+0.0` 或 `-0.0` 的符号）。有 `double` 和 `float` 两个重载。

`Integer.signum` 那样的整数符号函数很好写，但浮点数有 `NaN` 和带符号的零，手写 `value > 0 ? 1 : value < 0 ? -1 : 0` 会把 `-0.0` 变成 `+0.0`（符号丢失）、把 `NaN` 变成 `0`。`Math.signum` 明确规定这两类输入的结果，需要判断符号位并保留它们时用它。

## 参数

<dl class="api-list">
<dt><code>value</code></dt>
<dd>要求符号的浮点数，类型为 <code>double</code> 或 <code>float</code>。</dd>
</dl>

## 返回值

返回该参数的符号函数值，类型与参数相同（`double` 重载返回 `double`，`float` 重载返回 `float` 的 `1.0f`、`-1.0f` 或零）。特殊情况：

| 参数 | 结果 |
|---|---|
| 大于 0（含 `+Infinity`） | `1.0`（`float` 重载为 `1.0f`） |
| 小于 0（含 `-Infinity`） | `-1.0`（`float` 重载为 `-1.0f`） |
| `+0.0` | `+0.0`（原样返回） |
| `-0.0` | `-0.0`（符号保留，不变成正零） |
| `NaN` | `NaN` |

## 示例

**double 与 float 两个重载**

<!-- doctest java/lang/Math/MathMinMaxSignumDemo.java#signum-basic -->
```java
System.out.println("Math.signum(3.5)  -> " + Math.signum(3.5));
// => Math.signum(3.5)  -> 1.0
System.out.println("Math.signum(-2.0) -> " + Math.signum(-2.0));
// => Math.signum(-2.0) -> -1.0
System.out.println("Math.signum(0.0)  -> " + Math.signum(0.0));
// => Math.signum(0.0)  -> 0.0
System.out.println("Math.signum(-0.0) -> " + Math.signum(-0.0));
// => Math.signum(-0.0) -> -0.0
System.out.println("Math.signum(-0.0f) -> " + Math.signum(-0.0f));
// => Math.signum(-0.0f) -> -0.0
System.out.println("Math.signum(0.25f) -> " + Math.signum(0.25f));
// => Math.signum(0.25f) -> 1.0
System.out.println("Math.signum(Double.NaN) -> " + Math.signum(Double.NaN));
// => Math.signum(Double.NaN) -> NaN
System.out.println("Math.signum(Float.NaN)  -> " + Math.signum(Float.NaN));
// => Math.signum(Float.NaN)  -> NaN
```
<!-- /doctest -->

`signum(-0.0)` 打印为 `-0.0`，`signum(Double.NaN)` 返回 `NaN`，两者都没有被简单三元表达式误处理。

## 版本兼容性

{{Compat java.lang.Math#signum-double, java.lang.Math#signum-float}}

## 参见

- {{Jref java.lang.Math#abs-double}} —— 取绝对值，与 signum 相乘可还原原值
- {{Jref java.lang.Math#max-double-double}} —— 正负零的严格比较规则
- {{Jref java.lang.Math#copySign-double-double}} —— 只复制符号位
- [`Math`](../index.md) —— 这个类型的全部成员
