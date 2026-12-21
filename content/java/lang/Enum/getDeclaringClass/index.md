---
title: getDeclaringClass()
compat: java.lang.Enum#getDeclaringClass
---

# getDeclaringClass()

```java
public final Class<E> getDeclaringClass()
```

## 描述

`Enum` 的 `getDeclaringClass` 返回该枚举常量所属枚举类型的 `Class` 对象；两个枚举常量属于同一枚举类型，当且仅当它们的 `getDeclaringClass()` 返回同一个对象。

枚举常量可以带「常量专属类体」（常量后面跟 `{ ... }` 重写方法），这时编译器会为这个常量生成一个匿名子类，`getClass()` 拿到的是那个匿名子类；而 `getDeclaringClass()` 返回的仍是声明这些常量的枚举类型本身。因此判断两个常量是否同属一个枚举类型应比较 `getDeclaringClass()`，而不是 `getClass()`。

## 返回值

返回 `Class<E>`，即该枚举常量所属枚举类型的 `Class` 对象。对带常量专属类体的常量，返回值可能与 `getClass()` 不同；同一枚举类型的所有常量（无论有没有类体）调用本方法都返回同一个 `Class` 对象。

## 示例

<!-- doctest java/lang/Enum/EnumJob068.java#getDeclaringClass-constant-body -->
```java
System.out.println("无类体的常量 getClass() == getDeclaringClass() -> " + (Color.RED.getClass() == Color.RED.getDeclaringClass()));
// => 无类体的常量 getClass() == getDeclaringClass() -> true
System.out.println("带类体的常量 getDeclaringClass() == Operation.class -> " + (Operation.PLUS.getDeclaringClass() == Operation.class));
// => 带类体的常量 getDeclaringClass() == Operation.class -> true
System.out.println("带类体的常量 getClass() == Operation.class -> " + (Operation.PLUS.getClass() == Operation.class));
// => 带类体的常量 getClass() == Operation.class -> false
System.out.println("同类型两常量 getDeclaringClass() 相同 -> " + (Operation.PLUS.getDeclaringClass() == Operation.MINUS.getDeclaringClass()));
// => 同类型两常量 getDeclaringClass() 相同 -> true
System.out.println("声明类简单名 -> " + Operation.PLUS.getDeclaringClass().getSimpleName());
// => 声明类简单名 -> Operation
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.lang.Enum#getDeclaringClass}}

## 参见

- {{Jref java.lang.Enum#name}} —— 取常量的声明名
- [`Enum`](../index.md) —— 这个类型的全部成员
- [`Class`](../../Class/index.md) —— `Class` 对象本身
