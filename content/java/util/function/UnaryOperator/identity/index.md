---
title: identity()
compat: java.util.function.UnaryOperator#identity
---

# identity()

```java
public static UnaryOperator<T> identity()
```

## 描述

返回一个恒等的一元操作符：对任何输入都原样返回该输入，不转换、不复制，返回的是**同一个对象引用**；`null` 同样原样返回，不抛异常。

它等价于 lambda `t -> t`，但语义更明确，在 `replaceAll`、`computeIfPresent` 等接收 `UnaryOperator` 的 API 里可以作为“不做任何改变”的默认值或占位操作符。每次调用都会返回一个恒等操作符，不要依赖两次调用得到同一个对象实例。

方法上的类型参数 `T` 是输入与输出的类型，调用时由目标类型推断，也可以在需要时显式写出，例如 `UnaryOperator.<String>identity()`。

## 返回值

返回一个 `UnaryOperator<T>`，对任意输入 `t` 都有 `identity().apply(t) == t`（返回同一个对象引用，`null` 同样原样返回）。

## 示例

**基本用法**

<!-- doctest java/util/function/UnaryOperator/UnaryOperatorJob113.java#identity-basic -->
```java
UnaryOperator<String> identity = UnaryOperator.identity();
System.out.println("identity.apply(\"abc\"): " + identity.apply("abc"));
// => identity.apply("abc"): abc
System.out.println("identity.apply(\"\"): [" + identity.apply("") + "]");
// => identity.apply(""): []
UnaryOperator<Integer> boxed = UnaryOperator.<Integer>identity();
System.out.println("boxed.apply(42): " + boxed.apply(42));
// => boxed.apply(42): 42
```
<!-- /doctest -->

**原样返回同一引用与 `null`**

<!-- doctest java/util/function/UnaryOperator/UnaryOperatorJob113.java#identity-reference -->
```java
String original = new String("同一个对象");
System.out.println("identity() 原样返回同一引用: " + (identity.apply(original) == original));
// => identity() 原样返回同一引用: true
System.out.println("identity() 返回 null: " + identity.apply(null));
// => identity() 返回 null: null
List<String> untouched = new ArrayList<String>(Arrays.asList("x", "y"));
untouched.replaceAll(UnaryOperator.<String>identity());
System.out.println("replaceAll(identity) 结果: " + untouched);
// => replaceAll(identity) 结果: [x, y]
```
<!-- /doctest -->

**与 `andThen` 组合**

<!-- doctest java/util/function/UnaryOperator/UnaryOperatorJob113.java#identity-composition -->
```java
UnaryOperator<String> trim = String::trim;
Function<String, String> before = identity.andThen(trim);
Function<String, String> after = trim.andThen(identity);
System.out.println("identity.andThen(trim): [" + before.apply("  hi  ") + "]");
// => identity.andThen(trim): [hi]
System.out.println("trim.andThen(identity): [" + after.apply("  hi  ") + "]");
// => trim.andThen(identity): [hi]
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.function.UnaryOperator#identity}}

## 参见

- [`UnaryOperator`](../index.md) —— 这个接口的全部成员
- {{Jref java.util.function.Function#apply}} —— 函数式方法，继承自 `Function`
- {{Jref java.util.function.Function#identity}} —— `Function` 上的同义工厂方法
- [`Function`](../../Function/index.md) —— 父接口，接收一个参数并返回结果
