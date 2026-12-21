---
title: getDeclaredAnnotations()
compat: java.lang.Class#getDeclaredAnnotations
---

# getDeclaredAnnotations()

```java
public Annotation[] getDeclaredAnnotations()
```

## 描述

`Class` 的 **`getDeclaredAnnotations()`** 方法返回直接存在于当前元素上的所有注解，忽略继承的注解。

如果当前元素上没有直接存在的注解，返回长度为 0 的数组。对于可重复注解，返回的是容器注解，不会展开成多个注解实例。调用方可以自由修改返回的数组，这不会影响其他调用方拿到的数组。

## 返回值

返回 `Annotation[]`，包含直接存在于当前元素上的注解；没有时返回长度为 0 的数组。调用方可以自由修改返回的数组，这不会影响返回给其他调用方的数组。

## 示例

<!-- doctest java/lang/Class/ClassJob009Annotations.java#getDeclaredAnnotations-basic -->
```java
System.out.println("Base.getDeclaredAnnotations() -> "
        + annotationNames(Base.class.getDeclaredAnnotations()));
// => Base.getDeclaredAnnotations() -> [Marker, Reps, Tag]
System.out.println("Sub.getDeclaredAnnotations() 个数 -> "
        + Sub.class.getDeclaredAnnotations().length);
// => Sub.getDeclaredAnnotations() 个数 -> 0
System.out.println("SubWithMarker.getDeclaredAnnotations() -> "
        + annotationNames(SubWithMarker.class.getDeclaredAnnotations()));
// => SubWithMarker.getDeclaredAnnotations() -> [Marker]
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.lang.Class#getDeclaredAnnotations}}

## 参见

- {{Jref java.lang.Class#getAnnotations}} —— 包含继承注解的完整结果
- {{Jref java.lang.Class#getDeclaredAnnotation}} —— 按类型取直接注解
- {{Jref java.lang.Class#getDeclaredAnnotationsByType}} —— 按类型取直接或间接注解并展开
- [`Class`](../index.md) —— 这个类型的全部成员
