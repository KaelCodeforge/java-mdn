---
title: getAnnotatedInterfaces()
compat: java.lang.Class#getAnnotatedInterfaces
---

# getAnnotatedInterfaces()

```java
public AnnotatedType[] getAnnotatedInterfaces()
```

## 描述

`Class` 的 **`getAnnotatedInterfaces()`** 方法返回一组 `AnnotatedType`，用于表示当前 `Class` 所代表实体的父接口在“类型使用处”的信息。类型使用处的注解（例如 `implements @TypeUse Foo` 中的注解）与类型的声明处的注解是两回事。

如果当前 `Class` 表示一个类，返回数组中的元素对应声明里 `implements` 子句列出的各个接口；如果当前 `Class` 表示接口，则对应其 `extends` 子句直接扩展的接口。数组顺序与声明中子句的书序一致。数组中的每个元素都对应一个父接口，接口上没有类型注解时，该元素仍存在，只是 `getAnnotations()` 返回长度为 0 的数组。

如果当前 `Class` 表示 `Object`、数组类型、基本类型或 `void`，返回长度为 0 的数组。

## 返回值

返回 `AnnotatedType[]`，表示父接口使用处的数组；没有父接口或当前类型不属于类/接口时返回长度为 0 的数组。

## 示例

<!-- doctest java/lang/Class/ClassJob009Annotations.java#getAnnotatedInterfaces-basic -->
```java
AnnotatedType[] plain = Impl.class.getAnnotatedInterfaces();
System.out.println("Impl 的接口数 -> " + plain.length);
// => Impl 的接口数 -> 2
System.out.println("顺序与 implements 子句一致 -> "
        + plain[0].getType().getTypeName() + ", " + plain[1].getType().getTypeName());
// => 顺序与 implements 子句一致 -> ClassJob009Annotations$I1, ClassJob009Annotations$I2
System.out.println("Impl 接口上的类型注解数 -> " + plain[0].getAnnotations().length);
// => Impl 接口上的类型注解数 -> 0
AnnotatedType[] annotated = AnnotatedImpl.class.getAnnotatedInterfaces();
System.out.println("AnnotatedImpl 第一个接口注解数 -> " + annotated[0].getAnnotations().length);
// => AnnotatedImpl 第一个接口注解数 -> 1
System.out.println("AnnotatedImpl 第二个接口注解数 -> " + annotated[1].getAnnotations().length);
// => AnnotatedImpl 第二个接口注解数 -> 0
System.out.println("Object.class -> " + Object.class.getAnnotatedInterfaces().length);
// => Object.class -> 0
System.out.println("int.class -> " + int.class.getAnnotatedInterfaces().length);
// => int.class -> 0
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.lang.Class#getAnnotatedInterfaces}}

## 参见

- {{Jref java.lang.Class#getAnnotatedSuperclass}} —— 对应的父类类型使用信息
- {{Jref java.lang.Class#getInterfaces}} —— 只返回接口的 `Class` 对象
- {{Jref java.lang.Class#getGenericInterfaces}} —— 返回带泛型参数的接口类型
- [`Class`](../index.md) —— 这个类型的全部成员
