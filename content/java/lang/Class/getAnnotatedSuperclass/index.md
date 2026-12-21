---
title: getAnnotatedSuperclass()
compat: java.lang.Class#getAnnotatedSuperclass
---

# getAnnotatedSuperclass()

```java
public AnnotatedType getAnnotatedSuperclass()
```

## 描述

`Class` 的 **`getAnnotatedSuperclass()`** 方法返回一个 `AnnotatedType` 对象，表示当前 `Class` 所代表实体在 `extends` 子句中指定父类时的类型使用处信息。类型使用处的注解与类型声明处的注解是两回事。

如果当前 `Class` 表示的类型声明中没有显式标注带注解的父类，返回的 `AnnotatedType` 对象仍然表示父类，只是其中没有注解。

如果当前 `Class` 表示 `Object`、接口类型、数组类型、基本类型或 `void`，返回 `null`。

## 返回值

返回表示父类的 `AnnotatedType` 对象；当当前类型是 `Object`、接口、数组、基本类型或 `void` 时返回 `null`。

## 示例

<!-- doctest java/lang/Class/ClassJob009Annotations.java#getAnnotatedSuperclass-basic -->
```java
AnnotatedType superType = AnnotatedSuper.class.getAnnotatedSuperclass();
System.out.println("父类类型 -> " + superType.getType().getTypeName());
// => 父类类型 -> ClassJob009Annotations$Base
System.out.println("父类上的类型注解数 -> " + superType.getAnnotations().length);
// => 父类上的类型注解数 -> 1
AnnotatedType baseSuper = Base.class.getAnnotatedSuperclass();
System.out.println("Base 的父类 -> " + baseSuper.getType().getTypeName());
// => Base 的父类 -> java.lang.Object
System.out.println("Base 父类上的类型注解数 -> " + baseSuper.getAnnotations().length);
// => Base 父类上的类型注解数 -> 0
System.out.println("Object.class -> " + Object.class.getAnnotatedSuperclass());
// => Object.class -> null
System.out.println("接口 I1 -> " + I1.class.getAnnotatedSuperclass());
// => 接口 I1 -> null
System.out.println("int.class -> " + int.class.getAnnotatedSuperclass());
// => int.class -> null
System.out.println("String[].class -> " + String[].class.getAnnotatedSuperclass());
// => String[].class -> null
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.lang.Class#getAnnotatedSuperclass}}

## 参见

- {{Jref java.lang.Class#getAnnotatedInterfaces}} —— 对应的父接口类型使用信息
- {{Jref java.lang.Class#getSuperclass}} —— 只返回父类的 `Class` 对象
- {{Jref java.lang.Class#getGenericSuperclass}} —— 返回带泛型参数的父类类型
- [`Class`](../index.md) —— 这个类型的全部成员
