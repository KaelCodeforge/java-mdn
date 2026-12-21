---
title: nextUp()
compat: java.lang.Math#nextUp
---

# nextUp()

```java
public static double nextUp(double value)
public static float nextUp(float value)
```

## 描述

`Math` 的 **`nextUp`** 返回朝正无穷方向与参数相邻的浮点数，也就是“往大的方向走最小的一步”。有 `double` 和 `float` 两个重载。

它语义上等价于 `nextAfter(value, POSITIVE_INFINITY)`，但通常比后者更快。常见用途是构造开区间的下界，例如想找严格大于 `x` 的最小浮点数，就是 `nextUp(x)`。

注意零的两侧都返回**正的**最小非零值：`nextUp(-0.0)` 和 `nextUp(0.0)` 结果相同。

## 参数

<dl class="api-list">
<dt><code>value</code></dt>
<dd>起始浮点数，类型为 <code>double</code> 或 <code>float</code>。</dd>
</dl>

## 返回值

返回朝正无穷方向相邻的浮点数，类型与参数相同。特殊情况：

| 情况 | 结果 |
|---|---|
| 参数是 `NaN` | `NaN` |
| 参数是正无穷 | 正无穷（已到尽头） |
| 参数是零（`+0.0` 或 `-0.0`） | `Double.MIN_VALUE`（`float` 重载为 `Float.MIN_VALUE`） |
| 其余情况 | 比参数大的紧邻浮点数，如 `1.0` 得到 `1.0000000000000002` |

## 示例

**朝正无穷走一步**

<!-- doctest java/lang/Math/MathFloatStepsDemo.java#nextUp-basic -->
```java
System.out.println("Math.nextUp(1.0)   -> " + Math.nextUp(1.0));
// => Math.nextUp(1.0)   -> 1.0000000000000002
System.out.println("Math.nextUp(-1.0)  -> " + Math.nextUp(-1.0));
// => Math.nextUp(-1.0)  -> -0.9999999999999999
System.out.println("Math.nextUp(1.0f)  -> " + Math.nextUp(1.0f));
// => Math.nextUp(1.0f)  -> 1.0000001
System.out.println("Math.nextUp(0.0) == Double.MIN_VALUE -> " + (Math.nextUp(0.0) == Double.MIN_VALUE));
// => Math.nextUp(0.0) == Double.MIN_VALUE -> true
System.out.println("Math.nextUp(-0.0) == Double.MIN_VALUE -> " + (Math.nextUp(-0.0) == Double.MIN_VALUE));
// => Math.nextUp(-0.0) == Double.MIN_VALUE -> true
System.out.println("Math.nextUp(0.0f) == Float.MIN_VALUE -> " + (Math.nextUp(0.0f) == Float.MIN_VALUE));
// => Math.nextUp(0.0f) == Float.MIN_VALUE -> true
```
<!-- /doctest -->

**特殊值**

<!-- doctest java/lang/Math/MathFloatStepsDemo.java#nextUp-special -->
```java
System.out.println("Math.nextUp(Double.POSITIVE_INFINITY) -> " + Math.nextUp(Double.POSITIVE_INFINITY));
// => Math.nextUp(Double.POSITIVE_INFINITY) -> Infinity
System.out.println("Math.nextUp(Double.NaN) -> " + Math.nextUp(Double.NaN));
// => Math.nextUp(Double.NaN) -> NaN
System.out.println("Math.nextUp(Float.NaN)  -> " + Math.nextUp(Float.NaN));
// => Math.nextUp(Float.NaN)  -> NaN
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.lang.Math#nextUp-double, java.lang.Math#nextUp-float}}

## 参见

- {{Jref java.lang.Math#nextDown-double}} —— 朝负无穷走一步
- {{Jref java.lang.Math#nextAfter-double-double}} —— 按指定方向走一步
- {{Jref java.lang.Math#ulp-double}} —— 相邻浮点数的间距
- [`Math`](../index.md) —— 这个类型的全部成员
