---
title: nextAfter()
compat: java.lang.StrictMath#nextAfter
---

# nextAfter()

```java
public static double nextAfter(double start, double direction)
public static float nextAfter(float start, double direction)
```

## 描述

`StrictMath` 的 **`nextAfter`** 返回朝 `direction` 方向、与 `start` 相邻的下一个浮点数。

浮点数并不连续，任意两个相邻可表示的 `double`（或 `float`）之间都有固定间隔。`nextAfter(start, direction)` 沿 `direction` 所指的方向移动一个 ulp：`direction > start` 时取略大的相邻值，`direction < start` 时取略小的相邻值；两个参数相等时按约定返回 `direction`（`float` 重载返回与 `direction` 等价的 `float`）。`StrictMath.nextAfter` 直接委托给 `Math.nextAfter`。

## 参数

<dl class="api-list">
<dt><code>start</code></dt>
<dd>起始浮点值。</dd>
<dt><code>direction</code></dt>
<dd>指出应返回 <code>start</code> 的哪个邻居、还是 <code>start</code> 本身；<code>float</code> 重载中该参数仍是 <code>double</code>。</dd>
</dl>

## 返回值

返回朝 `direction` 方向与 `start` 相邻的浮点数，类型与 `start` 相同。`start` 与 `direction` 数值相等时，`double` 重载返回 `direction` 本身，`float` 重载返回与 `direction` 等价的 `float`。特殊情况：

| 情况 | 结果 |
|---|---|
| 任一参数是 `NaN` | `NaN` |
| 两个参数都是有符号零 | 原样返回 `direction`（`float` 重载返回与之等价的值），零的符号按 `direction` 决定 |
| `start` 是 `±MIN_VALUE` 且要朝更小绝对值移动 | 与 `start` 同符号的零 |
| `start` 是无穷且要朝更小绝对值移动 | 与 `start` 同符号的 `MAX_VALUE` |
| `start` 是 `±MAX_VALUE` 且要朝更大绝对值移动 | 与 `start` 同符号的无穷 |

## 示例

**基本用法**

<!-- doctest java/lang/StrictMath/StrictMathFloatStepsDemo.java#nextAfter-basic -->
```java
System.out.println("StrictMath.nextAfter(1.0, 2.0)  -> " + bits(StrictMath.nextAfter(1.0, 2.0)));
// => StrictMath.nextAfter(1.0, 2.0)  -> 0x1.0000000000001p0
System.out.println("StrictMath.nextAfter(1.0, 0.0)  -> " + bits(StrictMath.nextAfter(1.0, 0.0)));
// => StrictMath.nextAfter(1.0, 0.0)  -> 0x1.fffffffffffffp-1
System.out.println("StrictMath.nextAfter(1.0, 1.0)  -> " + bits(StrictMath.nextAfter(1.0, 1.0)));
// => StrictMath.nextAfter(1.0, 1.0)  -> 0x1.0p0
System.out.println("StrictMath.nextAfter(10.0, -5.0) -> " + bits(StrictMath.nextAfter(10.0, -5.0)));
// => StrictMath.nextAfter(10.0, -5.0) -> 0x1.3ffffffffffffp3
System.out.println("StrictMath.nextAfter(1.0f, 2.0) -> " + fbits(StrictMath.nextAfter(1.0f, 2.0)));
// => StrictMath.nextAfter(1.0f, 2.0) -> 0x1.000002p0
```
<!-- /doctest -->

**边界与特殊值**

<!-- doctest java/lang/StrictMath/StrictMathFloatStepsDemo.java#nextAfter-special -->
```java
System.out.println("StrictMath.nextAfter(Double.NaN, 1.0) -> " + StrictMath.nextAfter(Double.NaN, 1.0));
// => StrictMath.nextAfter(Double.NaN, 1.0) -> NaN
System.out.println("StrictMath.nextAfter(1.0, Double.NaN) -> " + StrictMath.nextAfter(1.0, Double.NaN));
// => StrictMath.nextAfter(1.0, Double.NaN) -> NaN
System.out.println("StrictMath.nextAfter(0.0, -0.0) -> " + bits(StrictMath.nextAfter(0.0, -0.0)));
// => StrictMath.nextAfter(0.0, -0.0) -> -0x0.0p0
System.out.println("StrictMath.nextAfter(-0.0, 0.0) -> " + bits(StrictMath.nextAfter(-0.0, 0.0)));
// => StrictMath.nextAfter(-0.0, 0.0) -> 0x0.0p0
System.out.println("StrictMath.nextAfter(Double.MIN_VALUE, 0.0) -> " + bits(StrictMath.nextAfter(Double.MIN_VALUE, 0.0)));
// => StrictMath.nextAfter(Double.MIN_VALUE, 0.0) -> 0x0.0p0
System.out.println("StrictMath.nextAfter(Double.POSITIVE_INFINITY, 0.0) -> " + bits(StrictMath.nextAfter(Double.POSITIVE_INFINITY, 0.0)));
// => StrictMath.nextAfter(Double.POSITIVE_INFINITY, 0.0) -> 0x1.fffffffffffffp1023
System.out.println("StrictMath.nextAfter(Double.MAX_VALUE, Double.POSITIVE_INFINITY) -> " + StrictMath.nextAfter(Double.MAX_VALUE, Double.POSITIVE_INFINITY));
// => StrictMath.nextAfter(Double.MAX_VALUE, Double.POSITIVE_INFINITY) -> Infinity
System.out.println("StrictMath.nextAfter(Float.MIN_VALUE, 0.0) -> " + fbits(StrictMath.nextAfter(Float.MIN_VALUE, 0.0)));
// => StrictMath.nextAfter(Float.MIN_VALUE, 0.0) -> 0x0.0p0
```
<!-- /doctest -->

`Double.toHexString` 把结果打印成十六进制浮点字面量，相邻值之间相差最低有效位 1 的差别一目了然。

## 版本兼容性

{{Compat java.lang.StrictMath#nextAfter-double-double, java.lang.StrictMath#nextAfter-float-double}}

## 参见

- {{Jref java.lang.StrictMath#nextUp-double}} —— 朝正无穷方向的相邻值
- {{Jref java.lang.StrictMath#nextDown-double}} —— 朝负无穷方向的相邻值
- {{Jref java.lang.StrictMath#ulp-double}} —— `start` 与其相邻值之间的距离
- [`StrictMath`](../index.md) —— 这个类型的全部成员
