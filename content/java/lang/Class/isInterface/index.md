---
title: isInterface()
compat: java.lang.Class#isInterface
---

# isInterface()

```java
public boolean isInterface()
```

## 描述

`Class` 的 `isInterface` 判断当前对象是否代表一个**接口类型**。注解类型（`@interface`）本质上是接口，所以它们也返回 `true`。

## 返回值

返回 `boolean`：代表接口时返回 `true`，否则返回 `false`。普通类、枚举、数组、基本类型和 `void` 都返回 `false`。

## 示例

<!-- doctest java/lang/Class/ClassMembers011.java#isInterface-basic -->
```java
System.out.println("Runnable.isInterface() -> " + Runnable.class.isInterface());
// => Runnable.isInterface() -> true
System.out.println("Marker.isInterface() -> " + Marker.class.isInterface());
// => Marker.isInterface() -> true
System.out.println("String.isInterface() -> " + String.class.isInterface());
// => String.isInterface() -> false
System.out.println("Color.isInterface() -> " + Color.class.isInterface());
// => Color.isInterface() -> false
System.out.println("int.isInterface() -> " + int.class.isInterface());
// => int.isInterface() -> false
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.lang.Class#isInterface}}

## 参见

- {{Jref java.lang.Class#isAnnotation}}：注解类型同时是接口，区分二者用它
- {{Jref java.lang.Class#getInterfaces}}：直接实现的接口列表
- [`Class`](../index.md)
