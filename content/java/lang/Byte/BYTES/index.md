---
title: BYTES
compat: java.lang.Byte#BYTES
---

# BYTES

```java
public static final int BYTES
```

## 描述

`Byte` 的静态常量 **`BYTES`** 表示一个 `byte` 值在二进制补码形式下占用的字节数，值恒为 `1`。

## 字段值

类型 `int`，值恒为 `1`，等于 {{Jref java.lang.Byte#SIZE}} 除以 8。它常用于计算字节缓冲区大小，例如 `new byte[count * Byte.BYTES]`。

## 示例

<!-- doctest java/lang/Byte/ByteJob049.java#BYTES-basic -->
```java
System.out.println("Byte.BYTES = " + Byte.BYTES);
// => Byte.BYTES = 1
System.out.println("Byte.SIZE = " + Byte.SIZE);
// => Byte.SIZE = 8
System.out.println("BYTES * 8 == SIZE: " + (Byte.BYTES * 8 == Byte.SIZE));
// => BYTES * 8 == SIZE: true
System.out.println("Integer.BYTES / Byte.BYTES = " + (Integer.BYTES / Byte.BYTES));
// => Integer.BYTES / Byte.BYTES = 4
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.lang.Byte#BYTES}}

## 参见

- {{Jref java.lang.Byte#SIZE}} —— 一个 `byte` 的位数，`BYTES * 8 == SIZE`
- {{Jref java.lang.Byte#MAX_VALUE}} —— `byte` 的最大值
- [`Byte`](../index.md) —— 这个类型的全部成员
