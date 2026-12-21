---
title: enumType()
compat: java.lang.EnumConstantNotPresentException#enumType
---

# enumType()

```java
public Class<? extends Enum> enumType()
```

## 描述

`enumType()` 返回缺失的枚举常量所属的枚举类型，也就是构造这个异常时传入的 `Class` 对象。

- 返回值可以用来定位是哪个枚举类型出了问题：调用 `getName()` 得到全限定名，或调用 `getSimpleName()` 得到简单名，也常用它和预期类型做 `==` 比较。
- 它与 `constantName()` 是一对：一个说明“哪个枚举”，一个说明“缺了哪个常量”。异常的消息也是由 `enumType().getName()` 与常量名拼接成的。
- 泛型签名是原始类型 `Class<? extends Enum>`，与 `Class` 上的 `getEnumConstants()` 等反射 API 配合时不需要额外转换。

## 返回值

返回缺失常量所属的枚举类型，类型是 `Class<? extends Enum>`。返回的是构造时传入的那个 `Class` 对象本身（同一引用）；构造器总会保存一个类型，所以正常情况下不会返回 `null`。

## 示例

**返回构造时传入的枚举类型**

<!-- doctest java/lang/EnumConstantNotPresentException/EnumConstantNotPresentExceptionBasics.java#enumType -->
```java
System.out.println("enumType() == Color.class: " + (e.enumType() == Color.class));
// => enumType() == Color.class: true
System.out.println("enumType().getName(): " + e.enumType().getName());
// => enumType().getName(): EnumConstantNotPresentExceptionBasics$Color
System.out.println("enumType().getSimpleName(): " + e.enumType().getSimpleName());
// => enumType().getSimpleName(): Color
System.out.println("enumType().isEnum(): " + e.enumType().isEnum());
// => enumType().isEnum(): true
EnumConstantNotPresentException other = new EnumConstantNotPresentException(Priority.class, "URGENT");
System.out.println("另一个枚举: " + other.enumType().getSimpleName() + " -> " + other.getMessage());
// => 另一个枚举: Priority -> EnumConstantNotPresentExceptionBasics$Priority.URGENT
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.lang.EnumConstantNotPresentException#enumType}}

## 参见

- {{Jref java.lang.EnumConstantNotPresentException#constantName}} —— 缺失常量的名字
- [`EnumConstantNotPresentException`](../index.md) —— 这个类型的全部成员
