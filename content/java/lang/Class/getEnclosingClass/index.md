---
title: getEnclosingClass()
compat: java.lang.Class#getEnclosingClass
---

# getEnclosingClass()

```java
public Class<?> getEnclosingClass()
```

## 描述

返回该类的**立即外围类**（immediately enclosing class）。顶层类没有外围类，返回 `null`。

它覆盖的范围比 `getDeclaringClass` 宽：成员类、方法或构造器里的局部类、匿名类都有外围类，返回的都是词法上直接包住它的那个类。比如在 `Outer` 的方法里写一个局部类，即使它隔着方法一层，外围类仍然是 `Outer`。如果想知道它嵌在哪个方法或构造器里，分别看 `getEnclosingMethod` 和 `getEnclosingConstructor`。

## 返回值

返回直接外围类的 `Class` 对象。顶层类、基本类型、数组类型等没有外围类的类型返回 `null`。

## 示例

**成员类、局部类与匿名类的外围类**

<!-- doctest java/lang/Class/ClassTypeIntrospection.java#getEnclosingClass -->
```java
new ClassTypeIntrospection().enclosingHolder();
System.out.println("成员类 PublicNested 的外围类：" + PublicNested.class.getEnclosingClass().getSimpleName());
// => 成员类 PublicNested 的外围类：ClassTypeIntrospection
System.out.println("成员类 Inner 的外围类：" + Inner.class.getEnclosingClass().getSimpleName());
// => 成员类 Inner 的外围类：ClassTypeIntrospection
System.out.println("方法里的局部类，外围类仍是它所在的方法的类：" + localInMethod.getEnclosingClass().getSimpleName());
// => 方法里的局部类，外围类仍是它所在的方法的类：ClassTypeIntrospection
System.out.println("方法里的匿名类同理：" + anonymousInMethod.getEnclosingClass().getSimpleName());
// => 方法里的匿名类同理：ClassTypeIntrospection
System.out.println("顶层类没有外围类：" + ClassTypeIntrospection.class.getEnclosingClass());
// => 顶层类没有外围类：null
System.out.println("基本类型没有外围类：" + int.class.getEnclosingClass());
// => 基本类型没有外围类：null
```
<!-- /doctest -->

成员类、方法里的局部类和方法里的匿名类都指向 `ClassTypeIntrospection`；顶层类和基本类型返回 `null`。

## 版本兼容性

{{Compat java.lang.Class#getEnclosingClass}}

## 参见

- {{Jref java.lang.Class#getDeclaringClass}} —— 只看成员类型，返回声明它的外围类
- {{Jref java.lang.Class#getEnclosingMethod}} —— 局部类或匿名类所在的方法
- {{Jref java.lang.Class#getEnclosingConstructor}} —— 局部类或匿名类所在的构造器
- [`Class`](../index.md) —— 这个类型的全部成员
