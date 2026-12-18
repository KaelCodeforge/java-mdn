---
title: isSynthetic()
compat: java.lang.Class#isSynthetic
---

# isSynthetic()

```java
public boolean isSynthetic()
```

## 描述

`Class` 的 `isSynthetic` 判断这个类是否是**合成类**，也就是源码里没有直接写出、由编译器为了语言实现需要生成的类（例如某些编译器生成的辅助类）。普通源码声明的类返回 `false`。

## 返回值

返回 `boolean`：按语言规范定义为合成类时返回 `true`，否则返回 `false`。顶层类、成员类、局部类、匿名类和数组类在正常编译下都返回 `false`。

## 示例

<!-- doctest java/lang/Class/ClassMembers011.java#isSynthetic-basic -->
```java
System.out.println("String.isSynthetic() -> " + String.class.isSynthetic());
// => String.isSynthetic() -> false
System.out.println("Nested.isSynthetic() -> " + Nested.class.isSynthetic());
// => Nested.isSynthetic() -> false
System.out.println("匿名类.isSynthetic() -> " + anonymous.getClass().isSynthetic());
// => 匿名类.isSynthetic() -> false
System.out.println("String[].isSynthetic() -> " + String[].class.isSynthetic());
// => String[].isSynthetic() -> false
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.lang.Class#isSynthetic}}

## 参见

- {{Jref java.lang.Class#getModifiers}}：修饰符里也包含合成标记
- {{Jref java.lang.Class#isAnonymousClass}}：匿名类
- [`Class`](../index.md)
