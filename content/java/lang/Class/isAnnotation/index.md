---
title: isAnnotation()
compat: java.lang.Class#isAnnotation
---

# isAnnotation()

```java
public boolean isAnnotation()
```

## 描述

`Class` 的 `isAnnotation` 判断当前对象是否代表一个**注解类型**（`@interface`）。注解类型在语言层面也是接口，所以对注解类型调用 `isInterface()` 同样返回 `true`。

## 返回值

返回 `boolean`：是注解类型返回 `true`，否则返回 `false`。普通接口、类、枚举、数组和基本类型都返回 `false`。

## 示例

<!-- doctest java/lang/Class/ClassMembers011.java#isAnnotation-basic -->
```java
System.out.println("Marker.isAnnotation() -> " + Marker.class.isAnnotation());
// => Marker.isAnnotation() -> true
System.out.println("Marker.isInterface() -> " + Marker.class.isInterface());
// => Marker.isInterface() -> true
System.out.println("Runnable.isAnnotation() -> " + Runnable.class.isAnnotation());
// => Runnable.isAnnotation() -> false
System.out.println("String.isAnnotation() -> " + String.class.isAnnotation());
// => String.isAnnotation() -> false
```
<!-- /doctest -->

注意注解类型同时满足 `isAnnotation()` 与 `isInterface()`，判断注解时要先看 `isAnnotation()`。

## 版本兼容性

{{Compat java.lang.Class#isAnnotation}}

## 参见

- {{Jref java.lang.Class#isInterface}}：所有注解类型也都是接口
- {{Jref java.lang.Class#isAnnotationPresent}}：查询某个注解是否出现在元素上
- [`Class`](../index.md)
