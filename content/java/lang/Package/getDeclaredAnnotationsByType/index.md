---
title: getDeclaredAnnotationsByType()
compat: java.lang.Package#getDeclaredAnnotationsByType
---

# getDeclaredAnnotationsByType()

```java
public A[] getDeclaredAnnotationsByType(Class<A> annotationClass)
```

## 描述

返回**直接或间接出现在**这个包上的指定类型注解，并支持**可重复注解**：查询带 `@Repeatable` 的注解类型时，会“看穿”容器注解，把容器里的每个注解按顺序展开返回。包上的注解来自同包的 `package-info` 类。

“直接出现”指注解本身标在 `package-info` 上；“间接出现”指它被包在容器注解里。两种情况下本方法都能取到，这正是它与 `getDeclaredAnnotation` 的区别。

## 参数

<dl class="api-list">
<dt><code>annotationClass</code></dt>
<dd>要查询的注解类型的 <code>Class</code> 对象。可以是普通注解，也可以是可重复注解；不能为 <code>null</code>。</dd>
</dl>

## 返回值

返回 `A[]`：该类型的注解数组，返回顺序与它们出现在容器注解 <code>value</code> 中的顺序一致。没有该注解（或包没有 <code>package-info</code>）时返回长度为 0 的数组，不会是 <code>null</code>。每次调用返回新数组，调用方可以自由修改。

## 异常

| 情况 | 抛出的异常 |
|---|---|
| `annotationClass` 为 `null` | `NullPointerException` |

## 示例

<!-- doctest java/lang/Package/PackageJob052.java#getDeclaredAnnotationsByType-basic -->
```java
Package tagged7 = annotatedPackage();
Annotation[] declaredMarks = tagged7.getDeclaredAnnotationsByType(demoAnnotation("Mark"));
System.out.println("展开后的可重复注解数量: " + declaredMarks.length);
// => 展开后的可重复注解数量: 2
System.out.println("逐个: " + java.util.Arrays.toString(declaredMarks));
// => 逐个: [@demo.pkg.Mark(value=a), @demo.pkg.Mark(value=b)]
System.out.println("java.lang 上为空数组: " + String.class.getPackage().getDeclaredAnnotationsByType(demoAnnotation("Mark")).length);
// => java.lang 上为空数组: 0
try {
    tagged7.getDeclaredAnnotationsByType(null);
} catch (NullPointerException e) {
    System.out.println("annotationClass 为 null 抛: " + e.getClass().getSimpleName());
// => annotationClass 为 null 抛: NullPointerException
}
```
<!-- /doctest -->

`demo.pkg` 上写了两次的 `@Mark` 被展开成两个注解按顺序返回；`java.lang` 上没有该注解，得到空数组；参数为 `null` 时抛异常。

## 版本兼容性

{{Compat java.lang.Package#getDeclaredAnnotationsByType}}

## 参见

- [`Package`](../index.md) —— 这个类型的全部成员
- {{Jref java.lang.Package#getAnnotationsByType}} —— 包含继承语义的同类查询
- {{Jref java.lang.Package#getDeclaredAnnotation}} —— 取单个直接注解，不穿透容器
- {{Jref java.lang.Package#getDeclaredAnnotations}} —— 全部直接标注的注解
