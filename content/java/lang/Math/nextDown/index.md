---
title: nextDown()
compat: java.lang.Math#nextDown
---

# nextDown()

```java
public static double nextDown(double value)
public static float nextDown(float value)
```

## 描述

`Math` 的 **`nextDown`** 返回朝负无穷方向与参数相邻的浮点数，也就是“往小的方向走最小的一步”。有 `double` 和 `float` 两个重载。

它语义上等价于 `nextAfter(value, NEGATIVE_INFINITY)`，但通常比后者更快。常见用途是构造开区间上界，例如想找严格小于 `x` 的最大浮点数，就是 `nextDown(x)`。

## 参数

<dl class="api-list">
<dt><code>value</code></dt>
<dd>起始浮点数，类型为 <code>double</code> 或 <code>float</code>。</dd>
</dl>

## 返回值

返回朝负无穷方向相邻的浮点数，类型与参数相同。特殊情况：

| 情况 | 结果 |
|---|---|
| 参数是 `NaN` | `NaN` |
| 参数是负无穷 | 负无穷（已到尽头） |
| 参数是零（`+0.0` 或 `-0.0`） | `-Double.MIN_VALUE`（`float` 重载为 `-Float.MIN_VALUE`） |
| 其余情况 | 比参数小的紧邻浮点数，如 `1.0` 得到 `0.9999999999999999` |

## 示例

**朝负无穷走一步**

<!-- doctest java/lang/Math/MathFloatStepsDemo.java#nextDown-basic -->
```java
System.out.println("Math.nextDown(1.0)  -> " + Math.nextDown(1.0));
// => Math.nextDown(1.0)  -> 0.9999999999999999
System.out.println("Math.nextDown(-1.0) -> " + Math.nextDown(-1.0));
// => Math.nextDown(-1.0) -> -1.0000000000000002
System.out.println("Math.nextDown(1.0f) -> " + Math.nextDown(1.0f));
// => Math.nextDown(1.0f) -> 0.99999994
System.out.println("Math.nextDown(0.0) == -Double.MIN_VALUE -> " + (Math.nextDown(0.0) == -Double.MIN_VALUE));
// => Math.nextDown(0.0) == -Double.MIN_VALUE -> true
System.out.println("Math.nextDown(0.0f) == -Float.MIN_VALUE -> " + (Math.nextDown(0.0f) == -Float.MIN_VALUE));
// => Math.nextDown(0.0f) == -Float.MIN_VALUE -> true
```
<!-- /doctest -->

`nextDown(0.0)` 得到的是 `-Double.MIN_VALUE`（约 `-4.9E-324`），跳过正零直接到负的最小正数一侧。

**特殊值**

<!-- doctest java/lang/Math/MathFloatStepsDemo.java#nextDown-special -->
```java
System.out.println("Math.nextDown(Double.NEGATIVE_INFINITY) -> " + Math.nextDown(Double.NEGATIVE_INFINITY));
// => Math.nextDown(Double.NEGATIVE_INFINITY) -> -Infinity
System.out.println("Math.nextDown(Double.NaN) -> " + Math.nextDown(Double.NaN));
// => Math.nextDown(Double.NaN) -> NaN
System.out.println("Math.nextDown(Float.NEGATIVE_INFINITY) -> " + Math.nextDown(Float.NEGATIVE_INFINITY));
// => Math.nextDown(Float.NEGATIVE_INFINITY) -> -Infinity
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.lang.Math#nextDown-double, java.lang.Math#nextDown-float}}

## 参见

- {{Jref java.lang.Math#nextUp-double}} —— 朝正无穷走一步
- {{Jref java.lang.Math#nextAfter-double-double}} —— 按指定方向走一步
- {{Jref java.lang.Math#ulp-double}} —— 相邻浮点数的间距
- [`Math`](../index.md) —— 这个类型的全部成员
