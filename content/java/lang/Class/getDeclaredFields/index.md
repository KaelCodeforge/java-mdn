---
title: getDeclaredFields()
compat: java.lang.Class#getDeclaredFields
---

# getDeclaredFields()

```java
public Field[] getDeclaredFields()
```

## 描述

返回当前 `Class` 所代表的类或接口**自己声明**的全部字段，`Field[]` 里包含 `public`、`protected`、包级（默认）访问和 `private` 字段，但**不包含从父类、父接口继承来的字段**。

它和 `getFields` 的区别只在「访问级别」与「是否继承」两点：无论字段对外是否可见，只要你写在这个类里，`getDeclaredFields` 都能拿到；反过来，父类里再 `public` 的字段，只要本类没有重新声明，就不会出现在结果里。返回的数组顺序不保证：元素既没有排序，也不保证任何特定次序，展示或断言前应先按名字排序。数组里的 `Field` 对象只是反射视图，要读取 `private` 字段的值还需要先 `setAccessible(true)`。

## 返回值

- 返回 `Field[]`：每个元素代表一个本类声明的字段，四种访问级别全部包含。
- 本类（或接口）没有声明任何字段时返回长度为 0 的数组；数组类型、基本类型和 `void` 也返回长度为 0 的数组，不会返回 `null`。
- 每次调用都返回一个新的数组。

## 异常

| 情况 | 抛出的异常 |
|---|---|
| 存在安全管理器，且调用方类加载器与该类的类加载器不同、调用 `checkPermission` 时被拒绝 `RuntimePermission("accessDeclaredMembers")` | `SecurityException` |
| 存在安全管理器，且调用方类加载器不是该类加载器或其祖先、`checkPackageAccess` 拒绝访问该类所在的包 | `SecurityException` |

## 示例

**拿到本类声明的全部字段**

<!-- doctest java/lang/Class/ClassFieldReflection.java#getDeclaredFields-all -->
```java
Field[] declared = Child.class.getDeclaredFields();
String[] names = new String[declared.length];
for (int i = 0; i < declared.length; i++) {
    names[i] = declared[i].getName();
}
Arrays.sort(names);
System.out.println("Child 自己声明的字段（public/protected/包级/private 全含）：" + Arrays.toString(names));
// => Child 自己声明的字段（public/protected/包级/private 全含）：[CONSTANT, flag, label, ratio, secret]
System.out.println("共 " + declared.length + " 个，不包含从 Base 继承的 basePublic 等字段");
// => 共 5 个，不包含从 Base 继承的 basePublic 等字段
```
<!-- /doctest -->

结果里 `CONSTANT`、`ratio`、`label`、`flag`、`secret` 都在，覆盖了 `public`、`protected`、包级和 `private`，而没有 `Base` 的 `basePublic` 等继承字段。

**没有声明字段时的边界**

<!-- doctest java/lang/Class/ClassFieldReflection.java#getDeclaredFields-empty -->
```java
System.out.println("只继承、自己不声明字段的类：" + ChildNoFields.class.getDeclaredFields().length + " 个");
// => 只继承、自己不声明字段的类：0 个
System.out.println("没有字段的接口：" + Runnable.class.getDeclaredFields().length + " 个");
// => 没有字段的接口：0 个
System.out.println("数组类型：" + int[].class.getDeclaredFields().length + " 个");
// => 数组类型：0 个
System.out.println("基本类型：" + int.class.getDeclaredFields().length + " 个");
// => 基本类型：0 个
```
<!-- /doctest -->

只继承、自己不声明字段的类返回 0 个；没有字段的接口、数组类型和基本类型同样返回空数组。

## 版本兼容性

{{Compat java.lang.Class#getDeclaredFields}}

## 参见

- {{Jref java.lang.Class#getDeclaredField}} —— 按名字取本类声明的某一个字段
- {{Jref java.lang.Class#getFields}} —— 只要 `public` 的，但包含继承来的字段
- {{Jref java.lang.Class#getField}} —— 按名字取 `public` 字段，包含继承与接口常量
- [`Class`](../index.md) —— 这个类型的全部成员
