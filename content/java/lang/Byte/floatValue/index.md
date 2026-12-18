---
title: floatValue()
compat: java.lang.Byte#floatValue
---

# floatValue()

```java
public float floatValue()
```

## 描述

`Byte` 的实例方法 **`floatValue()`** 把当前对象的值经拓宽基本类型转换后作为 `float` 返回。

## 返回值

返回 `float`，数值与包装的 `byte` 相同；`byte` 的全部取值都能被 `float` 精确表示。

## 示例

<!-- doctest java/lang/Byte/ByteJob049.java#floatValue-basic -->
```java
Byte f = Byte.valueOf((byte) -123);
System.out.println("-123 的 floatValue() = " + f.floatValue());
// => -123 的 floatValue() = -123.0
System.out.println("MAX_VALUE 的 floatValue() = " + Byte.valueOf(Byte.MAX_VALUE).floatValue());
// => MAX_VALUE 的 floatValue() = 127.0
System.out.println("精确往返: " + ((byte) f.floatValue() == -123));
// => 精确往返: true
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.lang.Byte#floatValue}}

## 参见

- {{Jref java.lang.Byte#doubleValue}} —— 拓宽为 `double`
- {{Jref java.lang.Byte#byteValue}} —— 取回原始 `byte`
- [`Byte`](../index.md) —— 这个类型的全部成员
