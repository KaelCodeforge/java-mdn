---
title: TYPE
compat: java.lang.Void#TYPE
---

# TYPE

```java
public static final Class<Void> TYPE
```

## 描述

`Void.TYPE` 是表示 Java 关键字 `void` 的 `Class` 对象，等价于 `void.class`。虽然字段的静态类型写作 `Class<Void>`，它引用的却是基本类型 `void` 的类对象，而不是包装类 `Void` 的类对象。

## 字段值

类型 `Class<Void>`，声明为 `public static final`，不可变。它在类初始化时由 `Class.getPrimitiveClass("void")` 得到：

- `Void.TYPE.getName()` 返回 `"void"`，`isPrimitive()` 为 `true`；
- `Void.TYPE == void.class` 为 `true`；
- `Void.TYPE == Void.class` 为 `false`：`Void.class` 代表 `java.lang.Void` 这个类，`getName()` 返回 `"java.lang.Void"`；
- 反射中无返回值方法的 `Method.getReturnType()` 返回的就是 `Void.TYPE`，而不是 `Void.class`；
- 泛型擦除后字段的静态类型是 `Class<Void>`，所以可以把它直接赋给 `Class<Void>` 变量，用来做类型占位。

## 示例

**基本类型 `void` 的类对象**

<!-- doctest java/lang/Void/VoidTypeJob106.java#TYPE-primitive -->
```java
System.out.println("Void.TYPE.getName() -> " + Void.TYPE.getName());
// => Void.TYPE.getName() -> void
System.out.println("Void.TYPE.isPrimitive() -> " + Void.TYPE.isPrimitive());
// => Void.TYPE.isPrimitive() -> true
System.out.println("Void.TYPE == void.class -> " + (Void.TYPE == void.class));
// => Void.TYPE == void.class -> true
System.out.println("Void.TYPE == Void.class -> " + (Void.TYPE == Void.class));
// => Void.TYPE == Void.class -> false
```
<!-- /doctest -->

**赋给 `Class<Void>` 变量**

<!-- doctest java/lang/Void/VoidTypeJob106.java#TYPE-generic-type -->
```java
Class<Void> type = Void.TYPE;
System.out.println("赋值给 Class<Void> 后仍是 void.class -> " + (type == void.class));
// => 赋值给 Class<Void> 后仍是 void.class -> true
System.out.println("Class<Void> 的运行时类型 -> " + type.getClass().getName());
// => Class<Void> 的运行时类型 -> java.lang.Class
```
<!-- /doctest -->

**反射：无返回值方法的返回类型**

<!-- doctest java/lang/Void/VoidTypeJob106.java#TYPE-reflection -->
```java
System.out.println("Runnable.run 返回类型 -> "
        + Runnable.class.getMethod("run").getReturnType());
// => Runnable.run 返回类型 -> void
System.out.println("Runnable.run 返回类型 == Void.TYPE -> "
        + (Runnable.class.getMethod("run").getReturnType() == Void.TYPE));
// => Runnable.run 返回类型 == Void.TYPE -> true
System.out.println("Runnable.run 返回类型 == Void.class -> "
        + (Runnable.class.getMethod("run").getReturnType() == Void.class));
// => Runnable.run 返回类型 == Void.class -> false
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.lang.Void#TYPE}}

## 参见

- [`Void`](../index.md) —— 这个类型的全部成员
- {{Jref java.lang.Class#isPrimitive}} —— 判断 `Class` 是否表示基本类型
- {{Jref java.lang.Class#getName}} —— 读取类名
