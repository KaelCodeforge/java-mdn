---
title: getTypeParameters()
compat: java.lang.Class#getTypeParameters
---

# getTypeParameters()

```java
public TypeVariable<Class<T>>[] getTypeParameters()
```

## 描述

`Class` 的 `getTypeParameters` 返回该泛型声明（类、接口等）声明的**类型参数**列表，顺序与源码中的声明顺序一致。声明不是泛型时返回长度为 0 的数组。

这个方法来自 `java.lang.reflect.GenericDeclaration` 接口，`Class` 是该接口的实现之一。

## 返回值

返回 `TypeVariable<Class<T>>[]`：每个元素对应一个类型参数，可读 `getName()` 得到参数名（如 `T`、`E`）；没有类型参数时返回长度 0 的空数组，不会返回 `null`。

## 异常

| 情况 | 抛出 |
|---|---|
| 运行时代码里的泛型签名不符合虚拟机规范的格式 | `java.lang.reflect.GenericSignatureFormatError` |

## 示例

**泛型类型**

<!-- doctest java/lang/Class/ClassMembers011.java#getTypeParameters-generic -->
```java
java.lang.reflect.TypeVariable<Class<Box>>[] boxParams = Box.class.getTypeParameters();
System.out.println("Box 类型参数个数: " + boxParams.length + "，名字: " + boxParams[0].getName());
// => Box 类型参数个数: 1，名字: T
java.lang.reflect.TypeVariable<Class<java.util.List>>[] listParams = java.util.List.class.getTypeParameters();
System.out.println("List 类型参数个数: " + listParams.length + "，名字: " + listParams[0].getName());
// => List 类型参数个数: 1，名字: E
```
<!-- /doctest -->

**非泛型类型**

<!-- doctest java/lang/Class/ClassMembers011.java#getTypeParameters-non-generic -->
```java
System.out.println("String 类型参数个数: " + String.class.getTypeParameters().length);
// => String 类型参数个数: 0
System.out.println("int 类型参数个数: " + int.class.getTypeParameters().length);
// => int 类型参数个数: 0
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.lang.Class#getTypeParameters}}

## 参见

- {{Jref java.lang.Class#toGenericString}}：把类型参数拼进完整描述里
- `java.lang.reflect.TypeVariable`：类型参数的反射表示，可用 `getName()` 读参数名
- [`Class`](../index.md)
