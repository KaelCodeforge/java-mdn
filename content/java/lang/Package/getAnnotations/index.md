---
title: getAnnotations()
compat: java.lang.Package#getAnnotations
---

# getAnnotations()

```java
public Annotation[] getAnnotations()
```

## 描述

返回这个包上**当前存在的全部注解**。包上的注解来自同包的 `package-info` 类；没有 `package-info` 或它没标任何注解时，返回长度为 0 的数组。

可重复注解如果在 `package-info` 上写了多次，编译器会把它们放进一个容器注解；`getAnnotations()` 返回的是**容器注解**本身，而不会展开成多个单个注解。需要展开时用 `getAnnotationsByType`。

## 返回值

返回 `Annotation[]`：包含包上存在的所有注解，没有时返回长度为 0 的数组（不会是 `null`）。每次调用都返回新数组，调用方可以随意修改它，不会影响其他调用方拿到的数组。注解实例本身不可变。

## 示例

<!-- doctest java/lang/Package/PackageJob052.java#getAnnotations-basic -->
```java
Package tagged3 = annotatedPackage();
Annotation[] all = tagged3.getAnnotations();
System.out.println("注解数组非 null: " + (all != null));
// => 注解数组非 null: true
System.out.println("得到的注解: " + java.util.Arrays.toString(all));
// => 得到的注解: [@demo.pkg.Tag(value=包级标签), @demo.pkg.Marks(value=[@demo.pkg.Mark(value=a), @demo.pkg.Mark(value=b)])]
System.out.println("java.lang 没有包注解: " + String.class.getPackage().getAnnotations().length);
// => java.lang 没有包注解: 0
```
<!-- /doctest -->

`demo.pkg` 的 `package-info` 上有一个普通注解 `Tag`，重复的 `Mark` 则被编译器收进容器注解 `Marks` 一起返回；`java.lang` 没有包注解，得到长度 0 的数组。

## 版本兼容性

{{Compat java.lang.Package#getAnnotations}}

## 参见

- [`Package`](../index.md) —— 这个类型的全部成员
- {{Jref java.lang.Package#getDeclaredAnnotations}} —— 只取直接标注的注解
- {{Jref java.lang.Package#getAnnotationsByType}} —— 按类型取，并展开可重复注解
- {{Jref java.lang.Package#getAnnotation}} —— 按类型取单个注解
