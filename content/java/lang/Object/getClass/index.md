---
title: getClass()
compat: java.lang.Object#getClass
---

# getClass()

```java
public final native Class<?> getClass()
```

## 描述

返回对象**运行时**的 `Class` 对象——`Object` 上是 `final` 的，谁也覆写不了，所以拿它判断类型不会被「骗」，而 `instanceof` 会被子类命中。

声明类型是 `Object` 也不影响它返回真实类型；`getClass()` 返回的 `Class` 和类字面量（`String.class`）是同一个实例：

## 返回值

对象运行时类型的 `Class` 对象，永不为 `null`；同一个类的所有实例拿到的是同一个 `Class`。

## 示例

<!-- doctest java/lang/Object/ObjectBasics.java#getclass -->
```java
Object str = "hello";
Object num = Integer.valueOf(42);
System.out.println("String 实例的运行时类型：" + str.getClass().getName());
// => String 实例的运行时类型：java.lang.String
System.out.println("不带包名：" + str.getClass().getSimpleName());
// => 不带包名：String
System.out.println("Integer 实例的运行时类型：" + num.getClass().getName());
// => Integer 实例的运行时类型：java.lang.Integer
System.out.println("getClass() 和类字面量是同一个 Class：" + ("x".getClass() == String.class));
// => getClass() 和类字面量是同一个 Class：true
Method gc = String.class.getMethod("getClass");
System.out.println("getClass() 是 final，覆写不了：" + Modifier.isFinal(gc.getModifiers()));
// => getClass() 是 final，覆写不了：true
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.lang.Object#getClass}}

## 参见

- `Class` 的方法（`getName` / `getSimpleName` / `isInstance`……）—— 反射的入口，本站尚未收录
- [toString](../toString/) —— `Object` 的默认实现就取自 `getClass().getName()`
