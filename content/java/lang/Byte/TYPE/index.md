---
title: TYPE
compat: java.lang.Byte#TYPE
---

# TYPE

```java
public static final Class<Byte> TYPE
```

## 描述

`Byte` 的静态常量 **`TYPE`** 是表示基本类型 `byte` 的 `Class` 实例，与 `byte.class` 是同一个对象。

## 字段值

类型 `Class<Byte>`，值就是 `byte.class`。注意 `Byte.class` 表示包装类型 `Byte`，与 `Byte.TYPE` 不同；需要区分基本类型与包装类型的反射代码（例如判断方法参数类型）时要用 `Byte.TYPE`。

## 示例

<!-- doctest java/lang/Byte/ByteJob049.java#TYPE-basic -->
```java
System.out.println("Byte.TYPE == byte.class: " + (Byte.TYPE == byte.class));
// => Byte.TYPE == byte.class: true
System.out.println("Byte.TYPE.getName() = " + Byte.TYPE.getName());
// => Byte.TYPE.getName() = byte
System.out.println("Byte.TYPE.isPrimitive() = " + Byte.TYPE.isPrimitive());
// => Byte.TYPE.isPrimitive() = true
System.out.println("Byte.class == Byte.TYPE: " + (Byte.class == Byte.TYPE));
// => Byte.class == Byte.TYPE: false
System.out.println("Byte.class.getName() = " + Byte.class.getName());
// => Byte.class.getName() = java.lang.Byte
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.lang.Byte#TYPE}}

## 参见

- {{Jref java.lang.Byte#SIZE}} —— `byte` 的位数
- {{Jref java.lang.Short#TYPE}} —— 同类包装类的基本类型镜像
- [`Byte`](../index.md) —— 这个类型的全部成员
