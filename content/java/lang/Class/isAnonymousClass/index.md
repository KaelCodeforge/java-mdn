---
title: isAnonymousClass()
compat: java.lang.Class#isAnonymousClass
---

# isAnonymousClass()

```java
public boolean isAnonymousClass()
```

## 描述

`Class` 的 `isAnonymousClass` 判断底层类是不是**匿名类**（例如 `new Runnable() { ... }` 或 `new Object() { ... }` 产生的类）。只有匿名类返回 `true`。

## 返回值

返回 `boolean`：底层类是匿名类时返回 `true`，否则返回 `false`。顶层类、具名嵌套类、局部类和数组类都返回 `false`。

## 示例

<!-- doctest java/lang/Class/ClassMembers011.java#isAnonymousClass-basic -->
```java
System.out.println("匿名对象: " + anonymous.getClass().isAnonymousClass());
// => 匿名对象: true
System.out.println("Nested: " + Nested.class.isAnonymousClass());
// => Nested: false
System.out.println("局部类: " + new LocalHolder().makeLocal().getClass().isAnonymousClass());
// => 局部类: false
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.lang.Class#isAnonymousClass}}

## 参见

- {{Jref java.lang.Class#isLocalClass}}：局部类
- {{Jref java.lang.Class#isMemberClass}}：成员类
- {{Jref java.lang.Class#getEnclosingClass}}：匿名类所在的外部类
- [`Class`](../index.md)
