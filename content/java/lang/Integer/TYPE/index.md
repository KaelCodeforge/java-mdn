---
title: TYPE
compat: java.lang.Integer#TYPE
---

# TYPE

```java
public static final Class<Integer> TYPE
```

## 描述

`int` 这个基本类型自己的 `Class` 对象，即 `int.class`。反射里判断「参数是不是 int」就靠它（`Integer.TYPE == int.class`，而 `Integer.class` 是包装类自己）。

## 示例

<!-- doctest java/lang/Integer/IntegerBasics.java#field-type -->
```java
System.out.println("TYPE 就是 int.class：" + (Integer.TYPE == int.class));
// => TYPE 就是 int.class：true
System.out.println("它的名字：" + Integer.TYPE.getName());
// => 它的名字：int
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.lang.Integer#TYPE}}
