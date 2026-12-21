---
title: doubleValue()
compat: java.lang.Byte#doubleValue
---

# doubleValue()

```java
public double doubleValue()
```

## 描述

`Byte` 的实例方法 **`doubleValue()`** 把当前对象的值经拓宽基本类型转换后作为 `double` 返回。

## 返回值

返回 `double`，数值与包装的 `byte` 完全相同；`byte` 的全部取值都能被 `double` 精确表示，不会损失精度。

## 示例

<!-- doctest java/lang/Byte/ByteJob049.java#doubleValue-basic -->
```java
Byte d = Byte.valueOf((byte) 100);
System.out.println("100 的 doubleValue() = " + d.doubleValue());
// => 100 的 doubleValue() = 100.0
System.out.println("MIN_VALUE 的 doubleValue() = " + Byte.valueOf(Byte.MIN_VALUE).doubleValue());
// => MIN_VALUE 的 doubleValue() = -128.0
System.out.println("精确往返: " + ((byte) d.doubleValue() == 100));
// => 精确往返: true
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.lang.Byte#doubleValue}}

## 参见

- {{Jref java.lang.Byte#floatValue}} —— 拓宽为 `float`
- {{Jref java.lang.Byte#byteValue}} —— 取回原始 `byte`
- [`Byte`](../index.md) —— 这个类型的全部成员
