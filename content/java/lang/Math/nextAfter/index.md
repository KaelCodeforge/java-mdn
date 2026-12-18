---
title: nextAfter()
compat: java.lang.Math#nextAfter
---

# nextAfter()

```java
public static double nextAfter(double start, double direction)
public static float nextAfter(float start, double direction)
```

## 描述

`Math` 的 **`nextAfter`** 返回与第一个参数相邻的浮点数，方向由第二个参数决定：第二个参数比第一个大，就取比它大的紧邻浮点数；比它小，就取比它小的紧邻浮点数；两者相等时返回第二个参数。有 `double` 和 `float` 两个重载。

`float` 重载的 `direction` 仍然是 `double`：它只用来判断方向，返回值仍是 `float`。想要“沿着某个方向走最小的一步”时用它；只想明确往上或往下走一步，用更直接的 {{Jref java.lang.Math#nextUp-double}} 或 {{Jref java.lang.Math#nextDown-double}}。

## 参数

<dl class="api-list">
<dt><code>start</code></dt>
<dd>起始浮点数，类型为 <code>double</code>（第一个重载）或 <code>float</code>（第二个重载）。</dd>
<dt><code>direction</code></dt>
<dd>方向指示值：它比 <code>start</code> 大就往正方向取相邻值，比 <code>start</code> 小就往负方向取，相等则返回它本身。类型始终是 <code>double</code>。</dd>
</dl>

## 返回值

返回与 `start` 相邻、朝 `direction` 方向的浮点数，类型与 `start` 相同。特殊值规则（`float` 重载把 `Double` 换成 `Float`、`double` 换成 `float`）：

| 情况 | 结果 |
|---|---|
| 任一参数是 `NaN` | `NaN` |
| 两个参数都是零（`+0.0`、`-0.0` 比较相等） | 返回 `direction` 本身，所以 `nextAfter(0.0, -0.0)` 返回 `-0.0` |
| `start` 为 `0.0`，`direction` 为正 | `Double.MIN_VALUE`（最小的正非零值） |
| `start` 为 `0.0`，`direction` 为负 | `-Double.MIN_VALUE` |
| `start` 为 `Double.MIN_VALUE` 且方向使绝对值更小 | 与 `start` 同号的零 |
| `start` 为无穷且方向使绝对值更小 | 与 `start` 同号的 `Double.MAX_VALUE` |
| `start` 为 `Double.MAX_VALUE` 且方向使绝对值更大 | 与 `start` 同号的无穷 |

## 示例

**朝指定方向取相邻浮点数**

<!-- doctest java/lang/Math/MathFloatStepsDemo.java#nextAfter-basic -->
```java
System.out.println("Math.nextAfter(1.0, 5.0)  -> " + Math.nextAfter(1.0, 5.0));
// => Math.nextAfter(1.0, 5.0)  -> 1.0000000000000002
System.out.println("Math.nextAfter(1.0, 0.0)  -> " + Math.nextAfter(1.0, 0.0));
// => Math.nextAfter(1.0, 0.0)  -> 0.9999999999999999
System.out.println("Math.nextAfter(1.0, 1.0)  -> " + Math.nextAfter(1.0, 1.0));
// => Math.nextAfter(1.0, 1.0)  -> 1.0
System.out.println("Math.nextAfter(0.0, 1.0) == Double.MIN_VALUE -> " + (Math.nextAfter(0.0, 1.0) == Double.MIN_VALUE));
// => Math.nextAfter(0.0, 1.0) == Double.MIN_VALUE -> true
double towardNeg = Math.nextAfter(0.0, -1.0);
System.out.println("Math.nextAfter(0.0, -1.0) 打印为 " + towardNeg + "，1.0 / 结果 -> " + (1.0 / towardNeg));
// => Math.nextAfter(0.0, -1.0) 打印为 -4.9E-324，1.0 / 结果 -> -Infinity
System.out.println("Math.nextAfter(1.0f, 2.0) -> " + Math.nextAfter(1.0f, 2.0));
// => Math.nextAfter(1.0f, 2.0) -> 1.0000001
System.out.println("Math.nextAfter(1.0f, 1.0) -> " + Math.nextAfter(1.0f, 1.0));
// => Math.nextAfter(1.0f, 1.0) -> 1.0
```
<!-- /doctest -->

`nextAfter(1.0, 1.0)` 因为方向与起点相等，直接返回 `1.0`；`nextAfter(0.0, -1.0)` 返回 `-Double.MIN_VALUE`，打印出来是 `-4.9E-324`，它的倒数是负无穷，说明确实是负零旁边的负数。

**边界与特殊值**

<!-- doctest java/lang/Math/MathFloatStepsDemo.java#nextAfter-special -->
```java
System.out.println("Math.nextAfter(Double.NaN, 1.0) -> " + Math.nextAfter(Double.NaN, 1.0));
// => Math.nextAfter(Double.NaN, 1.0) -> NaN
System.out.println("Math.nextAfter(1.0, Double.NaN) -> " + Math.nextAfter(1.0, Double.NaN));
// => Math.nextAfter(1.0, Double.NaN) -> NaN
System.out.println("Math.nextAfter(Double.MAX_VALUE, Double.POSITIVE_INFINITY) -> " + Math.nextAfter(Double.MAX_VALUE, Double.POSITIVE_INFINITY));
// => Math.nextAfter(Double.MAX_VALUE, Double.POSITIVE_INFINITY) -> Infinity
System.out.println("Math.nextAfter(Double.POSITIVE_INFINITY, 0.0) -> " + Math.nextAfter(Double.POSITIVE_INFINITY, 0.0));
// => Math.nextAfter(Double.POSITIVE_INFINITY, 0.0) -> 1.7976931348623157E308
System.out.println("Math.nextAfter(Double.MIN_VALUE, 0.0) -> " + Math.nextAfter(Double.MIN_VALUE, 0.0));
// => Math.nextAfter(Double.MIN_VALUE, 0.0) -> 0.0
System.out.println("Math.nextAfter(Float.MAX_VALUE, Double.POSITIVE_INFINITY) -> " + Math.nextAfter(Float.MAX_VALUE, Double.POSITIVE_INFINITY));
// => Math.nextAfter(Float.MAX_VALUE, Double.POSITIVE_INFINITY) -> Infinity
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.lang.Math#nextAfter-double-double, java.lang.Math#nextAfter-float-double}}

## 参见

- {{Jref java.lang.Math#nextUp-double}} —— 固定朝正无穷方向取相邻值
- {{Jref java.lang.Math#nextDown-double}} —— 固定朝负无穷方向取相邻值
- {{Jref java.lang.Math#ulp-double}} —— 相邻两个浮点数之间的间距
- [`Math`](../index.md) —— 这个类型的全部成员
