---
title: isEnum()
compat: java.lang.Class#isEnum
---

# isEnum()

```java
public boolean isEnum()
```

## 描述

`Class` 的 `isEnum` 判断这个类是否在源代码里被声明为**枚举**（`enum`）。只有枚举声明本身返回 `true`；枚举常量如果带有类体，它的运行时类是匿名子类，不代表枚举声明，需要用 `getDeclaringClass()` 取回枚举类型再判断。

## 返回值

返回 `boolean`：源码里声明为枚举时返回 `true`，否则返回 `false`。`Enum.class` 本身不是枚举声明，返回 `false`；普通类、接口、数组也都返回 `false`。

## 示例

<!-- doctest java/lang/Class/ClassMembers011.java#isEnum-basic -->
```java
System.out.println("Color.isEnum() -> " + Color.class.isEnum());
// => Color.isEnum() -> true
System.out.println("Color.RED.getDeclaringClass().isEnum() -> " + Color.RED.getDeclaringClass().isEnum());
// => Color.RED.getDeclaringClass().isEnum() -> true
System.out.println("Enum.isEnum() -> " + Enum.class.isEnum());
// => Enum.isEnum() -> false
System.out.println("String.isEnum() -> " + String.class.isEnum());
// => String.isEnum() -> false
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.lang.Class#isEnum}}

## 参见

- {{Jref java.lang.Class#getEnumConstants}}：取出全部枚举常量
- {{Jref java.lang.Class#getDeclaringClass}}：枚举常量的外层类
- [`Class`](../index.md)
