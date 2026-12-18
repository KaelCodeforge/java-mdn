---
title: getDeclaredConstructors()
compat: java.lang.Class#getDeclaredConstructors
---

# getDeclaredConstructors()

```java
public Constructor<?>[] getDeclaredConstructors()
```

## 描述

`Class` 的 **`getDeclaredConstructors()`** 方法返回一个数组，包含反射当前 `Class` 所代表类声明的所有构造器的 `Constructor` 对象。

这里包括 `public`、`protected`、包级访问和 `private` 构造器。返回数组的元素不排序，也不按任何特定顺序排列。如果类有默认构造器，它也会包含在返回数组中。如果当前 `Class` 表示接口、基本类型、数组类或 `void`，返回长度为 0 的数组。

## 返回值

返回 `Constructor<?>[]`，表示当前类声明的全部构造器；类型不支持时返回长度为 0 的数组。

## 异常

| 情况 | 抛出的异常 |
|---|---|
| 存在安全管理器 `s`，调用方类加载器与该类的类加载器不同，且以 `RuntimePermission("accessDeclaredMembers")` 调用 `s.checkPermission` 拒绝访问该类声明的构造器 | `SecurityException` |
| 存在安全管理器 `s`，调用方类加载器不是当前类类加载器的同一或祖先，且 `s.checkPackageAccess()` 拒绝访问当前类的包 | `SecurityException` |

## 示例

<!-- doctest java/lang/Class/ClassJob009Constructors.java#getDeclaredConstructors-basic -->
```java
Constructor<?>[] declared = Sample.class.getDeclaredConstructors();
System.out.println("全部声明的构造器个数 -> " + declared.length);
// => 全部声明的构造器个数 -> 4
String[] declaredDescriptions = new String[declared.length];
for (int i = 0; i < declared.length; i++) {
    declaredDescriptions[i] = describe(declared[i]);
}
Arrays.sort(declaredDescriptions);
System.out.println("全部声明的构造器 -> " + Arrays.toString(declaredDescriptions));
// => 全部声明的构造器 -> [private params=1 String, protected params=2 String int, public params=0, public params=1 int]
System.out.println("接口的构造器个数 -> " + Runnable.class.getDeclaredConstructors().length);
// => 接口的构造器个数 -> 0
System.out.println("int.class 的构造器个数 -> " + int.class.getDeclaredConstructors().length);
// => int.class 的构造器个数 -> 0
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.lang.Class#getDeclaredConstructors}}

## 参见

- {{Jref java.lang.Class#getConstructors}} —— 只返回 public 构造器
- {{Jref java.lang.Class#getDeclaredConstructor}} —— 按参数类型获取单个声明的构造器
- {{Jref java.lang.Class#getConstructor}} —— 按参数类型获取单个 public 构造器
- [`Class`](../index.md) —— 这个类型的全部成员
