---
title: TYPE
compat: java.lang.Long#TYPE
---

# TYPE

```java
public static final Class<Long> TYPE
```

## 描述

`Long.TYPE` 是基本类型 `long` 自己的 `Class` 对象，等同于 `long.class`。反射里判断「参数是不是基本类型 `long`」时用它；`Long.class` 代表的则是包装类 `Long` 本身，两者不是同一个对象。

## 字段值

类型为 `Class<Long>` 的类常量，值是 `long.class`（基本类型的类对象），`getName()` 为 `"long"`，`isPrimitive()` 为 `true`。

## 示例

<!-- doctest java/lang/Long/LongJob24.java#field-type -->
```java
System.out.println("Long.TYPE == long.class: " + (Long.TYPE == long.class));
// => Long.TYPE == long.class: true
System.out.println("Long.TYPE.getName(): " + Long.TYPE.getName());
// => Long.TYPE.getName(): long
System.out.println("Long.class.getName(): " + Long.class.getName());
// => Long.class.getName(): java.lang.Long
System.out.println("Long.TYPE.isPrimitive(): " + Long.TYPE.isPrimitive());
// => Long.TYPE.isPrimitive(): true
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.lang.Long#TYPE}}

## 参见

- {{Jref java.lang.Long#SIZE}}：位数 `64`
- {{Jref java.lang.Long#BYTES}}：字节数 `8`
- [`Long`](../index.md)：这个类型的全部成员
