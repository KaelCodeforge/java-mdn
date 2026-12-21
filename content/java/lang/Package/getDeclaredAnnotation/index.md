---
title: getDeclaredAnnotation()
compat: java.lang.Package#getDeclaredAnnotation
---

# getDeclaredAnnotation()

```java
public A getDeclaredAnnotation(Class<A> annotationClass)
```

## 描述

返回**直接出现在**这个包上的指定类型注解，没有则返回 `null`。`Package` 实现了 `AnnotatedElement`，包上的注解来自同包的 `package-info` 类，本方法委托给 `package-info` 类的 `getDeclaredAnnotation`。

它只认“直接出现”的注解：可重复注解如果写了多次、被编译器包进容器注解，对被重复的那个注解类型来说它只是“间接出现”，本方法返回 `null`。对包而言不存在继承过来的注解，所以结果通常与 `getAnnotation` 一致。

`Package` 实现 `AnnotatedElement` 接口，本方法采用接口给出的默认实现：先做一次空值检查，然后遍历 `getDeclaredAnnotations()` 的结果，返回第一个注解类型与参数类型匹配的注解。

## 参数

<dl class="api-list">
<dt><code>&lt;T&gt;</code></dt>
<dd>要查询并在直接存在时返回的注解类型。</dd>
<dt><code>annotationClass</code></dt>
<dd>要查询的注解类型的 <code>Class</code> 对象。不能为 <code>null</code>。</dd>
</dl>

## 返回值

返回 `A`：注解直接存在于 <code>package-info</code> 上时返回该注解实例；不存在或包里没有 <code>package-info</code> 时返回 <code>null</code>。注解对象不可变。

## 异常

| 情况 | 抛出的异常 |
|---|---|
| `annotationClass` 为 `null` | `NullPointerException` |

## 示例

<!-- doctest java/lang/Package/PackageJob052.java#getDeclaredAnnotation-basic -->
```java
Package tagged5 = annotatedPackage();
System.out.println("直接出现在 package-info 上的 Tag: " + tagged5.getDeclaredAnnotation(demoAnnotation("Tag")));
// => 直接出现在 package-info 上的 Tag: @demo.pkg.Tag(value=包级标签)
System.out.println("没有该注解时: " + String.class.getPackage().getDeclaredAnnotation(demoAnnotation("Tag")));
// => 没有该注解时: null
System.out.println("只间接出现（在容器注解里）时取不到: " + tagged5.getDeclaredAnnotation(demoAnnotation("Mark")));
// => 只间接出现（在容器注解里）时取不到: null
try {
    tagged5.getDeclaredAnnotation(null);
} catch (NullPointerException e) {
    System.out.println("annotationClass 为 null 抛: " + e.getClass().getSimpleName());
// => annotationClass 为 null 抛: NullPointerException
}
```
<!-- /doctest -->

直接标注的 `Tag` 能取到；不存在的注解返回 `null`；只以容器注解形式存在的可重复注解 `Mark` 也取不到，返回 `null`。

## 版本兼容性

{{Compat java.lang.Package#getDeclaredAnnotation}}

## 参见

- [`Package`](../index.md) —— 这个类型的全部成员
- {{Jref java.lang.Package#getAnnotation}} —— 查询存在的注解
- {{Jref java.lang.Package#getDeclaredAnnotationsByType}} —— 支持展开容器注解的声明式查询
- {{Jref java.lang.Package#getDeclaredAnnotations}} —— 全部直接标注的注解
