---
title: toUnsignedLong()
compat: java.lang.Byte#toUnsignedLong
---

# toUnsignedLong()

```java
public static long toUnsignedLong(byte value)
```

## 描述

`Byte` 的静态方法 **`toUnsignedLong(byte)`** 把参数按无符号数解释并转换成 `long`。也就是对参数进行到 `long` 的无符号转换：`long` 的高 56 位为零，低 8 位等于 `byte` 参数的二进制位。

## 参数

<dl class="api-list">
<dt><code>value</code></dt>
<dd>要转换为无符号 <code>long</code> 的值。</dd>
</dl>

## 返回值

返回 `long`：高位 56 位全部置零，低 8 位等于参数的二进制位。零和正数`byte` 得到与之数值相等的 `long`，负数则得到原值加 2<sup>8</sup>（例如 `-1` 得到 `255L`）；等价于 `value & 0xFFL`。

## 示例

<!-- doctest java/lang/Byte/ByteJob049.java#toUnsignedLong-basic -->
```java
System.out.println("toUnsignedLong((byte) -1) = " + Byte.toUnsignedLong((byte) -1));
// => toUnsignedLong((byte) -1) = 255
System.out.println("toUnsignedLong(Byte.MIN_VALUE) = " + Byte.toUnsignedLong(Byte.MIN_VALUE));
// => toUnsignedLong(Byte.MIN_VALUE) = 128
System.out.println("toUnsignedLong((byte) 127) = " + Byte.toUnsignedLong((byte) 127));
// => toUnsignedLong((byte) 127) = 127
System.out.println("结果类型: " + ((Object) Byte.toUnsignedLong((byte) -1)).getClass().getSimpleName());
// => 结果类型: Long
System.out.println("等于 value & 0xFFL: " + (Byte.toUnsignedLong((byte) -1) == ((byte) -1 & 0xFFL)));
// => 等于 value & 0xFFL: true
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.lang.Byte#toUnsignedLong}}

## 参见

- {{Jref java.lang.Byte#toUnsignedInt}} —— 相同语义，结果为 `int`
- {{Jref java.lang.Byte#longValue}} —— 普通的有符号拓宽转换
- [`Byte`](../index.md) —— 这个类型的全部成员
