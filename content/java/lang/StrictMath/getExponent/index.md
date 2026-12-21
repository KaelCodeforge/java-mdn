---
title: getExponent()
compat: java.lang.StrictMath#getExponent
---

# getExponent()

```java
public static int getExponent(double value)
public static int getExponent(float value)
```

## 描述

`StrictMath.getExponent` 返回 `float` 或 `double` 值在浮点表示中的无偏指数（unbiased exponent）。

例如规格化数 `8.0 = 1.0 × 2³` 的指数是 `3`，`0.5 = 1.0 × 2⁻¹` 的指数是 `-1`。

## 参数

<dl class="api-list">
<dt><code>value</code></dt>
<dd>要取无偏指数的浮点值，可为 <code>double</code> 或 <code>float</code>。</dd>
</dl>

## 返回值

返回 `int`，参数的无偏指数。特殊情况：

| 参数 | 结果 |
|---|---|
| `NaN` 或无穷 | `Double.MAX_EXPONENT + 1`（`double` 为 `1024`），`float` 为 `Float.MAX_EXPONENT + 1`（`128`） |
| 零或次正规数 | `Double.MIN_EXPONENT - 1`（`double` 为 `-1023`），`float` 为 `Float.MIN_EXPONENT - 1`（`-149`） |

## 示例

**各数量级与特殊值**

<!-- doctest java/lang/StrictMath/StrictMathJob019.java#getExponent-basic -->
```java
System.out.println("getExponent(8.0)  -> " + StrictMath.getExponent(8.0));
// => getExponent(8.0)  -> 3
System.out.println("getExponent(1.0)  -> " + StrictMath.getExponent(1.0));
// => getExponent(1.0)  -> 0
System.out.println("getExponent(0.5)  -> " + StrictMath.getExponent(0.5));
// => getExponent(0.5)  -> -1
System.out.println("getExponent(8.0f) -> " + StrictMath.getExponent(8.0f));
// => getExponent(8.0f) -> 3
System.out.println("getExponent(0.0)  -> " + StrictMath.getExponent(0.0));
// => getExponent(0.0)  -> -1023
System.out.println("getExponent(Double.NaN) -> " + StrictMath.getExponent(Double.NaN));
// => getExponent(Double.NaN) -> 1024
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.lang.StrictMath#getExponent-double, java.lang.StrictMath#getExponent-float}}

## 参见

- {{Jref java.lang.StrictMath#abs}} —— 绝对值
- {{Jref java.lang.StrictMath#ulp}} —— 相邻浮点数之间的间距
- {{Jref java.lang.StrictMath#scalb}} —— 按二的幂缩放
- [`StrictMath`](../index.md) —— 这个类型的全部成员
