---
title: TYPE
compat: java.lang.Double#TYPE
---

# TYPE

```java
public static final Class<Double> TYPE
```

## 描述

`Double.TYPE` 是表示基本类型 `double` 的 **`Class` 对象**。

它的值就是 `double.class`；`Double.TYPE == double.class` 为 `true`，而 `Double.TYPE == Double.class` 为 `false`（后者表示的是包装类 `Double` 本身）。解析基本类型字段、通过反射方法签名匹配 `double` 参数时要用 `TYPE` 而不是 `Double.class`。`TYPE.getName()` 是 `"double"`，`TYPE.isPrimitive()` 是 `true`。

## 字段值

类型 `Class<Double>`，`static final`，值为基本类型 `double` 对应的 `Class` 对象（等于 `double.class`）。

## 示例

<!-- doctest java/lang/Double/DoubleJob31.java#field-type -->
```java
System.out.println("Double.TYPE == double.class: " + (Double.TYPE == double.class));
// => Double.TYPE == double.class: true
System.out.println("Double.TYPE.getName(): " + Double.TYPE.getName());
// => Double.TYPE.getName(): double
System.out.println("Double.TYPE.isPrimitive(): " + Double.TYPE.isPrimitive());
// => Double.TYPE.isPrimitive(): true
System.out.println("Double.class == Double.TYPE: " + (Double.class == Double.TYPE));
// => Double.class == Double.TYPE: false
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.lang.Double#TYPE}}

## 参见

- {{Jref java.lang.Double#valueOf-double}}：把基本类型装箱成 `Double`
- {{Jref java.lang.Double#doubleValue}}：从 `Double` 取回基本类型
- [`Double`](../index.md) —— 这个类型的全部成员
