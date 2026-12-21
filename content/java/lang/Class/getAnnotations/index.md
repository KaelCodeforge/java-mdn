---
title: getAnnotations()
compat: java.lang.Class#getAnnotations
---

# getAnnotations()

```java
public Annotation[] getAnnotations()
```

## 描述

`Class` 的 **`getAnnotations()`** 方法返回当前元素上存在的所有注解。

如果元素上没有任何注解，返回长度为 0 的数组。在 `Class` 上调用时，返回结果包含直接声明在当前类上的注解，以及从父类继承下来的可继承注解（注解类型带有 `@Inherited`）。

对于可重复注解，本方法返回的是存放在字节码里的容器注解，不会把它展开成多个注解实例；需要按类型取出重复注解请使用 {{Jref java.lang.Class#getAnnotationsByType}}。

调用方可以自由修改返回的数组，这不会影响其他调用方拿到的数组。

## 返回值

返回 `Annotation[]`，包含当前元素上存在的注解；没有注解时返回长度为 0 的数组。

## 示例

<!-- doctest java/lang/Class/ClassJob009Annotations.java#getAnnotations-basic -->
```java
Annotation[] baseAnnotations = Base.class.getAnnotations();
System.out.println("Base.getAnnotations() -> " + annotationNames(baseAnnotations));
// => Base.getAnnotations() -> [Marker, Reps, Tag]
System.out.println("Sub.getAnnotations() 只含可继承的 -> "
        + annotationNames(Sub.class.getAnnotations()));
// => Sub.getAnnotations() 只含可继承的 -> [Marker]
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.lang.Class#getAnnotations}}

## 参见

- {{Jref java.lang.Class#getDeclaredAnnotations}} —— 只返回直接声明的注解
- {{Jref java.lang.Class#getAnnotationsByType}} —— 按类型取注解并展开可重复注解
- {{Jref java.lang.Class#getAnnotation}} —— 取单个指定类型的注解
- [`Class`](../index.md) —— 这个类型的全部成员
