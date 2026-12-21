---
title: getAnnotationsByType()
compat: java.lang.Class#getAnnotationsByType
---

# getAnnotationsByType()

```java
public A[] getAnnotationsByType(Class<A> annotationClass)
```

## 描述

`Class` 的 **`getAnnotationsByType(Class<A>)`** 方法返回与当前元素关联的指定类型的所有注解；如果没有任何该类型的注解，返回长度为 0 的数组。

它与 {{Jref java.lang.Class#getAnnotation}} 的区别在于：如果参数是可重复注解类型，本方法会“穿透”容器注解（container annotation），找出一个或多个该类型的注解并展开返回。在 `Class` 上调用时，若当前类上没有直接找到，而参数类型是可继承的注解类型且父类非 `null`，还会到父类上继续查找。

调用方可以自由修改返回的数组，这不会影响其他调用方拿到的数组。

### 实现说明

`AnnotatedElement` 的默认实现按以下步骤工作：

1. 首先以 `annotationClass` 为参数调用 `getDeclaredAnnotationsByType(Class)`。
2. 如果返回的数组长度大于 0，就直接返回该数组。
3. 如果返回的数组长度为零，且这个 `AnnotatedElement` 是一个类、参数类型是可继承的注解类型、并且该元素的父类非 `null`，则返回在父类上以 `annotationClass` 为参数调用 `getAnnotationsByType(Class)` 的结果。
4. 否则返回长度为 0 的数组。

## 参数

<dl class="api-list">
<dt><code>T</code></dt>
<dd>要查询并在存在时返回的注解类型（类型参数）。</dd>
<dt><code>annotationClass</code></dt>
<dd>要查询的注解类型对应的 <code>Class</code> 对象。</dd>
</dl>

## 返回值

返回 `A[]`，包含与当前元素关联的指定类型注解（可重复注解展开为多个元素）；不存在时返回长度为 0 的数组。

## 异常

| 情况 | 抛出的异常 |
|---|---|
| `annotationClass` 为 `null` | `NullPointerException` |

## 示例

**单个、多个与继承场景**

<!-- doctest java/lang/Class/ClassJob009Annotations.java#getAnnotationsByType-basic -->
```java
Marker[] markers = Base.class.getAnnotationsByType(Marker.class);
System.out.println("Base 的 Marker 个数 -> " + markers.length + "，值 -> " + markers[0].value());
// => Base 的 Marker 个数 -> 1，值 -> base
Tag[] inheritedTags = Sub.class.getAnnotationsByType(Tag.class);
System.out.println("Sub 的 Tag 个数（非 @Inherited）-> " + inheritedTags.length);
// => Sub 的 Tag 个数（非 @Inherited）-> 0
Rep[] reps = Base.class.getAnnotationsByType(Rep.class);
String[] repValues = new String[reps.length];
for (int i = 0; i < reps.length; i++) {
    repValues[i] = reps[i].value();
}
Arrays.sort(repValues);
System.out.println("Base 的可重复 Rep -> " + Arrays.toString(repValues));
// => Base 的可重复 Rep -> [r1, r2]
```
<!-- /doctest -->

**参数为 null**

<!-- doctest java/lang/Class/ClassJob009Annotations.java#getAnnotationsByType-null -->
```java
Class<Tag> noTag = null;
try {
    Base.class.getAnnotationsByType(noTag);
} catch (NullPointerException ex) {
    System.out.println("getAnnotationsByType(null) -> " + ex.getClass().getName());
// => getAnnotationsByType(null) -> java.lang.NullPointerException
}
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.lang.Class#getAnnotationsByType}}

## 参见

- {{Jref java.lang.Class#getAnnotation}} —— 取单个指定类型的注解
- {{Jref java.lang.Class#getDeclaredAnnotationsByType}} —— 不查继承版本
- {{Jref java.lang.Class#getAnnotations}} —— 返回原始注解数组
- [`Class`](../index.md) —— 这个类型的全部成员
