---
title: TRUE
compat: java.lang.Boolean#TRUE
---

# TRUE

```java
public static final Boolean TRUE
```

## 描述

`Boolean.TRUE` 是表示基本值 `true` 的那个 `Boolean` 对象：静态工厂 `valueOf(true)` 以及能解析为 `true` 的 `valueOf(String)` 都返回这个共享实例。

## 字段值

类型 `Boolean`，声明为 `public static final`，不可变。它是共享的单例常量：

- `Boolean.valueOf(true) == Boolean.TRUE` 为 `true`；
- `new Boolean(true)` 与 `Boolean.TRUE` 值相等（`equals` 为 `true`），但不是同一个对象。

## 示例

<!-- doctest java/lang/Boolean/BooleanJob060.java#TRUE-value -->
```java
System.out.println("TRUE.booleanValue() -> " + Boolean.TRUE.booleanValue());
// => TRUE.booleanValue() -> true
System.out.println("TRUE.toString()     -> " + Boolean.TRUE.toString());
// => TRUE.toString()     -> true
System.out.println("TRUE == valueOf(true) -> " + (Boolean.TRUE == Boolean.valueOf(true)));
// => TRUE == valueOf(true) -> true
System.out.println("TRUE.equals(new Boolean(true)) -> " + Boolean.TRUE.equals(new Boolean(true)));
// => TRUE.equals(new Boolean(true)) -> true
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.lang.Boolean#TRUE}}

## 参见

- {{Jref java.lang.Boolean#FALSE}}：对应的 `false` 常量
- {{Jref java.lang.Boolean#valueOf}}：返回共享常量的静态工厂
- [`Boolean`](../index.md)：这个类型的全部成员
