---
title: getAnnotation()
compat: java.lang.Class#getAnnotation
---

# getAnnotation()

```java
public A getAnnotation(Class<A> annotationClass)
```

## 描述

`Class` 的 **`getAnnotation(Class<A>)`** 方法返回当前元素上指定类型的注解；如果该类型的注解不存在，返回 `null`。类型参数 `T`（方法签名中的 `A`）是要查询并在存在时返回的注解类型。

在 `Class` 上查询时，“存在”包括直接声明在当前类上的注解，以及按照 `@Inherited` 规则从父类继承下来的可继承注解类型。不是可继承注解类型的注解（未标 `@Inherited`）只看当前类自身，不会从父类继承。

## 参数

<dl class="api-list">
<dt><code>annotationClass</code></dt>
<dd>要查询的注解类型对应的 <code>Class</code> 对象。</dd>
</dl>

## 返回值

返回该元素上指定类型的注解实例；不存在时返回 `null`。

## 异常

| 情况 | 抛出的异常 |
|---|---|
| `annotationClass` 为 `null` | `NullPointerException` |

## 示例

**直接声明与继承查找**

<!-- doctest java/lang/Class/ClassJob009Annotations.java#getAnnotation-basic -->
```java
Marker direct = Base.class.getAnnotation(Marker.class);
System.out.println("Base 上的 Marker -> " + (direct == null ? null : direct.value()));
// => Base 上的 Marker -> base
Marker inherited = Sub.class.getAnnotation(Marker.class);
System.out.println("Sub 继承 @Inherited 的 Marker -> "
        + (inherited == null ? null : inherited.value()));
// => Sub 继承 @Inherited 的 Marker -> base
Marker own = SubWithMarker.class.getAnnotation(Marker.class);
System.out.println("SubWithMarker 自身的 Marker -> " + (own == null ? null : own.value()));
// => SubWithMarker 自身的 Marker -> subOwn
System.out.println("非 @Inherited 的 Tag 不会从父类继承 -> " + Sub.class.getAnnotation(Tag.class));
// => 非 @Inherited 的 Tag 不会从父类继承 -> null
```
<!-- /doctest -->

**参数为 null**

<!-- doctest java/lang/Class/ClassJob009Annotations.java#getAnnotation-null -->
```java
Class<Marker> noAnnotation = null;
try {
    Base.class.getAnnotation(noAnnotation);
} catch (NullPointerException ex) {
    System.out.println("getAnnotation(null) -> " + ex.getClass().getName());
// => getAnnotation(null) -> java.lang.NullPointerException
}
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.lang.Class#getAnnotation}}

## 参见

- {{Jref java.lang.Class#getDeclaredAnnotation}} —— 只看直接声明的注解，忽略继承
- {{Jref java.lang.Class#getAnnotationsByType}} —— 支持可重复注解
- {{Jref java.lang.Class#isAnnotationPresent}} —— 只判断注解是否存在
- [`Class`](../index.md) —— 这个类型的全部成员
