---
title: toString()
compat: java.lang.Class#toString
---

# toString()

```java
public String toString()
```

## 描述

`Class` 的 `toString` 返回这个类对象的字符串表示：以 `"class"` 或 `"interface"` 开头，后接一个空格和 `getName()` 返回的全限定名。如果当前对象代表基本类型，返回基本类型的名字；代表 `void` 时返回 `"void"`。这和直接打印 `SomeClass.class` 得到的结果一致。

## 返回值

返回 `String`：类返回 `class 全限定名`，接口（包括注解类型）返回 `interface 全限定名`，基本类型和 `void` 只返回类型名字。数组类型返回 `class ` 加上 `getName()` 的二进制名（如 `class [Ljava.lang.String;`）。

## 示例

<!-- doctest java/lang/Class/ClassMembers011.java#toString-basic -->
```java
System.out.println("String -> " + String.class.toString());
// => String -> class java.lang.String
System.out.println("Runnable -> " + Runnable.class.toString());
// => Runnable -> interface java.lang.Runnable
System.out.println("Marker -> " + Marker.class.toString());
// => Marker -> interface ClassMembers011$Marker
System.out.println("int -> " + int.class.toString());
// => int -> int
System.out.println("void -> " + void.class.toString());
// => void -> void
System.out.println("String[] -> " + String[].class.toString());
// => String[] -> class [Ljava.lang.String;
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.lang.Class#toString}}

## 参见

- {{Jref java.lang.Class#getName}}：全限定名，不含 `class` / `interface` 前缀
- {{Jref java.lang.Class#getTypeName}}：更适合展示的类型名，数组可读
- {{Jref java.lang.Class#toGenericString}}：带修饰符与类型参数
- [`Class`](../index.md)
