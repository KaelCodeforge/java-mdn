---
title: getTypeParameters()
compat: java.lang.Class#getTypeParameters
generated: true
---

# getTypeParameters()

`Class` 的 `getTypeParameters` 是实例方法，不接收参数，返回 `TypeVariable<Class<T>>[]`。

```java
public TypeVariable<Class<T>>[] getTypeParameters()
```

> 规范原文：Returns an array of TypeVariable objects that represent the type variables declared by the generic declaration represented by this GenericDeclaration object, in declaration order. Returns an array of length 0 if the underlying generic declaration declares no type variables

## 返回值

an array of TypeVariable objects that represent the type variables declared by this generic declaration

## 异常

| 情况 | 抛出的异常 |
|---|---|
| if the generic signature of this generic declaration does not conform… | `java.lang.reflect.GenericSignatureFormatError` |

## 示例

<!-- 示例待补 -->

这个成员还没有手写示例；签名、参数与规范原文已经能查清事实，示例等写它的时候补。

## 版本兼容性

{{Compat java.lang.Class#getTypeParameters}}

## 参见

- {{Jref java.lang.Class#asSubclass}} —— 同类的方法，放在一起看更清楚
- {{Jref java.lang.Class#cast}} —— 同类的方法，放在一起看更清楚
- [`Class`](../index.md) —— 这个类型的全部成员