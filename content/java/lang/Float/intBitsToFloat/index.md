---
title: intBitsToFloat()
compat: java.lang.Float#intBitsToFloat
---

# intBitsToFloat()

```java
public static float intBitsToFloat(int bits)
```

## 描述

`Float.intBitsToFloat(int)` 把 `int` 参数的 32 位按 IEEE 754「single format」位布局解释成一个 `float` 值。它是 `floatToIntBits` / `floatToRawIntBits` 的反向操作，用于从二进制协议、字节缓冲或位运算中还原单精度浮点数。

特殊值的映射：

- `0x7f800000` 返回正无穷 `Infinity`；`0xff800000` 返回负无穷 `-Infinity`。
- 在 `0x7f800001` 到 `0x7fffffff` 之间，或在 `0xff800001` 到 `0xffffffff` 之间的任何位模式，都返回 `NaN`。不同的 NaN 位模式无法用普通浮点运算区分，只有 `Float.floatToRawIntBits` 能看到差别。
- 其余情况下，设从 `bits` 算出的符号 `s`、指数 `e`、尾数 `m` 满足：非规格化数（`e == 0`）时 `m = (bits & 0x7fffff) << 1`，规格化数时 `m = (bits & 0x7fffff) | 0x800000`，结果值为 `s · m · 2^(e - 150)`。

需要注意：IEEE 754 区分 quiet NaN 与 signaling NaN，Java 的浮点操作甚至复制返回值都可能把 signaling NaN 转成另一个位模式的 quiet NaN。因此对某些 `bits`，`floatToRawIntBits(intBitsToFloat(bits))` 不一定等于原值；哪些位模式属于 signaling NaN 还取决于平台。

## 参数

<dl class="api-list">
<dt><code>bits</code></dt>
<dd>任意整数，按 IEEE 754 单精度位布局解释。</dd>
</dl>

## 返回值

返回 `float`：与参数位模式对应的单精度浮点值。`0x7f800000` 返回正无穷，`0xff800000` 返回负无穷，两个 NaN 区间内的参数返回 `NaN`。

## 示例

<!-- doctest java/lang/Float/FloatJob32.java#intBitsToFloat-basic -->
```java
System.out.println("0x3f800000 -> " + Float.intBitsToFloat(0x3f800000));
// => 0x3f800000 -> 1.0
System.out.println("0xbf800000 -> " + Float.intBitsToFloat(0xbf800000));
// => 0xbf800000 -> -1.0
System.out.println("0x7f800000 -> " + Float.intBitsToFloat(0x7f800000));
// => 0x7f800000 -> Infinity
System.out.println("0xff800000 -> " + Float.intBitsToFloat(0xff800000));
// => 0xff800000 -> -Infinity
System.out.println("0x7fc00000 isNaN = " + Float.isNaN(Float.intBitsToFloat(0x7fc00000)));
// => 0x7fc00000 isNaN = true
System.out.println("0x7f800001 isNaN = " + Float.isNaN(Float.intBitsToFloat(0x7f800001)));
// => 0x7f800001 isNaN = true
System.out.println("0xffffffff isNaN = " + Float.isNaN(Float.intBitsToFloat(0xffffffff)));
// => 0xffffffff isNaN = true
System.out.println("0x00000000 -> " + Float.intBitsToFloat(0));
// => 0x00000000 -> 0.0
float negativeZeroInt = Float.intBitsToFloat(0x80000000);
System.out.println("0x80000000 -> " + negativeZeroInt + "，1.0f / 它 = " + (1.0f / negativeZeroInt));
// => 0x80000000 -> -0.0，1.0f / 它 = -Infinity
System.out.println("0x00000001 == Float.MIN_VALUE: "
        + (Float.intBitsToFloat(0x00000001) == Float.MIN_VALUE));
// => 0x00000001 == Float.MIN_VALUE: true
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.lang.Float#intBitsToFloat}}

## 参见

- {{Jref java.lang.Float#floatToIntBits}}：把 `float` 转成位模式
- {{Jref java.lang.Float#floatToRawIntBits}}：保留 NaN 原始位模式的转换
- {{Jref java.lang.Float#isNaN-float}}：判断转换结果是否为 `NaN`
- {{Jref java.lang.Float#MIN_VALUE}}：位模式 `0x00000001` 对应的值
- [`Float`](../index.md) —— 这个类型的全部成员
