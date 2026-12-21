---
title: getInterfaces()
compat: java.lang.Class#getInterfaces
---

# getInterfaces()

```java
public Class<?>[] getInterfaces()
```

## 描述

返回这个类或接口直接实现或继承的接口数组。

规则按 `Class` 代表的类型区分：

- **类**：返回该类 `implements` 子句中列出的全部接口。数组里接口的顺序与 `implements` 子句中的名字顺序一致。例如 `class Shimmer implements FloorWax, DessertTopping` 的实例 `s`，`s.getClass().getInterfaces()[0]` 是 `FloorWax`，`[1]` 是 `DessertTopping`。
- **接口**：返回该接口 `extends` 子句中直接列出的所有接口，顺序与 `extends` 子句一致。
- **没有实现或继承任何接口的类或接口**：返回长度为 0 的数组。
- **基本类型和 `void`**：返回长度为 0 的数组。
- **数组类型**：固定返回 `Cloneable` 和 `java.io.Serializable`，且顺序就是如此。

注意它只给出**直接**实现或继承的接口，不展开间接父接口；接口的泛型参数也被擦除，需要泛型信息时用 `getGenericInterfaces`。

## 返回值

返回 `Class<?>[]`，表示该类直接实现的接口或该接口直接继承的接口；顺序与声明子句一致；没有接口、基本类型返回长度 0 的数组（不是 `null`）；数组类型固定返回 `Cloneable` 与 `java.io.Serializable`。

## 示例

**类实现的接口及顺序**

<!-- doctest java/lang/Class/ClassTypeIntrospection.java#getInterfaces-class -->
```java
Class<?>[] shimmer = Shimmer.class.getInterfaces();
System.out.println("按 implements 子句的顺序返回：" + shimmer[0].getSimpleName() + ", " + shimmer[1].getSimpleName());
// => 按 implements 子句的顺序返回：FloorWax, DessertTopping
Class<?>[] swirl = Swirl.class.getInterfaces();
System.out.println("换个声明顺序结果跟着换：" + swirl[0].getSimpleName() + ", " + swirl[1].getSimpleName());
// => 换个声明顺序结果跟着换：DessertTopping, FloorWax
```
<!-- /doctest -->

`Shimmer` 按 `implements FloorWax, DessertTopping` 返回 `FloorWax, DessertTopping`；把声明顺序换成 `DessertTopping, FloorWax`，返回数组的顺序也随之交换。

**接口的父接口、空接口与数组类型**

<!-- doctest java/lang/Class/ClassTypeIntrospection.java#getInterfaces-interface-array -->
```java
Class<?>[] combo = SweetCombo.class.getInterfaces();
System.out.println("接口的 extends 列表：" + combo[0].getSimpleName() + ", " + combo[1].getSimpleName());
// => 接口的 extends 列表：Comparable, Runnable
System.out.println("没有父接口的接口：" + Marker.class.getInterfaces().length + " 个");
// => 没有父接口的接口：0 个
System.out.println("没有实现接口的类：" + Object.class.getInterfaces().length + " 个");
// => 没有实现接口的类：0 个
System.out.println("基本类型：" + int.class.getInterfaces().length + " 个");
// => 基本类型：0 个
Class<?>[] arrayInterfaces = String[].class.getInterfaces();
System.out.println("数组类型固定返回：" + arrayInterfaces[0].getSimpleName() + ", " + arrayInterfaces[1].getSimpleName());
// => 数组类型固定返回：Cloneable, Serializable
```
<!-- /doctest -->

接口返回 `extends` 子句里的接口且顺序一致；没有父接口的接口、没有实现接口的类、基本类型都返回空数组；数组类型固定返回 `Cloneable` 和 `Serializable`。

## 版本兼容性

{{Compat java.lang.Class#getInterfaces}}

## 参见

- {{Jref java.lang.Class#getGenericInterfaces}} —— 带泛型参数的接口列表
- {{Jref java.lang.Class#getSuperclass}} —— 类的直接父类
- {{Jref java.lang.Class#isInterface}} —— 判断当前 `Class` 本身是不是接口
- [`Class`](../index.md) —— 这个类型的全部成员
