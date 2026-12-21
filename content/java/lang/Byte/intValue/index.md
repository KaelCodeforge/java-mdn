---
title: intValue()
compat: java.lang.Byte#intValue
---

# intValue()

```java
public int intValue()
```

## 描述

`Byte` 的实例方法 **`intValue()`** 把当前对象的值经拓宽基本类型转换后作为 `int` 返回。

## 返回值

返回 `int`，数值与包装的 `byte` 相同（符号保留，`-128` 仍为 `-128`）。`intValue()` 的返回值同时也是 `hashCode()` 的返回值。

## 示例

<!-- doctest java/lang/Byte/ByteJob049.java#intValue-basic -->
```java
System.out.println("min.intValue() = " + Byte.valueOf(Byte.MIN_VALUE).intValue());
// => min.intValue() = -128
System.out.println("max.intValue() = " + Byte.valueOf(Byte.MAX_VALUE).intValue());
// => max.intValue() = 127
System.out.println("intValue() 与自动拆箱一致: " + (Byte.valueOf((byte) -7).intValue() == -7));
// => intValue() 与自动拆箱一致: true
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.lang.Byte#intValue}}

## 参见

- {{Jref java.lang.Byte#longValue}} —— 拓宽为 `long`
- {{Jref java.lang.Byte#toUnsignedInt}} —— 按无符号数解释的那 8 位
- [`Byte`](../index.md) —— 这个类型的全部成员
