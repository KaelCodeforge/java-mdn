---
title: getCanonicalName()
compat: java.lang.Class#getCanonicalName
---

# getCanonicalName()

```java
public String getCanonicalName()
```

## 描述

`Class` 的 **`getCanonicalName()`** 方法返回底层类的规范名称（canonical name），即 Java 语言规范所定义的名称。如果底层类没有规范名称（例如局部类、匿名类，或者组件类型没有规范名称的数组类），返回 `null`。

普通类的规范名称是包名加点号加类名；成员类的规范名称使用外层类名加点号连接（如 `Outer.Inner`）；数组的规范名称是组件类型的规范名称后接 `[]`；基本类型的规范名称就是类型关键字。

## 返回值

返回 `String`：存在规范名称时返回该名称（如 `java.lang.String`、`int[]`、`java.lang.String[]`、`Outer.Inner`）；不存在时返回 `null`。

## 示例

**普通类、数组与成员类**

<!-- doctest java/lang/Class/ClassJob009Types.java#getCanonicalName-basic -->
```java
System.out.println("String.class -> " + String.class.getCanonicalName());
// => String.class -> java.lang.String
System.out.println("int[].class -> " + int[].class.getCanonicalName());
// => int[].class -> int[]
System.out.println("String[].class -> " + String[].class.getCanonicalName());
// => String[].class -> java.lang.String[]
System.out.println("Dog.class -> " + Dog.class.getCanonicalName());
// => Dog.class -> ClassJob009Types.Dog
```
<!-- /doctest -->

**匿名类与局部类没有规范名称**

<!-- doctest java/lang/Class/ClassJob009Types.java#getCanonicalName-null -->
```java
Object anonymous = new Object() {
};
System.out.println("匿名类 -> " + anonymous.getClass().getCanonicalName());
// => 匿名类 -> null
class Local {
}
System.out.println("局部类 -> " + Local.class.getCanonicalName());
// => 局部类 -> null
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.lang.Class#getCanonicalName}}

## 参见

- {{Jref java.lang.Class#getName}} —— 返回二进制名称（成员类用 `$` 分隔）
- {{Jref java.lang.Class#getSimpleName}} —— 返回不含包名的简单名称
- {{Jref java.lang.Class#getTypeName}} —— 返回类型名称
- [`Class`](../index.md) —— 这个类型的全部成员
