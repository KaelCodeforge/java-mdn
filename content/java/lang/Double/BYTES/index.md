---
title: BYTES
compat: java.lang.Double#BYTES
---

# BYTES

```java
public static final int BYTES
```

## 描述

`Double.BYTES` 是表示一个 `double` 值所用的**字节数**，值为 `8`（等于 `SIZE / Byte.SIZE`）。做字节缓冲区分配、二进制协议布局时用它表示一个双精度浮点数占多少字节。

它是编译期常量（`static final` 且由常量表达式初始化），会在使用处内联。对应的位宽常量是 `SIZE`（64 位）。

## 字段值

类型 `int`，`static final`，值为 `8`，满足 `Double.BYTES * 8 == Double.SIZE`。

## 示例

<!-- doctest java/lang/Double/DoubleJob31.java#field-bytes -->
```java
System.out.println("Double.BYTES = " + Double.BYTES);
// => Double.BYTES = 8
System.out.println("Double.SIZE / 8 = " + (Double.SIZE / 8));
// => Double.SIZE / 8 = 8
System.out.println("BYTES * 8 == SIZE: " + (Double.BYTES * 8 == Double.SIZE));
// => BYTES * 8 == SIZE: true
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.lang.Double#BYTES}}

## 参见

- {{Jref java.lang.Double#SIZE}}：表示一个 `double` 所用的位数
- {{Jref java.lang.Double#MAX_VALUE}}：`double` 能表示的最大正有限值
- [`Double`](../index.md) —— 这个类型的全部成员
