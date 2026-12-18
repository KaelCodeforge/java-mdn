---
title: getGenericInterfaces()
compat: java.lang.Class#getGenericInterfaces
---

# getGenericInterfaces()

```java
public Type[] getGenericInterfaces()
```

## 描述

返回表示这个类或接口**直接实现或继承**的接口的 `Type` 数组，保留源码里写的泛型类型参数。

如果某个父接口是参数化类型，对应的 `Type` 必须是 `ParameterizedType`，准确反映源码里使用的实际类型参数；代表该参数化类型的对象在需要时创建，创建语义见 `ParameterizedType` 的文档。非泛型的接口则直接以 `Class` 对象形式返回。

顺序与 `getInterfaces` 一致：类对应 `implements` 子句的接口顺序，接口对应 `extends` 子句的接口顺序；数组类返回 `Cloneable` 和 `Serializable`，顺序固定；没有实现任何接口的类或接口、基本类型、`void` 返回长度为 0 的数组，不会返回 `null`。

## 返回值

返回 `Type[]`，元素可能是表示泛型接口的 `ParameterizedType`，也可能是表示普通接口的 `Class` 对象；顺序与 `implements` / `extends` 子句一致；没有接口、基本类型、`void` 返回空数组；数组类型返回 `Cloneable` 与 `Serializable`。

## 异常

| 情况 | 抛出的异常 |
|---|---|
| 泛型类签名不符合虚拟机规范规定的格式 | `GenericSignatureFormatError` |
| 某个泛型父接口引用了不存在的类型声明 | `TypeNotPresentException` |
| 某个泛型父接口引用了因任何原因无法实例化的参数化类型 | `MalformedParameterizedTypeException` |

## 示例

**带泛型参数的接口**

<!-- doctest java/lang/Class/ClassTypeIntrospection.java#getGenericInterfaces-parameterized -->
```java
Type[] generic = StringList.class.getGenericInterfaces();
System.out.println("StringList 的泛型接口：" + generic[0]);
// => StringList 的泛型接口：java.util.List<java.lang.String>
System.out.println("是 ParameterizedType：" + (generic[0] instanceof ParameterizedType));
// => 是 ParameterizedType：true
```
<!-- /doctest -->

`StringList implements List<String>` 的泛型接口是一个 `ParameterizedType`，打印出来保留了 `<java.lang.String>`，这是 `getInterfaces` 拿不到的信息。

**非泛型接口与边界情况**

<!-- doctest java/lang/Class/ClassTypeIntrospection.java#getGenericInterfaces-plain-and-edge -->
```java
Type[] shimmerTypes = Shimmer.class.getGenericInterfaces();
System.out.println("非泛型接口返回的是 Class 对象本身：" + (shimmerTypes[0] == FloorWax.class)
        + "，顺序同 getInterfaces：" + (shimmerTypes[1] == DessertTopping.class));
// => 非泛型接口返回的是 Class 对象本身：true，顺序同 getInterfaces：true
Type[] arrayTypes = String[].class.getGenericInterfaces();
System.out.println("数组类型返回：" + arrayTypes[0] + ", " + arrayTypes[1]);
// => 数组类型返回：interface java.lang.Cloneable, interface java.io.Serializable
System.out.println("基本类型返回空数组：" + (int.class.getGenericInterfaces().length == 0));
// => 基本类型返回空数组：true
```
<!-- /doctest -->

非泛型接口直接得到 `Class` 对象，顺序与 `getInterfaces` 相同；数组类型返回 `Cloneable` 与 `Serializable`；基本类型返回空数组。

## 版本兼容性

{{Compat java.lang.Class#getGenericInterfaces}}

## 参见

- {{Jref java.lang.Class#getInterfaces}} —— 只要原始接口类型时的简版
- {{Jref java.lang.Class#getGenericSuperclass}} —— 带泛型参数的直接父类
- {{Jref java.lang.Class#getTypeParameters}} —— 类型自身的类型参数声明
- [`Class`](../index.md) —— 这个类型的全部成员
