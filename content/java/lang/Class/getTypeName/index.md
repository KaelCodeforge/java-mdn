---
title: getTypeName()
compat: java.lang.Class#getTypeName
---

# getTypeName()

```java
public String getTypeName()
```

## 描述

`Class` 的 `getTypeName` 返回一个便于阅读的类型名字符串。对普通类型就是 `getName()` 的结果；对数组类型会展开成 `组件类型名[]` 的形式（如 `java.lang.String[]`、`int[][]`），比 `getName` 里的 `[Ljava.lang.String;` 易读得多。

## 返回值

返回 `String`。非数组类型返回与 `getName()` 相同的名字（含包名、不带泛型参数）；基本类型返回 `int`、`void` 这类关键字；数组类型递归展开为 `组件类型名 + "[]"` 的形式。

## 示例

**普通类型**

<!-- doctest java/lang/Class/ClassMembers011.java#getTypeName-basic -->
```java
System.out.println("String -> " + String.class.getTypeName());
// => String -> java.lang.String
System.out.println("int -> " + int.class.getTypeName());
// => int -> int
System.out.println("void -> " + void.class.getTypeName());
// => void -> void
```
<!-- /doctest -->

**数组类型**

<!-- doctest java/lang/Class/ClassMembers011.java#getTypeName-array -->
```java
System.out.println("String[] -> " + String[].class.getTypeName());
// => String[] -> java.lang.String[]
System.out.println("int[][] -> " + int[][].class.getTypeName());
// => int[][] -> int[][]
System.out.println("匿名类 -> " + anonymous.getClass().getTypeName());
// => 匿名类 -> ClassMembers011$1
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.lang.Class#getTypeName}}

## 参见

- {{Jref java.lang.Class#getName}}：虚拟机视角的二进制名，数组用描述符写法
- {{Jref java.lang.Class#getSimpleName}}：不带包名的简单名
- {{Jref java.lang.Class#getCanonicalName}}：规范名
- {{Jref java.lang.Class#toGenericString}}：带修饰符和类型参数的描述
- [`Class`](../index.md)
