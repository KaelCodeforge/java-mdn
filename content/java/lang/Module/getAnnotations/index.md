---
title: getAnnotations()
compat: java.lang.Module#getAnnotations
---

# getAnnotations()

```java
public Annotation[] getAnnotations()
```

## 描述

`Module` 的 **`getAnnotations()`** 返回这个模块上的注解数组；在未命名模块上调用返回长度为 0 的空数组。

按 `AnnotatedElement` 的约定，它返回该元素上**存在**的注解；没有注解时返回长度为 0 的数组，不会返回 `null`。模块上的注解来自模块声明（`module-info`），返回的都是**声明注解**（declaration annotation）。调用方可以自由修改返回的数组，不会影响其他调用方拿到的数组。

## 返回值

返回 `Annotation[]`。没有注解或模块未命名时返回长度为 0 的数组，不会返回 `null`。

## 示例

<!-- doctest java/lang/Module/ModuleJob051Queries.java#getAnnotations -->
```java
Module unnamed10 = ModuleJob051Queries.class.getModule();
Module base10 = Object.class.getModule();
System.out.println("未命名模块 getAnnotations 长度: " + unnamed10.getAnnotations().length);
// => 未命名模块 getAnnotations 长度: 0
System.out.println("java.base getAnnotations 长度: " + base10.getAnnotations().length);
// => java.base getAnnotations 长度: 0
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.lang.Module#getAnnotations}}

## 参见

- {{Jref java.lang.Module#getAnnotation}} —— 按类型取单个注解
- {{Jref java.lang.Module#getDeclaredAnnotations}} —— 只返回直接声明的注解
- [`Module`](../index.md) —— 这个类型的全部成员
