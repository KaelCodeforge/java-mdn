---
title: MIN_VALUE
compat: java.lang.Byte#MIN_VALUE
---

# MIN_VALUE

```java
public static final byte MIN_VALUE
```

## 描述

`Byte` 的静态常量 **`MIN_VALUE`** 表示 `byte` 类型能表示的最小值，即 -2<sup>7</sup>，值为 `-128`。

## 字段值

类型 `byte`，值恒为 `-128`（二进制补码 `1000 0000`）。它没有对应的正数，取绝对值再转回 `byte` 仍会回绕成 `-128`；`byte` 最小值减一在转回 `byte` 时会回绕为 `127`。

## 示例

<!-- doctest java/lang/Byte/ByteJob049.java#MIN_VALUE-basic -->
```java
System.out.println("Byte.MIN_VALUE = " + Byte.MIN_VALUE);
// => Byte.MIN_VALUE = -128
byte wrappedMin = (byte) (Byte.MIN_VALUE - 1);
System.out.println("(byte) (MIN_VALUE - 1) = " + wrappedMin);
// => (byte) (MIN_VALUE - 1) = 127
System.out.println("回绕后等于 MAX_VALUE: " + (wrappedMin == Byte.MAX_VALUE));
// => 回绕后等于 MAX_VALUE: true
System.out.println("Math.abs((int) MIN_VALUE) = " + Math.abs((int) Byte.MIN_VALUE));
// => Math.abs((int) MIN_VALUE) = 128
System.out.println("(byte) Math.abs(MIN_VALUE) = " + (byte) Math.abs(Byte.MIN_VALUE));
// => (byte) Math.abs(MIN_VALUE) = -128
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.lang.Byte#MIN_VALUE}}

## 参见

- {{Jref java.lang.Byte#MAX_VALUE}} —— `byte` 的最大值 `127`
- {{Jref java.lang.Byte#BYTES}} —— `byte` 占用的字节数
- [`Byte`](../index.md) —— 这个类型的全部成员
