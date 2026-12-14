---
title: getAnnotatedInterfaces()
compat: java.lang.Class#getAnnotatedInterfaces
generated: true
---

# getAnnotatedInterfaces()

`Class` 的 `getAnnotatedInterfaces` 是实例方法，不接收参数，返回 `AnnotatedType[]`。

```java
public AnnotatedType[] getAnnotatedInterfaces()
```

> 规范原文：Returns an array of AnnotatedType objects that represent the use of types to specify superinterfaces of the entity represented by this Class object. (The use of type Foo to specify a superinterface in '... implements Foo' is distinct from the declaration of type Foo.) If this Class object represents a class, the return value is an array containing objects representing the uses of interface types t…

## 返回值

an array representing the superinterfaces

## 示例

<!-- 示例待补 -->

这个成员还没有手写示例；签名、参数与规范原文已经能查清事实，示例等写它的时候补。

## 版本兼容性

{{Compat java.lang.Class#getAnnotatedInterfaces}}

## 参见

- {{Jref java.lang.Class#asSubclass}} —— 同类的方法，放在一起看更清楚
- {{Jref java.lang.Class#cast}} —— 同类的方法，放在一起看更清楚
- [`Class`](../index.md) —— 这个类型的全部成员