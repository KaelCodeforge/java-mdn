---
title: floatToRawIntBits()
compat: java.lang.Float#floatToRawIntBits
---

# floatToRawIntBits()

```java
public static int floatToRawIntBits(float value)
```

## 描述

`Float.floatToRawIntBits(float)` 按 IEEE 754「single format」位布局返回 `float` 参数的位表示，并且**保留 Not-a-Number（NaN）的原始位模式**。位布局与 `Float.floatToIntBits` 相同，区别只在 NaN：它不会把各种 NaN 折叠成规范值。

32 位划分：

| 位 | 掩码 | 含义 |
|---|---|---|
| 第 31 位（最高位） | `0x80000000` | 符号位 |
| 第 30–23 位 | `0x7f800000` | 指数位 |
| 第 22–0 位 | `0x007fffff` | 尾数 |

- 正无穷返回 `0x7f800000`，负无穷返回 `0xff800000`。
- 参数是 `NaN` 时返回该 NaN 实际的位模式，而 `floatToIntBits` 会统一返回 `0x7fc00000`。例如 `intBitsToFloat(0x7fc00001)` 对应的 NaN 经本方法仍得到 `0x7fc00001`。
- 把结果交给 `intBitsToFloat` 可以还原出与参数相同的浮点值。

由于 NaN 位模式在 Java 里通常无法通过浮点运算或比较区分，只有本方法才能看到不同 NaN 之间的差别；反过来，`intBitsToFloat` 对 signaling NaN 的还原也可能被平台改写，见 `intBitsToFloat` 的说明。

## 参数

<dl class="api-list">
<dt><code>value</code></dt>
<dd>要取位表示的浮点数。</dd>
</dl>

## 返回值

返回 `int`：表示该 `float` 的 32 位位模式；NaN 保留其原始位模式而不折叠。

## 示例

<!-- doctest java/lang/Float/FloatJob32.java#floatToRawIntBits-basic -->
```java
System.out.println("1.0f -> 0x" + Integer.toHexString(Float.floatToRawIntBits(1.0f)));
// => 1.0f -> 0x3f800000
System.out.println("1.5f -> 0x" + Integer.toHexString(Float.floatToRawIntBits(1.5f)));
// => 1.5f -> 0x3fc00000
System.out.println("-0.0f -> 0x" + Integer.toHexString(Float.floatToRawIntBits(-0.0f)));
// => -0.0f -> 0x80000000
System.out.println("Infinity -> 0x" + Integer.toHexString(Float.floatToRawIntBits(Float.POSITIVE_INFINITY)));
// => Infinity -> 0x7f800000
System.out.println("NaN -> 0x" + Integer.toHexString(Float.floatToRawIntBits(Float.NaN)));
// => NaN -> 0x7fc00000
float payloadNaN2 = Float.intBitsToFloat(0x7fc00001);
System.out.println("保留 NaN 载荷: 0x" + Integer.toHexString(Float.floatToRawIntBits(payloadNaN2)));
// => 保留 NaN 载荷: 0x7fc00001
System.out.println("对照 floatToIntBits 折叠为: 0x" + Integer.toHexString(Float.floatToIntBits(payloadNaN2)));
// => 对照 floatToIntBits 折叠为: 0x7fc00000
System.out.println("往返: floatToRawIntBits(intBitsToFloat(0x3fc00000)) = 0x"
        + Integer.toHexString(Float.floatToRawIntBits(Float.intBitsToFloat(0x3fc00000))));
// => 往返: floatToRawIntBits(intBitsToFloat(0x3fc00000)) = 0x3fc00000
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.lang.Float#floatToRawIntBits}}

## 参见

- {{Jref java.lang.Float#floatToIntBits}}：把 NaN 折叠为规范值的版本
- {{Jref java.lang.Float#intBitsToFloat}}：把位模式还原成 `float`
- {{Jref java.lang.Float#NaN}}：`NaN` 常量
- [`Float`](../index.md) —— 这个类型的全部成员
