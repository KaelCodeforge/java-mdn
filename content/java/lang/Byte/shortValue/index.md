---
title: shortValue()
compat: java.lang.Byte#shortValue
---

# shortValue()

```java
public short shortValue()
```

## 描述

`Byte` 的实例方法 **`shortValue()`** 把当前对象的值经拓宽基本类型转换后作为 `short` 返回。

## 返回值

返回 `short`，数值与包装的 `byte` 相同（符号保留），不会丢失精度。

## 示例

<!-- doctest java/lang/Byte/ByteJob049.java#shortValue-basic -->
```java
Byte s = Byte.valueOf((byte) -123);
System.out.println("shortValue() = " + s.shortValue());
// => shortValue() = -123
System.out.println("shortValue() == -123: " + (s.shortValue() == -123));
// => shortValue() == -123: true
System.out.println("MIN_VALUE 的 shortValue() = " + Byte.valueOf(Byte.MIN_VALUE).shortValue());
// => MIN_VALUE 的 shortValue() = -128
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.lang.Byte#shortValue}}

## 参见

- {{Jref java.lang.Byte#intValue}} —— 拓宽为 `int`
- {{Jref java.lang.Byte#byteValue}} —— 取回原始 `byte`
- [`Byte`](../index.md) —— 这个类型的全部成员
