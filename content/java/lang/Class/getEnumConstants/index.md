---
title: getEnumConstants()
compat: java.lang.Class#getEnumConstants
---

# getEnumConstants()

```java
public T[] getEnumConstants()
```

## 描述

如果这个 `Class` 代表一个枚举类型，返回该枚举的全部常量；否则返回 `null`。

它相当于在运行期拿到编译器为枚举生成的 `values()` 结果：返回的数组按源码里的**声明顺序**排列，元素类型是枚举对应的数组类型。一个常见误区是：带类体的枚举常量（每个常量覆写了抽象方法的那种）本身是枚举类的匿名子类，对那个子类的 `Class` 调用 `getEnumConstants()` 会得到 `null`，因为它已经不是一个枚举类型了；要拿常量，请对枚举类型本身的 `Class` 调用。

## 返回值

- 代表枚举类型时，返回包含全部常量的数组，顺序与声明顺序一致（相当于 `values()` 的克隆）；元素类型是枚举对应的数组类型。
- 不代表枚举类型时（普通类、接口、基本类型、数组类型，以及枚举常量的匿名子类）返回 `null`。
- 每次调用返回一份新的数组，调用方修改它不会影响后续调用。

## 示例

**枚举类型返回常量数组**

<!-- doctest java/lang/Class/ClassTypeIntrospection.java#getEnumConstants-enum -->
```java
System.out.println("Color 的常量按声明顺序：" + Arrays.toString(Color.class.getEnumConstants()));
// => Color 的常量按声明顺序：[RED, GREEN, BLUE]
System.out.println("返回的是 Color[]：" + (Color.class.getEnumConstants() instanceof Color[]));
// => 返回的是 Color[]：true
System.out.println("每次返回独立的新数组：" + (Color.class.getEnumConstants() != Color.class.getEnumConstants()));
// => 每次返回独立的新数组：true
```
<!-- /doctest -->

`Color.class.getEnumConstants()` 按 `RED`、`GREEN`、`BLUE` 的声明顺序返回 `Color[]`，而且每次都是独立的新数组。

**非枚举类型与枚举常量的匿名子类**

<!-- doctest java/lang/Class/ClassTypeIntrospection.java#getEnumConstants-non-enum -->
```java
System.out.println("普通类返回：" + String.class.getEnumConstants());
// => 普通类返回：null
System.out.println("基本类型返回：" + int.class.getEnumConstants());
// => 基本类型返回：null
System.out.println("接口返回：" + Runnable.class.getEnumConstants());
// => 接口返回：null
System.out.println("带类体的枚举常量，其匿名子类不是枚举类型，返回：" + UnaryOp.NEGATE.getClass().getEnumConstants());
// => 带类体的枚举常量，其匿名子类不是枚举类型，返回：null
System.out.println("而枚举类型本身返回：" + Arrays.toString(UnaryOp.class.getEnumConstants()));
// => 而枚举类型本身返回：[NEGATE]
```
<!-- /doctest -->

普通类、基本类型、接口都返回 `null`；`UnaryOp.NEGATE` 带类体，它运行时是匿名子类，对该子类取常量得到 `null`，而对 `UnaryOp.class` 取值才得到 `[NEGATE]`。

## 版本兼容性

{{Compat java.lang.Class#getEnumConstants}}

## 参见

- {{Jref java.lang.Class#isEnum}} —— 先判断是不是枚举类型
- {{Jref java.lang.Class#getModifiers}} —— 从修饰符角度识别枚举所在类
- [`Class`](../index.md) —— 这个类型的全部成员
