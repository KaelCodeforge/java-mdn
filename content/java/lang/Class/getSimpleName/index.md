---
title: getSimpleName()
compat: java.lang.Class#getSimpleName
---

# getSimpleName()

```java
public String getSimpleName()
```

## 描述

`Class` 的 `getSimpleName` 返回底层类在源码中声明的**简单名**（不带包名、不带外部类前缀）。匿名类返回空字符串；数组返回组件类型的简单名后接 `[]`，组件类型是匿名类时结果就是 `[]`。日志、错误消息和反射工具里需要一个可读的短类名时用它。

## 返回值

返回 `String`：源代码里写下的类名。顶层类与具名嵌套类返回自己的名字；局部类返回声明时写的名字；匿名类返回空字符串 `""`；数组返回 `组件类型简单名 + "[]"`（如 `String[]`、`int[][]`），匿名类数组返回 `[]`。该方法不会返回 `null`。

## 示例

**普通类、嵌套类与局部类**

<!-- doctest java/lang/Class/ClassMembers011.java#getSimpleName-basic -->
```java
System.out.println("String.class -> [" + String.class.getSimpleName() + "]");
// => String.class -> [String]
System.out.println("Nested.class -> [" + Nested.class.getSimpleName() + "]");
// => Nested.class -> [Nested]
System.out.println("Local.class  -> [" + new LocalHolder().makeLocal().getClass().getSimpleName() + "]");
// => Local.class  -> [Local]
```
<!-- /doctest -->

**数组与匿名类**

<!-- doctest java/lang/Class/ClassMembers011.java#getSimpleName-array-and-anonymous -->
```java
System.out.println("String[].class -> [" + String[].class.getSimpleName() + "]");
// => String[].class -> [String[]]
System.out.println("int[][].class  -> [" + int[][].class.getSimpleName() + "]");
// => int[][].class  -> [int[][]]
Object anonymous = new Object() {};
System.out.println("匿名类 -> [" + anonymous.getClass().getSimpleName() + "]");
// => 匿名类 -> []
Object arrayOfAnonymous = java.lang.reflect.Array.newInstance(anonymous.getClass(), 1);
System.out.println("匿名类数组 -> [" + arrayOfAnonymous.getClass().getSimpleName() + "]");
// => 匿名类数组 -> [[]]
```
<!-- /doctest -->

数组的简单名是组件类型的简单名加 `[]`；匿名类本身没有名字，所以是空串，匿名类的数组则只留下 `[]`。

## 版本兼容性

{{Compat java.lang.Class#getSimpleName}}

## 参见

- {{Jref java.lang.Class#getName}}：带包名的全限定名
- {{Jref java.lang.Class#getCanonicalName}}：规范名，数组的写法更接近源码
- {{Jref java.lang.Class#isAnonymousClass}}：判断是不是匿名类
- [`Class`](../index.md)
