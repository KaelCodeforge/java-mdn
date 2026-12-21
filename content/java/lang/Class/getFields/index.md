---
title: getFields()
compat: java.lang.Class#getFields
---

# getFields()

```java
public Field[] getFields()
```

## 描述

返回当前 `Class` 所代表类或接口**所有可访问的 `public` 字段**，包括本类声明的、从父类继承的，以及接口（和父接口）里隐含的 `public static final` 常量。

只找 `public` 字段，`private`、`protected` 和包级字段一律不返回；但继承链上的 `public` 字段会被带出来。返回的数组顺序不保证：元素没有排序，也不保证任何特定次序。

## 返回值

- 返回 `Field[]`，元素都是可访问的 `public` 字段。
- 表示的类没有可访问的 `public` 字段时返回长度为 0 的数组。
- 表示类时，返回本类及其所有父类的 `public` 字段；表示接口时，返回该接口及其所有父接口的字段。
- 数组类型、基本类型和 `void` 返回长度为 0 的数组，不会返回 `null`。

## 异常

| 情况 | 抛出的异常 |
|---|---|
| 存在安全管理器，且调用方类加载器不是该类加载器或其祖先、`checkPackageAccess` 拒绝访问该类所在的包 | `SecurityException` |

## 示例

**收集 public 字段（含父类与接口常量）**

<!-- doctest java/lang/Class/ClassFieldReflection.java#getFields-public -->
```java
Field[] pub = Child.class.getFields();
String[] pubNames = new String[pub.length];
for (int i = 0; i < pub.length; i++) {
    pubNames[i] = pub[i].getDeclaringClass().getSimpleName() + "." + pub[i].getName();
}
Arrays.sort(pubNames);
System.out.println("Child 可访问的 public 字段（含继承的与接口常量）：" + Arrays.toString(pubNames));
// => Child 可访问的 public 字段（含继承的与接口常量）：[Base.basePublic, Child.CONSTANT, Child.ratio, Config.MAX]
```
<!-- /doctest -->

`Base.basePublic` 来自父类，`Config.MAX` 来自接口，`Child.CONSTANT` 与 `Child.ratio` 声明在子类自身，`protected` 的 `label`、包级的 `flag` 与 `private` 的 `secret` 则不在结果里。

**边界情况**

<!-- doctest java/lang/Class/ClassFieldReflection.java#getFields-edge -->
```java
Field[] inherited = ChildNoFields.class.getFields();
String[] inheritedNames = new String[inherited.length];
for (int i = 0; i < inherited.length; i++) {
    inheritedNames[i] = inherited[i].getDeclaringClass().getSimpleName() + "." + inherited[i].getName();
}
Arrays.sort(inheritedNames);
System.out.println("自己没声明字段，只拿到父类与接口的 public 字段：" + Arrays.toString(inheritedNames));
// => 自己没声明字段，只拿到父类与接口的 public 字段：[Base.basePublic, Config.MAX]
System.out.println("数组类型：" + int[].class.getFields().length + " 个");
// => 数组类型：0 个
System.out.println("基本类型：" + int.class.getFields().length + " 个");
// => 基本类型：0 个
```
<!-- /doctest -->

子类自己一个字段都不声明时，依然能拿到父类和接口的 `public` 字段；数组类型和基本类型没有字段，返回空数组。

## 版本兼容性

{{Compat java.lang.Class#getFields}}

## 参见

- {{Jref java.lang.Class#getField}} —— 按名字取单个 `public` 字段
- {{Jref java.lang.Class#getDeclaredFields}} —— 本类声明的全部字段，含非 `public`
- {{Jref java.lang.Class#getDeclaredField}} —— 按名字取本类声明的字段，含非 `public`
- [`Class`](../index.md) —— 这个类型的全部成员
