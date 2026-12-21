---
title: getDeclaredAnnotationsByType()
compat: java.lang.Class#getDeclaredAnnotationsByType
---

# getDeclaredAnnotationsByType()

```java
public A[] getDeclaredAnnotationsByType(Class<A> annotationClass)
```

## 描述

`Class` 的 **`getDeclaredAnnotationsByType(Class<A>)`** 方法返回直接或间接存在于当前元素上的指定类型注解，忽略从父类继承来的注解。

如果既没有直接存在、也没有通过容器间接存在的指定类型注解，返回长度为 0 的数组。与 {{Jref java.lang.Class#getDeclaredAnnotation}} 的区别是：本方法能识别可重复注解类型，会穿透容器注解找出一个或多个该类型的注解并展开返回。如果同类型的注解既有直接出现的又有通过容器间接出现的，返回数组的元素顺序由 `getDeclaredAnnotations()` 的结果决定。

调用方可以自由修改返回的数组，这不会影响其他调用方拿到的数组。

默认实现可以多次调用 `getDeclaredAnnotation(Class)`，以找到一个直接出现的注解，并在注解类型可重复时找到一个容器注解；如果注解类型 `annotationClass` 的注解被发现有既有直接出现、又有间接出现的情况，则会调用 `getDeclaredAnnotations()` 来决定返回数组中元素的顺序。另一种方式是，默认实现只调用一次 `getDeclaredAnnotations()`，再检查返回的数组以同时找出直接出现和间接出现的注解；此时假定调用 `getDeclaredAnnotations()` 的结果与调用 `getDeclaredAnnotation(Class)` 的结果一致。

## 参数

<dl class="api-list">
<dt><code>annotationClass</code></dt>
<dd>要查询的注解类型对应的 <code>Class</code> 对象。</dd>
</dl>

## 返回值

返回 `A[]`，包含直接或间接存在于当前元素上的指定类型注解（可重复注解会展开）；不存在时返回长度为 0 的数组。

## 异常

| 情况 | 抛出的异常 |
|---|---|
| `annotationClass` 为 `null` | `NullPointerException` |

## 示例

**可重复注解与直接注解**

<!-- doctest java/lang/Class/ClassJob009Annotations.java#getDeclaredAnnotationsByType-basic -->
```java
Rep[] declaredReps = Base.class.getDeclaredAnnotationsByType(Rep.class);
String[] declaredValues = new String[declaredReps.length];
for (int i = 0; i < declaredReps.length; i++) {
    declaredValues[i] = declaredReps[i].value();
}
Arrays.sort(declaredValues);
System.out.println("Base.getDeclaredAnnotationsByType(Rep) -> " + Arrays.toString(declaredValues));
// => Base.getDeclaredAnnotationsByType(Rep) -> [r1, r2]
System.out.println("Sub.getDeclaredAnnotationsByType(Marker) 个数 -> "
        + Sub.class.getDeclaredAnnotationsByType(Marker.class).length);
// => Sub.getDeclaredAnnotationsByType(Marker) 个数 -> 0
Marker[] ownDeclaredMarkers = SubWithMarker.class.getDeclaredAnnotationsByType(Marker.class);
System.out.println("SubWithMarker.getDeclaredAnnotationsByType(Marker) -> "
        + ownDeclaredMarkers[0].value());
// => SubWithMarker.getDeclaredAnnotationsByType(Marker) -> subOwn
```
<!-- /doctest -->

**参数为 null**

<!-- doctest java/lang/Class/ClassJob009Annotations.java#getDeclaredAnnotationsByType-null -->
```java
Class<Rep> noRep = null;
try {
    Base.class.getDeclaredAnnotationsByType(noRep);
} catch (NullPointerException ex) {
    System.out.println("getDeclaredAnnotationsByType(null) -> " + ex.getClass().getName());
// => getDeclaredAnnotationsByType(null) -> java.lang.NullPointerException
}
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.lang.Class#getDeclaredAnnotationsByType}}

## 参见

- {{Jref java.lang.Class#getDeclaredAnnotation}} —— 按类型取单个直接注解
- {{Jref java.lang.Class#getAnnotationsByType}} —— 包含继承查找的版本
- {{Jref java.lang.Class#getDeclaredAnnotations}} —— 返回原始直接注解数组
- [`Class`](../index.md) —— 这个类型的全部成员
