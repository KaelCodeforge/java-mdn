---
title: isMemberClass()
compat: java.lang.Class#isMemberClass
---

# isMemberClass()

```java
public boolean isMemberClass()
```

## 描述

`Class` 的 `isMemberClass` 判断底层类是不是**成员类**，也就是直接声明在另一个类或接口内部、有名字的类（包括 `static` 嵌套类和内部类）。局部类和匿名类不是成员类。

## 返回值

返回 `boolean`：底层类是成员类时返回 `true`，否则返回 `false`。顶层类、局部类、匿名类和数组类都返回 `false`。

## 示例

<!-- doctest java/lang/Class/ClassMembers011.java#isMemberClass-basic -->
```java
System.out.println("Nested: " + Nested.class.isMemberClass());
// => Nested: true
System.out.println("局部类: " + local.getClass().isMemberClass());
// => 局部类: false
System.out.println("匿名类: " + anonymous.getClass().isMemberClass());
// => 匿名类: false
System.out.println("顶层类 ClassMembers011: " + ClassMembers011.class.isMemberClass());
// => 顶层类 ClassMembers011: false
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.lang.Class#isMemberClass}}

## 参见

- {{Jref java.lang.Class#isLocalClass}}：局部类
- {{Jref java.lang.Class#isAnonymousClass}}：匿名类
- {{Jref java.lang.Class#getDeclaringClass}}：成员类所属的外层类
- [`Class`](../index.md)
