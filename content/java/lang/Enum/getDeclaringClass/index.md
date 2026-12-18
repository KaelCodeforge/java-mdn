---
title: getDeclaringClass()
compat: java.lang.Enum#getDeclaringClass
generated: true
---

# getDeclaringClass()

`Enum` 的 `getDeclaringClass` 是实例方法，不接收参数，返回 `Class<E>`。

```java
public final Class<E> getDeclaringClass()
```

> 规范原文：Returns the Class object corresponding to this enum constant's enum type. Two enum constants e1 and e2 are of the same enum type if and only if e1.getDeclaringClass() == e2.getDeclaringClass(). (The value returned by this method may differ from the one returned by the Object#getClass method for enum constants with constant-specific class bodies.)

## 返回值

the Class object corresponding to this enum constant's enum type

## 示例

<!-- 示例待补 -->

这个成员还没有手写示例；签名、参数与规范原文已经能查清事实，示例等写它的时候补。

## 版本兼容性

{{Compat java.lang.Enum#getDeclaringClass}}

## 参见

- {{Jref java.lang.Enum#clone}} —— 同类的方法，放在一起看更清楚
- {{Jref java.lang.Enum#compareTo}} —— 同类的方法，放在一起看更清楚
- [`Enum`](../index.md) —— 这个类型的全部成员