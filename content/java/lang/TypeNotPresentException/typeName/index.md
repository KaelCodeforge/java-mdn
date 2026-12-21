---
title: typeName()
compat: java.lang.TypeNotPresentException#typeName
---

# typeName()

```java
public String typeName()
```

## 描述

返回找不到定义的那个类型的全限定名，也就是构造异常时传入的 `typeName`。

## 返回值

返回不可用类型的全限定名，类型为 `String`。它不会从异常消息里反解析，而是直接返回构造器保存下来的那个字符串引用，因此多次调用得到的是同一个对象。

## 示例

<!-- doctest java/lang/TypeNotPresentException/TypeNotPresentExceptionBasics.java#typeName-basic -->
```java
TypeNotPresentException missing = new TypeNotPresentException("java.util.MissingList", null);
System.out.println("typeName(): " + missing.typeName());
// => typeName(): java.util.MissingList
String name = missing.typeName();
System.out.println("多次调用返回同一个字符串引用: " + (name == missing.typeName()));
// => 多次调用返回同一个字符串引用: true
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.lang.TypeNotPresentException#typeName}}

## 参见

- {{Jref java.lang.TypeNotPresentException#TypeNotPresentException}} —— 同类的构造器，放在一起看更清楚
- [`TypeNotPresentException`](../index.md) —— 这个类型的全部成员
