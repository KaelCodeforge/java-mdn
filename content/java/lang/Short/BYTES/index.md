---
title: BYTES
compat: java.lang.Short#BYTES
---

# BYTES

```java
public static final int BYTES
```

## 描述

`Short` 的 **`BYTES`** 常量表示一个 `short` 值在二进制补码形式下占用的字节数，值为 `2`（等于 `Short.SIZE / Byte.SIZE`）。

## 字段值

类型 `int`，值为 `2`。标记为 `static final`，属于类本身，是编译期常量。一个 `short` 占 16 位，即 `SIZE / 8` 个字节。

## 示例

<!-- doctest java/lang/Short/ShortJob046.java#BYTES-basic -->
```java
System.out.println("Short.BYTES = " + Short.BYTES);
// => Short.BYTES = 2
System.out.println("Short.SIZE  = " + Short.SIZE);
// => Short.SIZE  = 16
System.out.println("BYTES * 8 == SIZE: " + (Short.BYTES * 8 == Short.SIZE));
// => BYTES * 8 == SIZE: true
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.lang.Short#BYTES}}

## 参见

- {{Jref java.lang.Short#SIZE}} —— 位数，`BYTES * 8 == SIZE`
- {{Jref java.lang.Byte#BYTES}} —— `byte` 的字节数
- [`Short`](../index.md) —— 这个类型的全部成员
