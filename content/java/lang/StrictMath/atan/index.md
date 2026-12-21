---
title: atan()
compat: java.lang.StrictMath#atan
---

# atan()

```java
public static double atan(double value)
```

## 描述

`StrictMath.atan` 返回一个值的反正切（arctan），结果位于 `-π/2` 到 `π/2` 之间。

它是 {{Jref java.lang.StrictMath#tan}} 在区间 `(-π/2, π/2)` 上的反函数。只有一个参数，无法区分象限；要根据纵、横坐标的符号还原完整角度（范围 `-π` 到 `π`），用 {{Jref java.lang.StrictMath#atan2}}。

## 参数

<dl class="api-list">
<dt><code>value</code></dt>
<dd>正切值，任意 <code>double</code> 值都有效。</dd>
</dl>

## 返回值

返回 `double`，范围 `-π/2` 到 `π/2`。特殊情况：

| `value` | 结果 |
|---|---|
| `NaN` | `NaN` |
| 零 | 与参数同号的零 |
| 正无穷 / 负无穷 | 约等于 `π/2` / `-π/2` |

## 示例

**基本用法**

<!-- doctest java/lang/StrictMath/StrictMathJob019.java#atan-basic -->
```java
System.out.println("atan(0.0)  -> " + StrictMath.atan(0.0));
// => atan(0.0)  -> 0.0
System.out.println("atan(1.0)  -> " + StrictMath.atan(1.0));
// => atan(1.0)  -> 0.7853981633974483
System.out.println("atan(-1.0) -> " + StrictMath.atan(-1.0));
// => atan(-1.0) -> -0.7853981633974483
```
<!-- /doctest -->

**特殊值**

<!-- doctest java/lang/StrictMath/StrictMathJob019.java#atan-basic-special -->
```java
System.out.println("atan(Double.NaN) -> " + StrictMath.atan(Double.NaN));
// => atan(Double.NaN) -> NaN
System.out.println("atan(-0.0) -> " + StrictMath.atan(-0.0));
// => atan(-0.0) -> -0.0
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.lang.StrictMath#atan}}

## 参见

- {{Jref java.lang.StrictMath#tan}} —— 正切函数
- {{Jref java.lang.StrictMath#atan2}} —— 按坐标象限求角度
- {{Jref java.lang.StrictMath#asin}} —— 反正弦函数
- [`StrictMath`](../index.md) —— 这个类型的全部成员
