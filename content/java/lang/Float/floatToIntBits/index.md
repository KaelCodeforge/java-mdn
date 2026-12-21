---
title: floatToIntBits()
compat: java.lang.Float#floatToIntBits
---

# floatToIntBits()

```java
public static int floatToIntBits(float value)
```

## 描述

`Float.floatToIntBits(float)` 按 IEEE 754「single format」位布局返回 `float` 参数的位表示，结果是一个 `int`。它是 `intBitsToFloat(int)` 的反向操作，也是 `Float.equals` 和 `Float.hashCode` 的判定依据。

32 位的划分：

| 位 | 掩码 | 含义 |
|---|---|---|
| 第 31 位（最高位） | `0x80000000` | 符号位：0 为正，1 为负 |
| 第 30–23 位 | `0x7f800000` | 指数位 |
| 第 22–0 位 | `0x007fffff` | 尾数（significand） |

特殊值的结果是固定的：

- 正无穷 `POSITIVE_INFINITY` 返回 `0x7f800000`。
- 负无穷 `NEGATIVE_INFINITY` 返回 `0xff800000`。
- 任何 `NaN` 都返回规范值 `0x7fc00000`，不同载荷的 NaN 位模式在这里被**折叠成同一个值**。

因此对任意 `value`，把结果交给 `intBitsToFloat` 都能还原出与参数相同的浮点值（只是所有 NaN 都会变成规范 NaN）。想保留不同 NaN 的原始位模式，应使用 `Float.floatToRawIntBits(float)`。

## 参数

<dl class="api-list">
<dt><code>value</code></dt>
<dd>要取位表示的浮点数。</dd>
</dl>

## 返回值

返回 `int`：表示该 `float` 的 32 位位模式。正无穷为 `0x7f800000`，负无穷为 `0xff800000`，`NaN` 一律为 `0x7fc00000`。

## 示例

<!-- doctest java/lang/Float/FloatJob32.java#floatToIntBits-basic -->
```java
System.out.println("1.0f -> 0x" + Integer.toHexString(Float.floatToIntBits(1.0f)));
// => 1.0f -> 0x3f800000
System.out.println("-1.0f -> 0x" + Integer.toHexString(Float.floatToIntBits(-1.0f)));
// => -1.0f -> 0xbf800000
System.out.println("1.5f -> 0x" + Integer.toHexString(Float.floatToIntBits(1.5f)));
// => 1.5f -> 0x3fc00000
System.out.println("0.0f -> 0x" + Integer.toHexString(Float.floatToIntBits(0.0f)));
// => 0.0f -> 0x0
System.out.println("-0.0f -> 0x" + Integer.toHexString(Float.floatToIntBits(-0.0f)));
// => -0.0f -> 0x80000000
System.out.println("Infinity -> 0x" + Integer.toHexString(Float.floatToIntBits(Float.POSITIVE_INFINITY)));
// => Infinity -> 0x7f800000
System.out.println("-Infinity -> 0x" + Integer.toHexString(Float.floatToIntBits(Float.NEGATIVE_INFINITY)));
// => -Infinity -> 0xff800000
System.out.println("NaN -> 0x" + Integer.toHexString(Float.floatToIntBits(Float.NaN)));
// => NaN -> 0x7fc00000
float payloadNaN1 = Float.intBitsToFloat(0x7fc00001);
System.out.println("带载荷的 NaN -> 0x" + Integer.toHexString(Float.floatToIntBits(payloadNaN1)));
// => 带载荷的 NaN -> 0x7fc00000
System.out.println("十进制: floatToIntBits(1.0f) = " + Float.floatToIntBits(1.0f));
// => 十进制: floatToIntBits(1.0f) = 1065353216
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.lang.Float#floatToIntBits}}

## 参见

- {{Jref java.lang.Float#intBitsToFloat}}：把位模式还原成 `float`
- {{Jref java.lang.Float#floatToRawIntBits}}：保留 NaN 原始位模式的版本
- {{Jref java.lang.Float#hashCode-float}}：直接返回同样的位模式
- [`Float`](../index.md) —— 这个类型的全部成员
