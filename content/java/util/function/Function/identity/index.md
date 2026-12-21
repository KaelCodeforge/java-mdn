---
title: identity()
compat: java.util.function.Function#identity
---

# identity()

```java
public static Function<T, T> identity()
```

## 描述

返回一个恒等函数：对任何输入都原样返回该输入，不转换、不复制，返回的是**同一个对象引用**，也不做任何额外处理（`null` 同样原样返回）。

需要“什么都不做”的默认值或占位函数时直接用它，不要依赖两次调用返回同一个对象实例。

## 返回值

返回一个 `Function<T, T>`，对任意输入对象 `t` 都有 `identity().apply(t) == t`（返回同一个对象引用，`null` 同样原样返回）。每次调用都返回一个恒等函数。

## 示例

<!-- doctest java/util/function/Function/FunctionBasics.java#identity-basic -->
```java
Function<String, String> id = Function.identity();
System.out.println("identity().apply(\"abc\"): " + id.apply("abc"));
// => identity().apply("abc"): abc
String original = new String("同一个对象");
System.out.println("identity() 原样返回同一引用: " + (id.apply(original) == original));
// => identity() 原样返回同一引用: true
Function<Integer, Integer> intId = Function.identity();
System.out.println("intId.apply(42): " + intId.apply(42));
// => intId.apply(42): 42
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.function.Function#identity}}

## 参见

- {{Jref java.util.function.Function#apply}} —— 单个函数本身
- {{Jref java.util.function.Function#andThen}} —— 与恒等函数组合不改变结果
- {{Jref java.util.function.Function#compose}} —— 与恒等函数组合不改变结果
- [`Function`](../index.md) —— 这个接口的全部成员
