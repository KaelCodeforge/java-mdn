---
title: TYPE
compat: java.lang.Boolean#TYPE
---

# TYPE

```java
public static final Class<Boolean> TYPE
```

## 描述

`Boolean.TYPE` 是表示基本类型 `boolean` 的 `Class` 对象，等价于 `boolean.class`。它的泛型参数写成 `Class<Boolean>`，是为了让使用包装类做反射或泛型编程的代码能统一处理。

## 字段值

类型 `Class<Boolean>`，声明为 `public static final`，不可变。它由 `Class.getPrimitiveClass("boolean")` 得到：

- `Boolean.TYPE.getName()` 返回 `"boolean"`，`isPrimitive()` 为 `true`；
- `Boolean.TYPE == boolean.class` 为 `true`；
- 不要与 `Boolean.class` 混淆：后者代表包装类 `java.lang.Boolean`，`getName()` 返回 `"java.lang.Boolean"`。

## 示例

<!-- doctest java/lang/Boolean/BooleanJob060.java#TYPE-primitive -->
```java
System.out.println("Boolean.TYPE.getName()       -> " + Boolean.TYPE.getName());
// => Boolean.TYPE.getName()       -> boolean
System.out.println("Boolean.TYPE.isPrimitive()   -> " + Boolean.TYPE.isPrimitive());
// => Boolean.TYPE.isPrimitive()   -> true
System.out.println("Boolean.TYPE == boolean.class -> " + (Boolean.TYPE == boolean.class));
// => Boolean.TYPE == boolean.class -> true
System.out.println("Boolean.class.getName()      -> " + Boolean.class.getName());
// => Boolean.class.getName()      -> java.lang.Boolean
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.lang.Boolean#TYPE}}

## 参见

- {{Jref java.lang.Boolean#valueOf}}: 基本值与 `Boolean` 对象的互转
- {{Jref java.lang.Boolean#booleanValue}}: 从对象取出基本值
- [`Boolean`](../index.md): 这个类型的全部成员
