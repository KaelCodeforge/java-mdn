---
title: getDeclaredAnnotations()
compat: java.lang.Package#getDeclaredAnnotations
---

# getDeclaredAnnotations()

```java
public Annotation[] getDeclaredAnnotations()
```

## 描述

返回**直接出现在**这个包上的全部注解，忽略继承的注解。包上的注解来自同包的 `package-info` 类，本方法委托给 `package-info` 类的 `getDeclaredAnnotations`。

可重复注解写了多次时，`package-info` 上直接出现的是编译器生成的**容器注解**，所以本方法返回容器注解本身，不展开；要展开请用 `getDeclaredAnnotationsByType`。

## 返回值

返回 `Annotation[]`：直接标注在包上的所有注解；没有时返回长度为 0 的数组，不会是 `null`。每次调用返回新数组，修改它不影响其他调用方；注解实例不可变。

## 示例

<!-- doctest java/lang/Package/PackageJob052.java#getDeclaredAnnotations-basic -->
```java
Package tagged6 = annotatedPackage();
Annotation[] declared = tagged6.getDeclaredAnnotations();
System.out.println("注解数组非 null: " + (declared != null));
// => 注解数组非 null: true
System.out.println("直接标注的注解: " + java.util.Arrays.toString(declared));
// => 直接标注的注解: [@demo.pkg.Tag(value=包级标签), @demo.pkg.Marks(value=[@demo.pkg.Mark(value=a), @demo.pkg.Mark(value=b)])]
System.out.println("java.lang 为空数组: " + String.class.getPackage().getDeclaredAnnotations().length);
// => java.lang 为空数组: 0
```
<!-- /doctest -->

`demo.pkg` 的 `package-info` 上直接标了 `Tag`，重复的 `Mark` 则合并成容器注解 `Marks` 一起返回；`java.lang` 没有包注解，得到空数组。

## 版本兼容性

{{Compat java.lang.Package#getDeclaredAnnotations}}

## 参见

- [`Package`](../index.md) —— 这个类型的全部成员
- {{Jref java.lang.Package#getAnnotations}} —— 查询存在的全部注解
- {{Jref java.lang.Package#getDeclaredAnnotationsByType}} —— 按类型取并展开可重复注解
- {{Jref java.lang.Package#getDeclaredAnnotation}} —— 按类型取单个直接注解
