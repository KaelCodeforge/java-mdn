---
title: BYTES
compat: java.lang.Float#BYTES
---

# BYTES

```java
public static final int BYTES
```

## 描述

`Float.BYTES` 是表示一个 `float` 值所用的**字节数**，值为 `4`，等于 `SIZE / Byte.SIZE`。分配字节缓冲区、设计二进制协议布局时，用它表示一个单精度浮点数占多少字节。

它是编译期常量（`static final` 且由常量表达式初始化），会在使用处内联。对应的位宽常量是 `SIZE`（32 位）。

## 字段值

类型 `int`，`static final`，值为 `4`，满足 `Float.BYTES * 8 == Float.SIZE`。

## 示例

<!-- doctest java/lang/Float/FloatJob32.java#field-BYTES -->
```java
System.out.println("Float.BYTES = " + Float.BYTES);
// => Float.BYTES = 4
System.out.println("Float.SIZE / Byte.SIZE = " + (Float.SIZE / Byte.SIZE));
// => Float.SIZE / Byte.SIZE = 4
System.out.println("BYTES * 8 == SIZE: " + (Float.BYTES * 8 == Float.SIZE));
// => BYTES * 8 == SIZE: true
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.lang.Float#BYTES}}

## 参见

- {{Jref java.lang.Float#SIZE}}：表示一个 `float` 所用的位数
- {{Jref java.lang.Float#MAX_VALUE}}：`float` 能表示的最大正有限值
- [`Float`](../index.md) —— 这个类型的全部成员
