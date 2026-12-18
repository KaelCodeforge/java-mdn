---
title: FALSE
compat: java.lang.Boolean#FALSE
---

# FALSE

```java
public static final Boolean FALSE
```

## 描述

`Boolean.FALSE` 是表示基本值 `false` 的那个 `Boolean` 对象：静态工厂 `valueOf(false)` 和 `valueOf` 解析失败的字符串都会返回这个共享实例。

## 字段值

类型 `Boolean`，声明为 `public static final`，不可变。它是共享的单例常量：

- `Boolean.valueOf(false) == Boolean.FALSE` 为 `true`，不需要每次创建新对象；
- `new Boolean(false)` 与 `Boolean.FALSE` 值相等（`equals` 为 `true`），但不是同一个对象。

## 示例

<!-- doctest java/lang/Boolean/BooleanJob060.java#FALSE-value -->
```java
System.out.println("FALSE.booleanValue() -> " + Boolean.FALSE.booleanValue());
// => FALSE.booleanValue() -> false
System.out.println("FALSE.toString()     -> " + Boolean.FALSE.toString());
// => FALSE.toString()     -> false
System.out.println("FALSE == valueOf(false) -> " + (Boolean.FALSE == Boolean.valueOf(false)));
// => FALSE == valueOf(false) -> true
System.out.println("FALSE.equals(new Boolean(false)) -> " + Boolean.FALSE.equals(new Boolean(false)));
// => FALSE.equals(new Boolean(false)) -> true
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.lang.Boolean#FALSE}}

## 参见

- {{Jref java.lang.Boolean#TRUE}}：对应的 `true` 常量
- {{Jref java.lang.Boolean#valueOf}}：返回共享常量的静态工厂
- [`Boolean`](../index.md)：这个类型的全部成员
