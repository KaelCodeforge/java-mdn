---
title: getAnnotatedSuperclass()
compat: java.lang.Class#getAnnotatedSuperclass
generated: true
---

# getAnnotatedSuperclass()

`Class` 的 `getAnnotatedSuperclass` 是实例方法，不接收参数，返回 `AnnotatedType`。

```java
public AnnotatedType getAnnotatedSuperclass()
```

> 规范原文：Returns an AnnotatedType object that represents the use of a type to specify the superclass of the entity represented by this Class object. (The use of type Foo to specify the superclass in '... extends Foo' is distinct from the declaration of type Foo.) If this Class object represents a type whose declaration does not explicitly indicate an annotated superclass, then the return value is an Annota…

## 返回值

an object representing the superclass

## 示例

<!-- 示例待补 -->

这个成员还没有手写示例；签名、参数与规范原文已经能查清事实，示例等写它的时候补。

## 版本兼容性

{{Compat java.lang.Class#getAnnotatedSuperclass}}

## 参见

- {{Jref java.lang.Class#asSubclass}} —— 同类的方法，放在一起看更清楚
- {{Jref java.lang.Class#cast}} —— 同类的方法，放在一起看更清楚
- [`Class`](../index.md) —— 这个类型的全部成员