---
title: longValue()
compat: java.lang.Byte#longValue
---

# longValue()

```java
public long longValue()
```

## 描述

`Byte` 的实例方法 **`longValue()`** 把当前对象的值经拓宽基本类型转换后作为 `long` 返回。

## 返回值

返回 `long`，数值与包装的 `byte` 相同，符号保留，不会丢失精度。

## 示例

<!-- doctest java/lang/Byte/ByteJob049.java#longValue-basic -->
```java
Byte l = Byte.valueOf(Byte.MIN_VALUE);
System.out.println("longValue() = " + l.longValue());
// => longValue() = -128
System.out.println("MAX_VALUE 的 longValue() = " + Byte.valueOf(Byte.MAX_VALUE).longValue());
// => MAX_VALUE 的 longValue() = 127
System.out.println("longValue() 的类型: " + ((Object) l.longValue()).getClass().getSimpleName());
// => longValue() 的类型: Long
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.lang.Byte#longValue}}

## 参见

- {{Jref java.lang.Byte#intValue}} —— 拓宽为 `int`
- {{Jref java.lang.Byte#toUnsignedLong}} —— 按无符号数解释的那 8 位
- [`Byte`](../index.md) —— 这个类型的全部成员
