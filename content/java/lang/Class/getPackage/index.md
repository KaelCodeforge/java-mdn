---
title: getPackage()
compat: java.lang.Class#getPackage
---

# getPackage()

```java
public Package getPackage()
```

## 描述

获取这个类所属的 `Package` 对象。

查找使用该类的类加载器：如果类由引导类加载器加载，则在从 `CLASSPATH` 加载的包集合里查找该类所属的包；如果该类的类加载器没有为它创建过 `Package` 对象，则返回 `null`。基本类型、数组类型以及位于默认（无名）包里的类都没有包对象，同样返回 `null`。

`Package` 的版本与规范属性只有在伴随类的清单文件里定义了相应信息、并且类加载器是用清单里的属性创建包实例时才有值；否则这些属性方法返回 `null`。

## 返回值

返回类所属的 `Package` 对象；从归档或代码库拿不到包信息、或该类型没有包（基本类型、数组类型、默认包中的类）时返回 `null`。拿到包后可用 `getName()` 取包名。

## 示例

**常见类的包与没有包的类型**

<!-- doctest java/lang/Class/ClassResourceAccess.java#getPackage -->
```java
Package stringPkg = String.class.getPackage();
System.out.println("String 所在包：" + stringPkg.getName());
// => String 所在包：java.lang
System.out.println("基本类型没有包：" + int.class.getPackage());
// => 基本类型没有包：null
System.out.println("数组类型没有包：" + String[].class.getPackage());
// => 数组类型没有包：null
System.out.println("默认包里的类没有包对象：" + ClassResourceAccess.class.getPackage());
// => 默认包里的类没有包对象：null
```
<!-- /doctest -->

`String` 属于 `java.lang`；基本类型、数组类型和默认包里的类都没有包对象，返回 `null`。

## 版本兼容性

{{Compat java.lang.Class#getPackage}}

## 参见

- {{Jref java.lang.Class#getName}} —— 取类的完整名字，包名也在其中
- {{Jref java.lang.Class#getClassLoader}} —— 查明是哪个类加载器负责查找包
- {{Jref java.lang.Class#getDeclaringClass}} —— 嵌套类型的外围类
- [`Class`](../index.md) —— 这个类型的全部成员
