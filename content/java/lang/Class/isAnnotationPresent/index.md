---
title: isAnnotationPresent()
compat: java.lang.Class#isAnnotationPresent
---

# isAnnotationPresent()

```java
public boolean isAnnotationPresent(java.lang.Class<? extends java.lang.annotation.Annotation> annotationClass)
```

## 描述

`Class` 的 `isAnnotationPresent` 判断当前类上是否存在指定类型的注解（`@Retention(RUNTIME)` 的注解才会出现在运行时）。如果此元素上存在指定类型的注解则返回 `true`，否则返回 `false`。这个方法主要设计用来方便地访问标记注解。

此方法返回的真值等价于 `getAnnotation(annotationClass) != null`；默认方法的方法体就规定为上述代码。注解默认不会被子类继承，除非注解类型本身标了 `@Inherited`。

## 参数

<dl class="api-list">
<dt><code>annotationClass</code></dt>
<dd>要查询的注解类型对应的 <code>Class</code> 对象，不能为 <code>null</code>。</dd>
</dl>

## 返回值

返回 `boolean`：当前类（或其继承链上可继承的注解）带有指定注解时返回 `true`，否则返回 `false`。

## 异常

| 情况 | 抛出 |
|---|---|
| `annotationClass` 为 `null` | `NullPointerException` |

## 示例

**查询注解**

<!-- doctest java/lang/Class/ClassMembers011.java#isAnnotationPresent-basic -->
```java
System.out.println("AnnotatedBase 上有 Marker: " + AnnotatedBase.class.isAnnotationPresent(Marker.class));
// => AnnotatedBase 上有 Marker: true
System.out.println("SubAnnotated 上继承到 Marker: " + SubAnnotated.class.isAnnotationPresent(Marker.class));
// => SubAnnotated 上继承到 Marker: false
System.out.println("String 上有 Marker: " + String.class.isAnnotationPresent(Marker.class));
// => String 上有 Marker: false
```
<!-- /doctest -->

**传入 null**

<!-- doctest java/lang/Class/ClassMembers011.java#isAnnotationPresent-null -->
```java
try {
    AnnotatedBase.class.isAnnotationPresent(null);
} catch (NullPointerException e) {
    System.out.println("传 null 抛: " + e.getClass().getSimpleName());
// => 传 null 抛: NullPointerException
}
```
<!-- /doctest -->

示例里的 `Marker` 没有标 `@Inherited`，所以 `SubAnnotated` 不会从父类继承到注解。

## 版本兼容性

{{Compat java.lang.Class#isAnnotationPresent}}

## 参见

- {{Jref java.lang.Class#getAnnotation}}：直接取出注解实例
- {{Jref java.lang.Class#getAnnotations}}：取出全部注解
- {{Jref java.lang.Class#isAnnotation}}：判断类型本身是不是注解类型
- [`Class`](../index.md)
