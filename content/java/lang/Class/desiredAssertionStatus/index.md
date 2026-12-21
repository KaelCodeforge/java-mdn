---
title: desiredAssertionStatus()
compat: java.lang.Class#desiredAssertionStatus
---

# desiredAssertionStatus()

```java
public boolean desiredAssertionStatus()
```

## 描述

`Class` 的 **`desiredAssertionStatus()`** 方法返回一个 `boolean`：如果这个类在调用时刻被初始化，将会分配给它的断言状态。

状态按优先级确定：

1. 如果该类本身设置过断言状态，返回最近一次的设置；
2. 否则，如果存在适用于该类的包默认断言状态，返回最具体的相关包默认断言状态中最近一次的设置；
3. 否则，如果该类不是系统类（即它拥有类加载器），返回其类加载器的默认断言状态；
4. 否则，返回系统类默认断言状态。

文档特别说明：很少有程序员需要这个方法，它是为 JRE 自身提供的（它允许类在初始化时确定是否应启用断言）。注意这个方法**不保证**返回该类当初（或将来）初始化时实际关联的断言状态。

## 返回值

返回 `boolean`，表示该类的期望断言状态。

## 示例

<!-- doctest java/lang/Class/ClassJob009Types.java#desiredAssertionStatus-basic -->
```java
System.out.println("本类的断言状态 -> " + ClassJob009Types.class.desiredAssertionStatus());
// => 本类的断言状态 -> false
System.out.println("String 的断言状态 -> " + String.class.desiredAssertionStatus());
// => String 的断言状态 -> false
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.lang.Class#desiredAssertionStatus}}

## 参见

- {{Jref java.lang.Class#getClassLoader}} —— 类加载器的默认断言状态参与判定
- {{Jref java.lang.Class#forName-String}} —— 加载并可能初始化类
- [`Class`](../index.md) —— 这个类型的全部成员
