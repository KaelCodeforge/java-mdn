---
title: getDeclaredClasses()
compat: java.lang.Class#getDeclaredClasses
---

# getDeclaredClasses()

```java
public Class<?>[] getDeclaredClasses()
```

## 描述

`Class` 的 **`getDeclaredClasses()`** 方法返回一个 `Class` 数组，包含反射当前 `Class` 所代表类声明的所有成员类和接口。

结果包含该类的 `public`、`protected`、包级（默认）访问以及 `private` 的成员类和接口，但不包括从父类继承来的成员类型。如果该类没有声明任何作为成员的类或接口，或者当前 `Class` 表示基本类型、数组类或 `void`，返回长度为 0 的数组。返回元素不排序，顺序不确定。

## 返回值

返回 `Class<?>[]`，表示当前类声明的全部成员类型；没有或类型不支持时返回长度为 0 的数组。

## 异常

| 情况 | 抛出的异常 |
|---|---|
| 存在安全管理器 `s`，调用方类加载器与该类的类加载器不同，且以 `RuntimePermission("accessDeclaredMembers")` 调用 `s.checkPermission` 拒绝访问该类内声明的成员类 | `SecurityException` |
| 存在安全管理器 `s`，调用方类加载器不是当前类类加载器的同一或祖先，且 `s.checkPackageAccess()` 拒绝访问当前类的包 | `SecurityException` |

## 示例

<!-- doctest java/lang/Class/ClassJob009Members.java#getDeclaredClasses-basic -->
```java
System.out.println("Outer 声明的全部成员类 -> "
        + sortedSimpleNames(Outer.class.getDeclaredClasses()));
// => Outer 声明的全部成员类 -> [PkgNested, PrivInterface, PrivNested, PubInterface, PubNested]
System.out.println("OuterSub 自己声明的成员类个数 -> "
        + OuterSub.class.getDeclaredClasses().length);
// => OuterSub 自己声明的成员类个数 -> 0
System.out.println("String.class 声明的成员类个数 -> "
        + String.class.getDeclaredClasses().length);
// => String.class 声明的成员类个数 -> 1
System.out.println("int.class 声明的成员类个数 -> " + int.class.getDeclaredClasses().length);
// => int.class 声明的成员类个数 -> 0
System.out.println("String[].class 声明的成员类个数 -> "
        + String[].class.getDeclaredClasses().length);
// => String[].class 声明的成员类个数 -> 0
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.lang.Class#getDeclaredClasses}}

## 参见

- {{Jref java.lang.Class#getClasses}} —— 只返回 public 且包含继承的成员类型
- {{Jref java.lang.Class#getModifiers}} —— 读取声明成员的修饰符
- {{Jref java.lang.Class#getSimpleName}} —— 读取简单名称
- [`Class`](../index.md) —— 这个类型的全部成员
