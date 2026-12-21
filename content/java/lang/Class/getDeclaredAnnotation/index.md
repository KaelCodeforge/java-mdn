---
title: getDeclaredAnnotation()
compat: java.lang.Class#getDeclaredAnnotation
---

# getDeclaredAnnotation()

```java
public A getDeclaredAnnotation(Class<A> annotationClass)
```

## 描述

`Class` 的 **`getDeclaredAnnotation(Class<A>)`** 方法返回直接存在于当前元素上的指定类型注解；如果没有直接存在，返回 `null`。

这个方法忽略继承的注解：只有在当前元素上直接声明（directly present）的注解才会返回；如果当前元素上没有直接存在的注解，返回 `null`。与 {{Jref java.lang.Class#getAnnotation}} 的差别正在这里，后者对可继承注解会去父类查找。

`Class` 实现 `AnnotatedElement` 接口，本方法采用接口给出的默认实现：先做一次空值检查，然后遍历 {{Jref java.lang.Class#getDeclaredAnnotations}} 的结果，返回第一个注解类型与参数类型匹配的注解。

## 参数

<dl class="api-list">
<dt><code>&lt;T&gt;</code></dt>
<dd>要查询并在直接存在时返回的注解类型。</dd>
<dt><code>annotationClass</code></dt>
<dd>要查询的注解类型对应的 <code>Class</code> 对象。</dd>
</dl>

## 返回值

返回直接存在于当前元素上的指定类型注解实例；没有直接存在时返回 `null`。

## 异常

| 情况 | 抛出的异常 |
|---|---|
| `annotationClass` 为 `null` | `NullPointerException` |

## 示例

**直接声明与继承的对比**

<!-- doctest java/lang/Class/ClassJob009Annotations.java#getDeclaredAnnotation-basic -->
```java
Marker baseDeclared = Base.class.getDeclaredAnnotation(Marker.class);
System.out.println("Base.getDeclaredAnnotation(Marker) -> "
        + (baseDeclared == null ? null : baseDeclared.value()));
// => Base.getDeclaredAnnotation(Marker) -> base
System.out.println("Sub.getDeclaredAnnotation(Marker) 看不到继承的 -> "
        + Sub.class.getDeclaredAnnotation(Marker.class));
// => Sub.getDeclaredAnnotation(Marker) 看不到继承的 -> null
Marker ownDeclared = SubWithMarker.class.getDeclaredAnnotation(Marker.class);
System.out.println("SubWithMarker.getDeclaredAnnotation(Marker) -> "
        + (ownDeclared == null ? null : ownDeclared.value()));
// => SubWithMarker.getDeclaredAnnotation(Marker) -> subOwn
```
<!-- /doctest -->

**参数为 null**

<!-- doctest java/lang/Class/ClassJob009Annotations.java#getDeclaredAnnotation-null -->
```java
Class<Marker> noMarker = null;
try {
    Base.class.getDeclaredAnnotation(noMarker);
} catch (NullPointerException ex) {
    System.out.println("getDeclaredAnnotation(null) -> " + ex.getClass().getName());
// => getDeclaredAnnotation(null) -> java.lang.NullPointerException
}
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.lang.Class#getDeclaredAnnotation}}

## 参见

- {{Jref java.lang.Class#getAnnotation}} —— 包含继承注解的查找
- {{Jref java.lang.Class#getDeclaredAnnotationsByType}} —— 支持可重复注解的直接查找
- {{Jref java.lang.Class#getDeclaredAnnotations}} —— 返回所有直接注解
- [`Class`](../index.md) —— 这个类型的全部成员
