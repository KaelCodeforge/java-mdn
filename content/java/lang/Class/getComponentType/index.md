---
title: getComponentType()
compat: java.lang.Class#getComponentType
---

# getComponentType()

```java
public Class<?> getComponentType()
```

## 描述

`Class` 的 **`getComponentType()`** 方法返回表示数组组件类型的 `Class` 对象；如果当前 `Class` 不表示数组类，则返回 `null`。

组件类型是数组去掉一维后的元素类型：`int[]` 的组件类型是 `int`，`String[][]` 的组件类型是 `String[]`。要判断当前 `Class` 是不是数组类型，见 {{Jref java.lang.Class#isArray}}。

## 返回值

返回 `Class<?>`：当前类是数组类时返回其组件类型的 `Class` 对象；不是数组类时返回 `null`。

## 示例

<!-- doctest java/lang/Class/ClassJob009Types.java#getComponentType-basic -->
```java
System.out.println("int[].class 的组件类型 -> " + int[].class.getComponentType().getName());
// => int[].class 的组件类型 -> int
System.out.println("String[][].class 的组件类型 -> "
        + String[][].class.getComponentType().getName());
// => String[][].class 的组件类型 -> [Ljava.lang.String;
System.out.println("组件类型就是 String[].class -> "
        + (String[][].class.getComponentType() == String[].class));
// => 组件类型就是 String[].class -> true
System.out.println("String.class 的组件类型 -> " + String.class.getComponentType());
// => String.class 的组件类型 -> null
System.out.println("int.class 的组件类型 -> " + int.class.getComponentType());
// => int.class 的组件类型 -> null
List<String> list = new ArrayList<String>();
System.out.println("列表实例的类没有组件类型 -> " + list.getClass().getComponentType());
// => 列表实例的类没有组件类型 -> null
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.lang.Class#getComponentType}}

## 参见

- {{Jref java.lang.Class#isArray}} —— 判断是否为数组类
- {{Jref java.lang.Class#getCanonicalName}} —— 数组类带 `[]` 的规范名称
- [`Class`](../index.md) —— 这个类型的全部成员
