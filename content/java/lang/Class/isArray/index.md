---
title: isArray()
compat: java.lang.Class#isArray
---

# isArray()

```java
public boolean isArray()
```

## 描述

`Class` 的 `isArray` 判断当前对象是否代表**数组类型**。任意维度、任意组件类型的数组都返回 `true`；数组类型对象的 `getName()` 以 `[` 开头。

## 返回值

返回 `boolean`：代表数组类时返回 `true`，否则返回 `false`。基本类型（如 `int.class`）和普通引用类型都返回 `false`，`int[].class`、`String[][].class` 返回 `true`。

## 示例

<!-- doctest java/lang/Class/ClassMembers011.java#isArray-basic -->
```java
System.out.println("String[].class.isArray() -> " + String[].class.isArray());
// => String[].class.isArray() -> true
System.out.println("int[][].class.isArray() -> " + int[][].class.isArray());
// => int[][].class.isArray() -> true
System.out.println("String.class.isArray() -> " + String.class.isArray());
// => String.class.isArray() -> false
System.out.println("int.class.isArray() -> " + int.class.isArray());
// => int.class.isArray() -> false
```
<!-- /doctest -->

要拿到数组的组件类型，见 `getComponentType()`；`getSuperclass()` 对数组返回 `Object.class`。

## 版本兼容性

{{Compat java.lang.Class#isArray}}

## 参见

- {{Jref java.lang.Class#getComponentType}}：数组的组件类型
- {{Jref java.lang.Class#isPrimitive}}：基本类型
- [`Class`](../index.md)
