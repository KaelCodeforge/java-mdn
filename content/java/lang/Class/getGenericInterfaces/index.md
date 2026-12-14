---
title: getGenericInterfaces()
compat: java.lang.Class#getGenericInterfaces
generated: true
---

# getGenericInterfaces()

`Class` 的 `getGenericInterfaces` 是实例方法，不接收参数，返回 `Type[]`。

```java
public Type[] getGenericInterfaces()
```

> 规范原文：Returns the Types representing the interfaces directly implemented by the class or interface represented by this object. If a superinterface is a parameterized type, the Type object returned for it must accurately reflect the actual type parameters used in the source code. The parameterized type representing each superinterface is created if it had not been created before. See the declaration of P…

## 返回值

an array of interfaces implemented by this class

## 异常

| 情况 | 抛出的异常 |
|---|---|
| if the generic class signature does not conform to the format specifie… | `java.lang.reflect.GenericSignatureFormatError` |
| if any of the generic superinterfaces refers to a non-existent type de… | `TypeNotPresentException` |
| if any of the generic superinterfaces refer to a parameterized type th… | `java.lang.reflect.MalformedParameterizedTypeException` |

## 示例

<!-- 示例待补 -->

这个成员还没有手写示例；签名、参数与规范原文已经能查清事实，示例等写它的时候补。

## 版本兼容性

{{Compat java.lang.Class#getGenericInterfaces}}

## 参见

- {{Jref java.lang.Class#asSubclass}} —— 同类的方法，放在一起看更清楚
- {{Jref java.lang.Class#cast}} —— 同类的方法，放在一起看更清楚
- [`Class`](../index.md) —— 这个类型的全部成员