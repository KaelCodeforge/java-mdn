---
title: getGenericSuperclass()
compat: java.lang.Class#getGenericSuperclass
generated: true
---

# getGenericSuperclass()

`Class` 的 `getGenericSuperclass` 是实例方法，不接收参数，返回 `Type`。

```java
public Type getGenericSuperclass()
```

> 规范原文：Returns the Type representing the direct superclass of the entity (class, interface, primitive type or void) represented by this Class. If the superclass is a parameterized type, the Type object returned must accurately reflect the actual type parameters used in the source code. The parameterized type representing the superclass is created if it had not been created before. See the declaration of…

## 返回值

the superclass of the class represented by this object

## 异常

| 情况 | 抛出的异常 |
|---|---|
| if the generic class signature does not conform to the format specifie… | `java.lang.reflect.GenericSignatureFormatError` |
| if the generic superclass refers to a non-existent type declaration | `TypeNotPresentException` |
| if the generic superclass refers to a parameterized type that cannot b… | `java.lang.reflect.MalformedParameterizedTypeException` |

## 示例

<!-- 示例待补 -->

这个成员还没有手写示例；签名、参数与规范原文已经能查清事实，示例等写它的时候补。

## 版本兼容性

{{Compat java.lang.Class#getGenericSuperclass}}

## 参见

- {{Jref java.lang.Class#asSubclass}} —— 同类的方法，放在一起看更清楚
- {{Jref java.lang.Class#cast}} —— 同类的方法，放在一起看更清楚
- [`Class`](../index.md) —— 这个类型的全部成员