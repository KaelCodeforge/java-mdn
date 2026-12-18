---
title: asin()
compat: java.lang.StrictMath#asin
---

# asin()

```java
public static double asin(double value)
```

## 描述

`StrictMath.asin` 返回一个值的反正弦（arcsin），结果位于 `-π/2` 到 `π/2` 之间。

它是 {{Jref java.lang.StrictMath#sin}} 在区间 `[-π/2, π/2]` 上的反函数。

## 参数

<dl class="api-list">
<dt><code>value</code></dt>
<dd>正弦值，有效范围是 <code>-1.0</code> 到 <code>1.0</code>；超出范围或为 <code>NaN</code> 时结果为 <code>NaN</code>。</dd>
</dl>

## 返回值

返回 `double`，范围 `-π/2` 到 `π/2`。特殊情况：

| `value` | 结果 |
|---|---|
| `NaN`，或绝对值大于 `1` | `NaN` |
| 零 | 与参数同号的零 |

## 示例

**基本用法**

<!-- doctest java/lang/StrictMath/StrictMathJob019.java#asin-basic -->
```java
System.out.println("asin(0.0)  -> " + StrictMath.asin(0.0));
// => asin(0.0)  -> 0.0
System.out.println("asin(1.0)  -> " + StrictMath.asin(1.0));
// => asin(1.0)  -> 1.5707963267948966
System.out.println("asin(-1.0) -> " + StrictMath.asin(-1.0));
// => asin(-1.0) -> -1.5707963267948966
```
<!-- /doctest -->

**超出定义域返回 NaN**

<!-- doctest java/lang/StrictMath/StrictMathJob019.java#asin-domain -->
```java
System.out.println("asin(2.0)  -> " + StrictMath.asin(2.0));
// => asin(2.0)  -> NaN
System.out.println("asin(-1.5) -> " + StrictMath.asin(-1.5));
// => asin(-1.5) -> NaN
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.lang.StrictMath#asin}}

## 参见

- {{Jref java.lang.StrictMath#sin}} —— 正弦函数
- {{Jref java.lang.StrictMath#acos}} —— 反余弦函数
- {{Jref java.lang.StrictMath#atan}} —— 反正切函数
- [`StrictMath`](../index.md) —— 这个类型的全部成员
