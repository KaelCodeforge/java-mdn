---
title: getClasses()
compat: java.lang.Class#getClasses
---

# getClasses()

```java
public Class<?>[] getClasses()
```

## 描述

`Class` 的 **`getClasses()`** 方法返回一个数组，包含当前 `Class` 对象所代表类的所有 `public` 成员类和接口的 `Class` 对象。

结果包括从父类继承来的 `public` 成员类与接口，以及当前类自己声明的 `public` 成员类与接口；非 `public` 的成员类型和仅通过接口继承来的成员类型不在结果中。如果该类没有 `public` 成员类或接口，或者当前 `Class` 表示基本类型、数组类或 `void`，返回长度为 0 的数组。

返回数组的元素顺序没有保证。

## 返回值

返回 `Class<?>[]`，表示当前类的 `public` 成员类型；没有或者当前类型是基本类型、数组、`void` 时返回长度为 0 的数组。

## 异常

| 情况 | 抛出的异常 |
|---|---|
| 存在安全管理器 `s`，调用方类加载器不是当前类类加载器的同一或祖先，且 `s.checkPackageAccess()` 拒绝访问当前类的包 | `SecurityException` |

## 示例

**public 成员类与继承**

<!-- doctest java/lang/Class/ClassJob009Members.java#getClasses-basic -->
```java
System.out.println("Outer 的 public 成员类 -> " + sortedSimpleNames(Outer.class.getClasses()));
// => Outer 的 public 成员类 -> [PubInterface, PubNested]
System.out.println("OuterSub 继承到的 public 成员类 -> "
        + sortedSimpleNames(OuterSub.class.getClasses()));
// => OuterSub 继承到的 public 成员类 -> [PubInterface, PubNested]
```
<!-- /doctest -->

**没有 public 成员类型的情形**

<!-- doctest java/lang/Class/ClassJob009Members.java#getClasses-empty -->
```java
System.out.println("String.class -> " + String.class.getClasses().length);
// => String.class -> 0
System.out.println("int.class -> " + int.class.getClasses().length);
// => int.class -> 0
System.out.println("String[].class -> " + String[].class.getClasses().length);
// => String[].class -> 0
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.lang.Class#getClasses}}

## 参见

- {{Jref java.lang.Class#getDeclaredClasses}} —— 返回全部访问级别、仅限本类声明的成员类型
- {{Jref java.lang.Class#getSimpleName}} —— 读取成员类型的简单名
- {{Jref java.lang.Class#getModifiers}} —— 读取成员访问修饰符
- [`Class`](../index.md) —— 这个类型的全部成员
