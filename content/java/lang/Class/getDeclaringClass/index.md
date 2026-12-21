---
title: getDeclaringClass()
compat: java.lang.Class#getDeclaringClass
---

# getDeclaringClass()

```java
public Class<?> getDeclaringClass()
```

## 描述

如果这个 `Class` 代表的类或接口是另一个类的**成员**（写在另一个类的类体里，即成员类型），返回声明它的那个外围类的 `Class` 对象；否则返回 `null`。

注意「成员」这个词的范围很窄：只有直接写在另一个类体里的嵌套类/接口才叫成员类型。方法里的局部类、匿名类都不是成员，顶层类、数组类、基本类型和 `void` 也不是，对它们调用一律得到 `null`。

## 返回值

返回声明该成员类型的外围类的 `Class` 对象；本类型不是任何类的成员时返回 `null`，包括：

- 顶层类或顶层接口；
- 方法体或代码块里的局部类、匿名类；
- 数组类型、基本类型、`void`。

## 异常

| 情况 | 抛出的异常 |
|---|---|
| 存在安全管理器，且调用方类加载器不是声明类类加载器或其祖先、`checkPackageAccess` 拒绝访问声明类所在的包 | `SecurityException` |

## 示例

**成员类、局部类与顶层类的对比**

<!-- doctest java/lang/Class/ClassTypeIntrospection.java#getDeclaringClass-member -->
```java
new ClassTypeIntrospection().enclosingHolder();
System.out.println("PublicNested 声明在：" + PublicNested.class.getDeclaringClass().getSimpleName());
// => PublicNested 声明在：ClassTypeIntrospection
System.out.println("Inner 声明在：" + Inner.class.getDeclaringClass().getSimpleName());
// => Inner 声明在：ClassTypeIntrospection
System.out.println("顶层类返回 null：" + ClassTypeIntrospection.class.getDeclaringClass());
// => 顶层类返回 null：null
System.out.println("方法里的局部类不是成员，返回 null：" + localInMethod.getDeclaringClass());
// => 方法里的局部类不是成员，返回 null：null
System.out.println("匿名类不是成员，返回 null：" + anonymousInMethod.getDeclaringClass());
// => 匿名类不是成员，返回 null：null
System.out.println("数组类型返回 null：" + int[].class.getDeclaringClass());
// => 数组类型返回 null：null
System.out.println("基本类型返回 null：" + int.class.getDeclaringClass());
// => 基本类型返回 null：null
System.out.println("void 返回 null：" + void.class.getDeclaringClass());
// => void 返回 null：null
```
<!-- /doctest -->

`PublicNested` 和 `Inner` 都直接声明在外围类体中，得到外围类；方法里的局部类与匿名类虽然也有外围类，但不是成员，返回 `null`；顶层类、数组类型、基本类型与 `void` 也都返回 `null`。局部类的外围类要看 `getEnclosingClass`。

## 版本兼容性

{{Compat java.lang.Class#getDeclaringClass}}

## 参见

- {{Jref java.lang.Class#getEnclosingClass}} —— 局部类、匿名类也能拿到的立即外围类
- {{Jref java.lang.Class#isMemberClass}} —— 判断是不是成员类型
- {{Jref java.lang.Class#getDeclaredClasses}} —— 列出本类声明的所有成员类型
- [`Class`](../index.md) —— 这个类型的全部成员
