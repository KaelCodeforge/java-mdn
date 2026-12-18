---
title: SIZE
compat: java.lang.Double#SIZE
---

# SIZE

```java
public static final int SIZE
```

## 描述

`Double.SIZE` 是表示一个 `double` 值所用的**二进制位数**，值为 `64`。

它是编译期常量（`static final` 且由常量表达式初始化）。对应的字节数常量是 `BYTES`，满足 `SIZE == BYTES * 8`。`double` 的 64 位布局是：1 位符号、11 位指数、52 位尾数，详见 `doubleToLongBits`。

## 字段值

类型 `int`，`static final`，值为 `64`。

## 示例

<!-- doctest java/lang/Double/DoubleJob31.java#field-size -->
```java
System.out.println("Double.SIZE = " + Double.SIZE);
// => Double.SIZE = 64
System.out.println("Double.BYTES * 8 = " + (Double.BYTES * 8));
// => Double.BYTES * 8 = 64
System.out.println("SIZE == 64: " + (Double.SIZE == 64));
// => SIZE == 64: true
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.lang.Double#SIZE}}

## 参见

- {{Jref java.lang.Double#BYTES}}：表示一个 `double` 所用的字节数
- {{Jref java.lang.Double#doubleToLongBits}}：把 `double` 拆成这 64 位
- [`Double`](../index.md) —— 这个类型的全部成员
