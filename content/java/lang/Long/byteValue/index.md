---
title: byteValue()
compat: java.lang.Long#byteValue
---

# byteValue()

```java
public byte byteValue()
```

## 描述

返回这个 `Long` 的值经过**窄化基本类型转换**后的 `byte`：保留低 8 位，高位直接丢弃，可能改变符号和数值。

## 返回值

返回 `byte`，等于 `(byte) longValue()`。数值在 `-128 ~ 127` 之间时原样返回；超出这个范围时只取低 8 位，例如 `511L`（`0x1FF`）得到 `-1`，`128L` 得到 `-128`。不抛异常，也不会返回 `longValue()` 的完整值。

## 示例

<!-- doctest java/lang/Long/LongJob24.java#byteValue-basic -->
```java
Long small = Long.valueOf(42L);
Long big = Long.valueOf(0x1FFL);
System.out.println("42L -> byte: " + small.byteValue());
// => 42L -> byte: 42
System.out.println("511L (0x1FF) 截断低 8 位 -> " + big.byteValue());
// => 511L (0x1FF) 截断低 8 位 -> -1
System.out.println("128L -> byte: " + Long.valueOf(128L).byteValue());
// => 128L -> byte: -128
System.out.println("和直接强转一致: " + (big.byteValue() == (byte) 0x1FFL));
// => 和直接强转一致: true
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.lang.Long#byteValue}}

## 参见

- {{Jref java.lang.Long#intValue}}：窄化为 `int`
- {{Jref java.lang.Long#longValue}}：取原始 `long` 值
- {{Jref java.lang.Long#shortValue}}：窄化为 `short`
- [`Long`](../index.md)：这个类型的全部成员
