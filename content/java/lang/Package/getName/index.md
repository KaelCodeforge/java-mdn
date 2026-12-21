---
title: getName()
compat: java.lang.Package#getName
---

# getName()

```java
public String getName()
```

## 描述

返回本 `Package` 所代表的包的**全限定名**，例如 `java.lang`。这个名称就是《Java 语言规范》里定义的包名，和 `Class.getPackage()` 拿到的 `Package` 一一对应。

注意：声明在**默认包**（没有 `package` 语句）里的类根本拿不到 `Package` 对象，`getPackage()` 会返回 `null`，所以 `getName()` 也轮不到调用。

## 返回值

返回 `String`，即包的全限定名：以点号分隔各级包名，**结尾没有点号**，也永远不会是 `null`（构造 `Package` 时包名就是必填项）。它只是名字本身，不包含类名。

## 示例

<!-- doctest java/lang/Package/PackageJob052.java#getName-basic -->
```java
Package lang = String.class.getPackage();
System.out.println("java.lang 包的名称: " + lang.getName());
// => java.lang 包的名称: java.lang
System.out.println("目录加载的包名称: " + annotatedPackage().getName());
// => 目录加载的包名称: demo.pkg
System.out.println("默认包的类没有 Package: " + (PackageJob052.class.getPackage() == null));
// => 默认包的类没有 Package: true
```
<!-- /doctest -->

运行时包名是 `java.lang`；从目录加载的包则原样返回它的包名；默认包里的类连 `Package` 都没有。

## 版本兼容性

{{Compat java.lang.Package#getName}}

## 参见

- [`Package`](../index.md) —— 这个类型的全部成员
- {{Jref java.lang.Package#getPackages}} —— 列出当前类加载器已知的全部包
- {{Jref java.lang.Class#getPackage}} —— 从 `Class` 对象拿到它所属的 `Package`
