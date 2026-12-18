---
title: SIZE
compat: java.lang.Byte#SIZE
---

# SIZE

```java
public static final int SIZE
```

## 描述

`Byte` 的静态常量 **`SIZE`** 表示一个 `byte` 值在二进制补码形式下占用的位数，值恒为 `8`。

## 字段值

类型 `int`，值恒为 `8`。它与 {{Jref java.lang.Byte#BYTES}} 的关系是 `BYTES == SIZE / 8`，也决定了 `byte` 能表示 2<sup>8</sup> 个不同取值（`-128` 到 `127`）。

## 示例

<!-- doctest java/lang/Byte/ByteJob049.java#SIZE-basic -->
```java
System.out.println("Byte.SIZE = " + Byte.SIZE);
// => Byte.SIZE = 8
System.out.println("Byte.BYTES = " + Byte.BYTES);
// => Byte.BYTES = 1
System.out.println("Integer.SIZE / Byte.SIZE = " + (Integer.SIZE / Byte.SIZE));
// => Integer.SIZE / Byte.SIZE = 4
System.out.println("1 << Byte.SIZE = " + (1 << Byte.SIZE));
// => 1 << Byte.SIZE = 256
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.lang.Byte#SIZE}}

## 参见

- {{Jref java.lang.Byte#BYTES}} —— 一个 `byte` 占用的字节数，恒为 `1`
- {{Jref java.lang.Byte#TYPE}} —— 基本类型 `byte` 的 `Class` 实例
- [`Byte`](../index.md) —— 这个类型的全部成员
