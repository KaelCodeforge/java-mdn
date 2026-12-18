---
title: Class
compat: java.lang.Class
---

# Class

**`Class`** 是运行期类的元对象：每个类、接口、枚举、注解、数组、基本类型和 `void` 在 JVM 中都对应一个 `Class` 实例，反射 API 从这个对象出发读取名称、构造器、字段、方法和注解。

## 描述

`Class` 类的实例表示正在运行的 Java 应用中的类和接口。枚举是一种类，注解是一种接口。每个数组也属于一个类，由所有元素类型相同、维数相同的数组共享同一个 `Class` 对象。八种基本类型（`boolean`、`byte`、`char`、`short`、`int`、`long`、`float`、`double`）以及关键字 `void` 也分别由 `Class` 对象表示。

```java
public final class Class<T> implements java.io.Serializable, java.lang.reflect.GenericDeclaration, java.lang.reflect.Type, java.lang.reflect.AnnotatedElement
```

`Class` 没有公开构造器。`Class` 对象由 JVM 在类加载时自动创建，或者由类加载器的 `defineClass` 方法产生。

官方文档给出了用 `Class` 对象打印对象类名的例子：

```java
void printClassName(Object obj) {
    System.out.println("The class of " + obj + " is " + obj.getClass().getName());
}
```

也可以使用类字面量获取某个命名类型（或 `void`）的 `Class` 对象，例如 `Foo.class`、`int.class`、`void.class`：

```java
System.out.println("The name of class Foo is: " + Foo.class.getName());
```

类型参数 `T` 表示这个 `Class` 对象所建模的类；例如 `String.class` 的类型是 `Class<String>`。如果不关心或不知道被建模的类型，使用 `Class<?>`。

从 `Class` 对象出发可以完成几类常见工作：用 {{Jref java.lang.Class#getName}}、{{Jref java.lang.Class#getSimpleName}}、{{Jref java.lang.Class#getCanonicalName}} 获取名称；用 {{Jref java.lang.Class#forName-String}} 按名称加载类；用 {{Jref java.lang.Class#cast}}、{{Jref java.lang.Class#asSubclass}} 做带检查的类型转换；用 {{Jref java.lang.Class#getConstructor}}、{{Jref java.lang.Class#getDeclaredConstructors}} 获取构造器；用 {{Jref java.lang.Class#getDeclaredField}}、{{Jref java.lang.Class#getDeclaredClasses}} 获取声明的成员；用 {{Jref java.lang.Class#getAnnotation}}、{{Jref java.lang.Class#getAnnotations}} 以及 `getDeclaredAnnotation` 系列读取注解；用 {{Jref java.lang.Class#getAnnotatedSuperclass}}、{{Jref java.lang.Class#getAnnotatedInterfaces}} 读取类型使用处的注解。

## 示例

**获取 Class 对象的几种途径**

<!-- doctest java/lang/Class/ClassJob009Overview.java#class-object-sources -->
```java
Point point = new Point();
System.out.println("getClass() 得到运行时类 -> " + point.getClass().getName());
// => getClass() 得到运行时类 -> ClassJob009Overview$Point
System.out.println("类字面量 Point.class 是同一个对象 -> " + (Point.class == point.getClass()));
// => 类字面量 Point.class 是同一个对象 -> true
System.out.println("Class.forName 按全限定名取 -> " + Class.forName("java.lang.String").getName());
// => Class.forName 按全限定名取 -> java.lang.String
System.out.println("数组共享同一个 Class 对象 -> "
        + (new int[1].getClass() == new int[5].getClass()));
// => 数组共享同一个 Class 对象 -> true
System.out.println("基本类型也有 Class 对象 -> " + int.class.getName());
// => 基本类型也有 Class 对象 -> int
```
<!-- /doctest -->

**通过 Class 对象读取类型信息**

<!-- doctest java/lang/Class/ClassJob009Overview.java#class-object-reflection -->
```java
System.out.println("String 的父类 -> " + String.class.getSuperclass().getName());
// => String 的父类 -> java.lang.Object
System.out.println("Point 声明的字段数 -> " + Point.class.getDeclaredFields().length);
// => Point 声明的字段数 -> 1
System.out.println("Class 自身是 final 且有类型参数 -> "
        + (Class.class.getTypeParameters().length == 1)
        + "，类名 " + Class.class.getName());
// => Class 自身是 final 且有类型参数 -> true，类名 java.lang.Class
Annotation[] annotations = ClassJob009Overview.class.getAnnotations();
System.out.println("本类声明注解数 -> " + annotations.length);
// => 本类声明注解数 -> 0
```
<!-- /doctest -->

{{Members java.lang.Class}}

## 版本兼容性

{{Compat java.lang.Class}}

{{MemberCompat java.lang.Class}}

## 参见

- [`java.lang`](../index.md) —— 本包全部类型
- [`Object`](../Object/index.md) —— 所有类的共同父类，`getClass()` 定义在这里
- [`ClassLoader`](../ClassLoader/index.md) —— 按名称加载类和资源的入口
