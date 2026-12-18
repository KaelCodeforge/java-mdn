---
title: toGenericString()
compat: java.lang.Class#toGenericString
---

# toGenericString()

```java
public String toGenericString()
```

## 描述

`Class` 的 `toGenericString` 返回描述当前类型的字符串，比 `toString()` 多出**修饰符**和**类型参数**。格式依次是：按规范顺序排列的类型修饰符、类型种类（基本类型没有这一段，其余是 `class`、`enum`、`interface` 或 `@interface`）、类型名，以及尖括号包裹、逗号分隔的类型参数列表（没有类型参数就省略）。

## 返回值

返回 `String`：包含修饰符、类型种类、类型名和类型参数的描述，例如 `public final class java.lang.String`、`public abstract interface java.lang.Runnable`。描述的是运行时的类型表示，所以可能出现源码里没写、或源码里不允许的修饰符；基本类型只返回类型名本身。

## 示例

<!-- doctest java/lang/Class/ClassMembers011.java#toGenericString-basic -->
```java
System.out.println("Box -> " + Box.class.toGenericString());
// => Box -> public static class ClassMembers011$Box<T>
System.out.println("String -> " + String.class.toGenericString());
// => String -> public final class java.lang.String
System.out.println("Runnable -> " + Runnable.class.toGenericString());
// => Runnable -> public abstract interface java.lang.Runnable
System.out.println("int -> " + int.class.toGenericString());
// => int -> int
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.lang.Class#toGenericString}}

## 参见

- {{Jref java.lang.Class#toString}}：不带修饰符和类型参数的简短描述
- {{Jref java.lang.Class#getTypeParameters}}：类型参数数组
- {{Jref java.lang.Class#getModifiers}}：修饰符位掩码
- [`Class`](../index.md)
