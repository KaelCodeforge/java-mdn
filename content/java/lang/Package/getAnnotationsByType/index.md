---
title: getAnnotationsByType()
compat: java.lang.Package#getAnnotationsByType
---

# getAnnotationsByType()

```java
public A[] getAnnotationsByType(Class<A> annotationClass)
```

## 描述

返回这个包上**指定类型的全部注解**，并且支持**可重复注解**：如果查询的是带 `@Repeatable` 的注解类型，方法会“看穿”它的容器注解，把容器里的每一个注解展开返回。包上的注解来自同包的 `package-info` 类。

与 `getAnnotation` 的区别正在于此：`getAnnotation` 对写了多次的可重复注解只能看到容器（对单个注解类型返回 `null`），而本方法会逐个取出。注解的返回顺序与它们在容器注解 `value` 中出现的顺序一致。

调用方可以自由修改返回的数组，这不会影响返回给其他调用方的数组。

### 实现说明

`AnnotatedElement` 的默认实现按以下步骤工作：

1. 首先以 `annotationClass` 为参数调用 `getDeclaredAnnotationsByType(Class)`。
2. 如果返回的数组长度大于 0，就直接返回该数组。
3. 如果返回的数组长度为零，且这个 `AnnotatedElement` 是一个类、参数类型是可继承的注解类型、并且该元素的父类非 `null`，则返回在父类上以 `annotationClass` 为参数调用 `getAnnotationsByType(Class)` 的结果。
4. 否则返回长度为 0 的数组。

对 `Package` 而言，包上的注解来自同包的 `package-info` 类，`Package` 把该调用委托给对应的 `package-info` 类。

## 参数

<dl class="api-list">
<dt><code>T</code></dt>
<dd>要查询并在存在时返回的注解类型（类型参数）。</dd>
<dt><code>annotationClass</code></dt>
<dd>要查询的注解类型的 <code>Class</code> 对象。它可以是普通注解，也可以是可重复注解；不能为 <code>null</code>。</dd>
</dl>

## 返回值

返回 `A[]`：该类型的注解数组。没有该注解（或包没有 `package-info`）时返回长度为 0 的数组，不会是 `null`。每次调用都返回新数组，修改它不影响其他调用方。若查询的可重复注解在 `package-info` 上只写了一次，也会返回长度为 1 的数组。

## 异常

| 情况 | 抛出的异常 |
|---|---|
| `annotationClass` 为 `null` | `NullPointerException` |

## 示例

<!-- doctest java/lang/Package/PackageJob052.java#getAnnotationsByType-basic -->
```java
Package tagged4 = annotatedPackage();
java.lang.annotation.Annotation[] marks = tagged4.getAnnotationsByType(demoAnnotation("Mark"));
System.out.println("可重复注解展开为两个: " + marks.length);
// => 可重复注解展开为两个: 2
System.out.println("逐个: " + java.util.Arrays.toString(marks));
// => 逐个: [@demo.pkg.Mark(value=a), @demo.pkg.Mark(value=b)]
System.out.println("java.lang 上为空数组: " + String.class.getPackage().getAnnotationsByType(demoAnnotation("Mark")).length);
// => java.lang 上为空数组: 0
try {
    tagged4.getAnnotationsByType(null);
} catch (NullPointerException e) {
    System.out.println("annotationClass 为 null 抛: " + e.getClass().getSimpleName());
// => annotationClass 为 null 抛: NullPointerException
}
```
<!-- /doctest -->

`demo.pkg` 上 `@Mark` 写了两次，被展开成两个注解返回；在 `java.lang` 上查询则得到空数组；参数为 `null` 时抛异常。

## 版本兼容性

{{Compat java.lang.Package#getAnnotationsByType}}

## 参见

- [`Package`](../index.md) —— 这个类型的全部成员
- {{Jref java.lang.Package#getDeclaredAnnotationsByType}} —— 只看直接或间接出现在本元素上的注解
- {{Jref java.lang.Package#getAnnotation}} —— 取单个注解，不展开容器
- {{Jref java.lang.Package#getAnnotations}} —— 取全部注解，可重复注解以容器形式出现
