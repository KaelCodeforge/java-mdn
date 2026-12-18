---
title: TYPE
compat: java.lang.Float#TYPE
---

# TYPE

```java
public static final Class<Float> TYPE
```

## 描述

`Float.TYPE` 是表示基本类型 `float` 的 `Class` 对象，等价于 `float.class`（类型为 `Class<Float>`）。它用于反射、泛型和需要区分布包装类与基本类型的场景，例如 `method.getParameterTypes()[0] == Float.TYPE`。

注意区分两个 `Class` 对象：`Float.TYPE` 是**基本类型** `float` 的类对象，`Float.class` 是**包装类** `Float` 的类对象。两者不相等（`Float.TYPE == Float.class` 为 `false`），名称分别是 `"float"` 和 `"java.lang.Float"`。

## 字段值

类型 `Class<Float>`，`static final`，值为 `float.class`，即 `Class.getPrimitiveClass("float")` 返回的原始类型类对象。

## 示例

<!-- doctest java/lang/Float/FloatJob32.java#field-TYPE -->
```java
System.out.println("Float.TYPE == float.class: " + (Float.TYPE == float.class));
// => Float.TYPE == float.class: true
System.out.println("Float.TYPE.getName(): " + Float.TYPE.getName());
// => Float.TYPE.getName(): float
System.out.println("Float.TYPE == Float.class: " + (Float.TYPE == Float.class));
// => Float.TYPE == Float.class: false
System.out.println("Float.class.getName(): " + Float.class.getName());
// => Float.class.getName(): java.lang.Float
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.lang.Float#TYPE}}

## 参见

- {{Jref java.lang.Float#SIZE}}：`float` 的位数
- {{Jref java.lang.Float#floatValue}}：从包装对象取回原始 `float`
- [`Float`](../index.md) —— 这个类型的全部成员
