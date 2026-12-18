---
title: toUnsignedInt()
compat: java.lang.Byte#toUnsignedInt
---

# toUnsignedInt()

```java
public static int toUnsignedInt(byte value)
```

## 描述

`Byte` 的静态方法 **`toUnsignedInt(byte)`** 把参数按无符号数解释并转换成 `int`。

## 参数

<dl class="api-list">
<dt><code>value</code></dt>
<dd>要转换为无符号 <code>int</code> 的值。</dd>
</dl>

## 返回值

返回 `int`：高位 24 位全部置零，低 8 位等于参数的二进制位。因此零和正数`byte` 得到与之数值相等的 `int`，负数则得到原值加 2<sup>8</sup>（例如 `-1` 得到 `255`，`-128` 得到 `128`）；等价于 `value & 0xFF`。

## 示例

<!-- doctest java/lang/Byte/ByteJob049.java#toUnsignedInt-basic -->
```java
System.out.println("toUnsignedInt((byte) -1) = " + Byte.toUnsignedInt((byte) -1));
// => toUnsignedInt((byte) -1) = 255
System.out.println("toUnsignedInt(Byte.MIN_VALUE) = " + Byte.toUnsignedInt(Byte.MIN_VALUE));
// => toUnsignedInt(Byte.MIN_VALUE) = 128
System.out.println("toUnsignedInt((byte) 127) = " + Byte.toUnsignedInt((byte) 127));
// => toUnsignedInt((byte) 127) = 127
System.out.println("toUnsignedInt((byte) 0) = " + Byte.toUnsignedInt((byte) 0));
// => toUnsignedInt((byte) 0) = 0
System.out.println("对比普通拓宽 (int) (byte) -1 = " + (int) (byte) -1);
// => 对比普通拓宽 (int) (byte) -1 = -1
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.lang.Byte#toUnsignedInt}}

## 参见

- {{Jref java.lang.Byte#toUnsignedLong}} —— 相同语义，结果为 `long`
- {{Jref java.lang.Byte#intValue}} —— 普通的有符号拓宽转换
- [`Byte`](../index.md) —— 这个类型的全部成员
