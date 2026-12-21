---
title: getSuperclass()
compat: java.lang.Class#getSuperclass
---

# getSuperclass()

```java
public Class<? super T> getSuperclass()
```

## 描述

`Class` 的 `getSuperclass` 返回当前对象所代表的实体（类、接口、基本类型或 `void`）的**直接父类**。只有引用类型中的类才有父类，其余情况返回 `null`。

## 返回值

返回父类的 `Class` 对象，类型是 `Class<? super T>`。以下情况返回 `null`：

- 本对象代表 `Object` 类；
- 本对象代表接口；
- 本对象代表基本类型或 `void`。

如果本对象代表数组类型，返回 `Object.class`（数组的父类是 `Object`）。数组的组件类型不会通过这个方法体现。

## 示例

**普通类**

<!-- doctest java/lang/Class/ClassMembers011.java#getSuperclass-basic -->
```java
System.out.println("ArrayList -> " + java.util.ArrayList.class.getSuperclass());
// => ArrayList -> class java.util.AbstractList
System.out.println("Nested -> " + Nested.class.getSuperclass());
// => Nested -> class java.lang.Object
```
<!-- /doctest -->

**返回 null 的情况**

<!-- doctest java/lang/Class/ClassMembers011.java#getSuperclass-null-cases -->
```java
System.out.println("Object -> " + Object.class.getSuperclass());
// => Object -> null
System.out.println("Runnable -> " + Runnable.class.getSuperclass());
// => Runnable -> null
System.out.println("int -> " + int.class.getSuperclass());
// => int -> null
System.out.println("void -> " + void.class.getSuperclass());
// => void -> null
```
<!-- /doctest -->

**数组类**

<!-- doctest java/lang/Class/ClassMembers011.java#getSuperclass-array -->
```java
System.out.println("String[] -> " + String[].class.getSuperclass());
// => String[] -> class java.lang.Object
System.out.println("int[] -> " + int[].class.getSuperclass());
// => int[] -> class java.lang.Object
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.lang.Class#getSuperclass}}

## 参见

- {{Jref java.lang.Class#getInterfaces}}：直接实现的接口
- {{Jref java.lang.Class#getComponentType}}：数组的组件类型
- {{Jref java.lang.Class#isInterface}}：判断是否为接口
- [`Class`](../index.md)
