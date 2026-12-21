---
title: getGenericSuperclass()
compat: java.lang.Class#getGenericSuperclass
---

# getGenericSuperclass()

```java
public Type getGenericSuperclass()
```

## 描述

返回表示当前 `Class` 所代表实体（类、接口、基本类型或 `void`）的**直接父类**的 `Type`，保留源码里写的泛型类型参数。

如果父类是参数化类型，返回的 `Type` 是 `ParameterizedType`，准确反映源码中使用的实际类型参数；该对象在需要时创建，创建语义见 `ParameterizedType` 的文档。普通（非泛型）继承则直接返回父类的 `Class` 对象。

以下情况返回 `null`：当前 `Class` 表示 `Object`、接口、基本类型或 `void`。数组类型没有源码父类，此时返回表示 `Object` 的 `Class` 对象。

## 返回值

- 普通继承：返回父类的 `Class` 对象。
- 带泛型参数的父类：返回 `ParameterizedType`，其字符串形式保留类型参数。
- `Object`、接口、基本类型、`void`：返回 `null`。
- 数组类型：返回 `Object.class`。

## 异常

| 情况 | 抛出的异常 |
|---|---|
| 泛型类签名不符合虚拟机规范规定的格式 | `GenericSignatureFormatError` |
| 泛型父类引用了不存在的类型声明 | `TypeNotPresentException` |
| 泛型父类引用了因任何原因无法实例化的参数化类型 | `MalformedParameterizedTypeException` |

## 示例

**带泛型参数的父类**

<!-- doctest java/lang/Class/ClassTypeIntrospection.java#getGenericSuperclass-parameterized -->
```java
Type superType = StringArrayList.class.getGenericSuperclass();
System.out.println("StringArrayList 的泛型父类：" + superType);
// => StringArrayList 的泛型父类：java.util.ArrayList<java.lang.String>
System.out.println("是 ParameterizedType：" + (superType instanceof ParameterizedType));
// => 是 ParameterizedType：true
System.out.println("原始类型：" + ((ParameterizedType) superType).getRawType());
// => 原始类型：class java.util.ArrayList
```
<!-- /doctest -->

`StringArrayList extends ArrayList<String>` 的泛型父类是 `ParameterizedType`，能读出原始类型 `java.util.ArrayList` 和实际类型参数 `String`。

**普通继承、Object、接口、基本类型与数组**

<!-- doctest java/lang/Class/ClassTypeIntrospection.java#getGenericSuperclass-plain-and-edge -->
```java
Type plain = PublicNested.class.getGenericSuperclass();
System.out.println("普通继承返回 Class 对象：" + (plain == Object.class) + " -> " + plain);
// => 普通继承返回 Class 对象：true -> class java.lang.Object
System.out.println("Object 本身返回：" + Object.class.getGenericSuperclass());
// => Object 本身返回：null
System.out.println("接口返回：" + Runnable.class.getGenericSuperclass());
// => 接口返回：null
System.out.println("基本类型返回：" + int.class.getGenericSuperclass());
// => 基本类型返回：null
System.out.println("数组类型返回 Object 的 Class：" + (String[].class.getGenericSuperclass() == Object.class));
// => 数组类型返回 Object 的 Class：true
```
<!-- /doctest -->

普通继承直接返回 `Object.class`；`Object` 本身、接口和基本类型返回 `null`；数组类型的父类按 `Object` 处理。

## 版本兼容性

{{Compat java.lang.Class#getGenericSuperclass}}

## 参见

- {{Jref java.lang.Class#getSuperclass}} —— 只要原始父类类型时的简版
- {{Jref java.lang.Class#getGenericInterfaces}} —— 带泛型参数的直接接口列表
- {{Jref java.lang.Class#getTypeParameters}} —— 类型自身的类型参数声明
- [`Class`](../index.md) —— 这个类型的全部成员
