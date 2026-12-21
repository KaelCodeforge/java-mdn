---
title: getDeclaredAnnotations()
compat: java.lang.Module#getDeclaredAnnotations
---

# getDeclaredAnnotations()

```java
public Annotation[] getDeclaredAnnotations()
```

## 描述

`Module` 的 **`getDeclaredAnnotations()`** 返回直接出现在这个模块上的注解数组；在未命名模块上调用返回长度为 0 的空数组。

按 `AnnotatedElement` 的约定，它只返回**直接出现**在这个元素上的注解，不做继承查找；没有时返回长度为 0 的数组，不会返回 `null`。模块上的注解来自模块声明（`module-info`），返回的都是**声明注解**（declaration annotation）。调用方可以自由修改返回的数组，不会影响其他调用方拿到的数组。未命名模块没有模块声明，总是返回空数组。

## 返回值

返回 `Annotation[]`。没有注解或模块未命名时返回长度为 0 的数组，不会返回 `null`。

## 示例

<!-- doctest java/lang/Module/ModuleJob051Queries.java#getDeclaredAnnotations -->
```java
Module unnamed11 = ModuleJob051Queries.class.getModule();
Module base11 = Object.class.getModule();
System.out.println("未命名模块 getDeclaredAnnotations 长度: " + unnamed11.getDeclaredAnnotations().length);
// => 未命名模块 getDeclaredAnnotations 长度: 0
System.out.println("java.base getDeclaredAnnotations 长度: " + base11.getDeclaredAnnotations().length);
// => java.base getDeclaredAnnotations 长度: 0
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.lang.Module#getDeclaredAnnotations}}

## 参见

- {{Jref java.lang.Module#getAnnotations}} —— 返回存在的注解
- {{Jref java.lang.Module#getAnnotation}} —— 按类型取单个注解
- [`Module`](../index.md) —— 这个类型的全部成员
