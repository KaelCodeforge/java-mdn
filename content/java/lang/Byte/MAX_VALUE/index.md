---
title: MAX_VALUE
compat: java.lang.Byte#MAX_VALUE
---

# MAX_VALUE

```java
public static final byte MAX_VALUE
```

## 描述

`Byte` 的静态常量 **`MAX_VALUE`** 表示 `byte` 类型能表示的最大值，即 2<sup>7</sup> - 1，值为 `127`。

## 字段值

类型 `byte`，值恒为 `127`（十六进制 `0x7F`，二进制 `0111 1111`）。与它相对的边界是 {{Jref java.lang.Byte#MIN_VALUE}}。`byte` 最大值加一在转回 `byte` 时会回绕为 `-128`。

## 示例

<!-- doctest java/lang/Byte/ByteJob049.java#MAX_VALUE-basic -->
```java
System.out.println("Byte.MAX_VALUE = " + Byte.MAX_VALUE);
// => Byte.MAX_VALUE = 127
byte wrappedMax = (byte) (Byte.MAX_VALUE + 1);
System.out.println("(byte) (MAX_VALUE + 1) = " + wrappedMax);
// => (byte) (MAX_VALUE + 1) = -128
System.out.println("回绕后等于 MIN_VALUE: " + (wrappedMax == Byte.MIN_VALUE));
// => 回绕后等于 MIN_VALUE: true
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.lang.Byte#MAX_VALUE}}

## 参见

- {{Jref java.lang.Byte#MIN_VALUE}} —— `byte` 的最小值 `-128`
- {{Jref java.lang.Byte#SIZE}} —— `byte` 的位数
- [`Byte`](../index.md) —— 这个类型的全部成员
