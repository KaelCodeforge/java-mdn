---
title: byteValue()
compat: java.lang.Byte#byteValue
---

# byteValue()

```java
public byte byteValue()
```

## 描述

`Byte` 的实例方法 **`byteValue()`** 返回这个 `Byte` 对象所包装的原始 `byte` 值，等价于自动拆箱。

## 返回值

返回 `byte`，就是这个对象包装的数值，原样返回，不做任何转换。它覆盖了父类 `Number` 的同名方法，因此通过 `Number` 引用访问时也能得到正确的 `byte` 值。

## 示例

<!-- doctest java/lang/Byte/ByteJob049.java#byteValue-basic -->
```java
System.out.println("100 的 byteValue = " + Byte.valueOf((byte) 100).byteValue());
// => 100 的 byteValue = 100
System.out.println("-128 的 byteValue = " + Byte.valueOf((byte) -128).byteValue());
// => -128 的 byteValue = -128
System.out.println("byteValue() == 自动拆箱: " + (Byte.valueOf((byte) -7).byteValue() == -7));
// => byteValue() == 自动拆箱: true
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.lang.Byte#byteValue}}

## 参见

- {{Jref java.lang.Byte#intValue}} —— 拓宽为 `int`
- {{Jref java.lang.Number#byteValue}} —— 覆盖自父类的抽象方法
- [`Byte`](../index.md) —— 这个类型的全部成员
