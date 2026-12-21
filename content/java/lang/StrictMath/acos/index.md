---
title: acos()
compat: java.lang.StrictMath#acos
---

# acos()

```java
public static double acos(double value)
```

## 描述

`StrictMath.acos` 返回一个值的反余弦（arccos），结果位于 `0.0` 到 `π` 之间。

它是 {{Jref java.lang.StrictMath#cos}} 在区间 `[0, π]` 上的反函数：对 `[-1, 1]` 内的 `x`，`acos(cos(x))` 约等于 `x`（当 `x` 在该区间内时）。

它不会抛异常，越界输入只是得到 `NaN`。

## 参数

<dl class="api-list">
<dt><code>value</code></dt>
<dd>余弦值，有效范围是 <code>-1.0</code> 到 <code>1.0</code>；超出范围或为 <code>NaN</code> 时结果为 <code>NaN</code>。</dd>
</dl>

## 返回值

返回 `double`，范围 `0.0` 到 `π`（即 `0.0` 到 `StrictMath.PI`）。特殊情况：

| `value` | 结果 |
|---|---|
| `NaN`，或绝对值大于 `1` | `NaN` |
| `1.0` | `0.0` |
| `-1.0` | `π` |

## 示例

**基本用法**

<!-- doctest java/lang/StrictMath/StrictMathJob019.java#acos-basic -->
```java
System.out.println("acos(1.0)  -> " + StrictMath.acos(1.0));
// => acos(1.0)  -> 0.0
System.out.println("acos(0.0)  -> " + StrictMath.acos(0.0));
// => acos(0.0)  -> 1.5707963267948966
System.out.println("acos(-1.0) -> " + StrictMath.acos(-1.0));
// => acos(-1.0) -> 3.141592653589793
```
<!-- /doctest -->

**超出定义域返回 NaN**

<!-- doctest java/lang/StrictMath/StrictMathJob019.java#acos-domain -->
```java
System.out.println("acos(2.0) -> " + StrictMath.acos(2.0));
// => acos(2.0) -> NaN
System.out.println("acos(Double.NaN) -> " + StrictMath.acos(Double.NaN));
// => acos(Double.NaN) -> NaN
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.lang.StrictMath#acos}}

## 参见

- {{Jref java.lang.StrictMath#cos}} —— 余弦函数
- {{Jref java.lang.StrictMath#asin}} —— 反正弦函数
- {{Jref java.lang.StrictMath#atan2}} —— 由纵、横坐标求角度
- [`StrictMath`](../index.md) —— 这个类型的全部成员
