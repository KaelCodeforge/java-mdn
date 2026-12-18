---
title: isPrimitive()
compat: java.lang.Class#isPrimitive
---

# isPrimitive()

```java
public boolean isPrimitive()
```

## 描述

`Class` 的 `isPrimitive` 判断指定的 `Class` 对象是否代表**基本类型**。虚拟机预定义了 9 个对象来代表 8 种基本类型外加 `void`，只能通过 `Boolean.TYPE`、`Integer.TYPE`、`Void.TYPE` 这类静态常量（或 `int.class` 字面量）访问，也只有它们会让这个方法返回 `true`。

## 返回值

返回 `boolean`：代表 `boolean`、`byte`、`char`、`short`、`int`、`long`、`float`、`double` 或 `void` 时返回 `true`，否则返回 `false`。包装类（如 `Integer.class`）、基本类型数组（如 `int[].class`）和普通类都返回 `false`。

## 示例

<!-- doctest java/lang/Class/ClassMembers011.java#isPrimitive-basic -->
```java
System.out.println("int.isPrimitive() -> " + int.class.isPrimitive());
// => int.isPrimitive() -> true
System.out.println("void.isPrimitive() -> " + void.class.isPrimitive());
// => void.isPrimitive() -> true
System.out.println("boolean.isPrimitive() -> " + boolean.class.isPrimitive());
// => boolean.isPrimitive() -> true
System.out.println("Integer.isPrimitive() -> " + Integer.class.isPrimitive());
// => Integer.isPrimitive() -> false
System.out.println("int[].isPrimitive() -> " + int[].class.isPrimitive());
// => int[].isPrimitive() -> false
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.lang.Class#isPrimitive}}

## 参见

- {{Jref java.lang.Class#isArray}}：数组类型
- {{Jref java.lang.Class#getName}}：基本类型的名字就是关键字本身
- [`Class`](../index.md)
