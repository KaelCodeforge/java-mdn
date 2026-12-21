---
title: getClassLoader()
compat: java.lang.Class#getClassLoader
---

# getClassLoader()

```java
public ClassLoader getClassLoader()
```

## 描述

`Class` 的 **`getClassLoader()`** 方法返回加载该类或接口的类加载器。某些实现用 `null` 表示启动类加载器，因此由启动类加载器加载的类在这些实现上会返回 `null`。

如果存在安全管理器，且调用方类加载器非 `null`，又与被查询类的类加载器不同、也不是它的祖先，那么本方法会以 `RuntimePermission("getClassLoader")` 调用安全管理器的 `checkPermission`。

如果当前 `Class` 对象表示基本类型或 `void`，返回 `null`。

## 返回值

返回加载当前 `Class` 所代表类或接口的 `ClassLoader`；对于由启动类加载器加载的类、基本类型和 `void`，返回 `null`。

## 异常

| 情况 | 抛出的异常 |
|---|---|
| 存在安全管理器，且其 `checkPermission` 方法拒绝对该类类加载器的访问 | `SecurityException` |

## 示例

**应用类与启动类加载器**

<!-- doctest java/lang/Class/ClassJob009Types.java#getClassLoader-basic -->
```java
ClassLoader appLoader = ClassJob009Types.class.getClassLoader();
System.out.println("应用类有非 null 的类加载器 -> " + (appLoader != null));
// => 应用类有非 null 的类加载器 -> true
System.out.println("String 由启动类加载器加载 -> " + (String.class.getClassLoader() == null));
// => String 由启动类加载器加载 -> true
System.out.println("String[] 的类加载器同样为 null -> " + (String[].class.getClassLoader() == null));
// => String[] 的类加载器同样为 null -> true
```
<!-- /doctest -->

**基本类型与 void**

<!-- doctest java/lang/Class/ClassJob009Types.java#getClassLoader-primitive -->
```java
System.out.println("int.class.getClassLoader() -> " + int.class.getClassLoader());
// => int.class.getClassLoader() -> null
System.out.println("void.class.getClassLoader() -> " + void.class.getClassLoader());
// => void.class.getClassLoader() -> null
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.lang.Class#getClassLoader}}

## 参见

- {{Jref java.lang.Class#forName-String}} —— 按名称加载类
- {{Jref java.lang.Class#desiredAssertionStatus}} —— 类加载器默认断言状态参与断言判定
- {{Jref java.lang.Class#getClasses}} —— 类加载器差异也影响安全权限检查
- [`Class`](../index.md) —— 这个类型的全部成员
