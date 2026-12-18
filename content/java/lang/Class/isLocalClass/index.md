---
title: isLocalClass()
compat: java.lang.Class#isLocalClass
---

# isLocalClass()

```java
public boolean isLocalClass()
```

## 描述

`Class` 的 `isLocalClass` 判断底层类是不是**局部类**，也就是定义在方法体、构造器或初始化块内部的具名类（不是成员类，也不是匿名类）。

## 返回值

返回 `boolean`：底层类是局部类时返回 `true`，否则返回 `false`。匿名类、成员类、顶层类和数组类都返回 `false`。

## 示例

<!-- doctest java/lang/Class/ClassMembers011.java#isLocalClass-basic -->
```java
Object local = new LocalHolder().makeLocal();
System.out.println("方法内定义的类: " + local.getClass().isLocalClass());
// => 方法内定义的类: true
System.out.println("Nested: " + Nested.class.isLocalClass());
// => Nested: false
System.out.println("匿名类: " + anonymous.getClass().isLocalClass());
// => 匿名类: false
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.lang.Class#isLocalClass}}

## 参见

- {{Jref java.lang.Class#isMemberClass}}：成员类
- {{Jref java.lang.Class#isAnonymousClass}}：匿名类
- {{Jref java.lang.Class#getEnclosingMethod}}：局部类所在的方法
- [`Class`](../index.md)
