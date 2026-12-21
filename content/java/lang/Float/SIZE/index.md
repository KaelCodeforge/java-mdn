---
title: SIZE
compat: java.lang.Float#SIZE
---

# SIZE

```java
public static final int SIZE
```

## 描述

`Float.SIZE` 是表示一个 `float` 值所用的**位数**，值为 `32`。它等于 `Float.BYTES * 8`。

它对应 IEEE 754 单精度格式的 32 位布局：1 位符号、8 位指数、23 位尾数。做位运算、查看位模式或计算二进制布局时用 `SIZE`；要以字节计数则用 `BYTES`（值为 `4`）。

## 字段值

类型 `int`，`static final`，值为 `32`，满足 `Float.SIZE == Float.BYTES * 8`。

## 示例

<!-- doctest java/lang/Float/FloatJob32.java#field-SIZE -->
```java
System.out.println("Float.SIZE = " + Float.SIZE);
// => Float.SIZE = 32
System.out.println("Float.SIZE / 8 = " + (Float.SIZE / 8));
// => Float.SIZE / 8 = 4
System.out.println("SIZE == 32: " + (Float.SIZE == 32));
// => SIZE == 32: true
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.lang.Float#SIZE}}

## 参见

- {{Jref java.lang.Float#BYTES}}：表示一个 `float` 所用的字节数
- {{Jref java.lang.Float#floatToIntBits}}：把浮点数转成 32 位位模式
- [`Float`](../index.md) —— 这个类型的全部成员
