---
title: TYPE
compat: java.lang.Short#TYPE
---

# TYPE

```java
public static final Class<Short> TYPE
```

## 描述

`Short` 的 **`TYPE`** 字段是表示基本类型 `short` 的 `Class` 实例，效果等同于 `short.class`。

## 字段值

类型 `Class<Short>`，值为 `short.class`。标记为 `static final`，属于类本身。

注意区分 `Short.TYPE` 与 `Short.class`：前者是基本类型 `short` 的类对象，`getName()` 返回 `"short"`、`isPrimitive()` 为 `true`；后者是包装类 `java.lang.Short` 的类对象，`getName()` 返回 `"java.lang.Short"`。

## 示例

<!-- doctest java/lang/Short/ShortJob046.java#TYPE-basic -->
```java
System.out.println("Short.TYPE == short.class: " + (Short.TYPE == short.class));
// => Short.TYPE == short.class: true
System.out.println("Short.TYPE.getName() = " + Short.TYPE.getName());
// => Short.TYPE.getName() = short
System.out.println("Short.TYPE.isPrimitive() = " + Short.TYPE.isPrimitive());
// => Short.TYPE.isPrimitive() = true
System.out.println("Short.class == Short.TYPE: " + (Short.class == Short.TYPE));
// => Short.class == Short.TYPE: false
System.out.println("Short.class.getName() = " + Short.class.getName());
// => Short.class.getName() = java.lang.Short
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.lang.Short#TYPE}}

## 参见

- {{Jref java.lang.Class#isPrimitive}} —— 判断是否为基本类型的类对象
- {{Jref java.lang.Integer#TYPE}} —— `int` 的基本类型镜像
- [`Short`](../index.md) —— 这个类型的全部成员
