---
title: apply()
compat: java.util.function.Function#apply
---

# apply()

```java
public abstract R apply(T value)
```

## 描述

对给定的输入参数应用本函数，返回计算结果。

`apply` 是 `Function` 唯一的抽象方法（函数式方法），写 lambda 如 `text -> text.length()` 就是在实现这个方法。

## 参数

<dl class="api-list">
<dt><code>value</code></dt>
<dd>传给函数的输入参数，类型为 <code>T</code>。JDK 源码里叫 <code>t</code>；是否允许 <code>null</code> 由实现决定。</dd>
</dl>

## 返回值

返回函数的计算结果，类型为 `R`。结果是什么、是否可能为 `null` 都由实现决定，接口本身不限制输入与输出；实现中抛出的异常会原样传给调用方。

## 示例

<!-- doctest java/util/function/Function/FunctionBasics.java#apply-basic -->
```java
Function<String, Integer> lengthBasic = text -> text.length();
System.out.println("lengthBasic.apply(\"hello\"): " + lengthBasic.apply("hello"));
// => lengthBasic.apply("hello"): 5
System.out.println("lengthBasic.apply(\"\"): " + lengthBasic.apply(""));
// => lengthBasic.apply(""): 0
Function<Integer, String> label = number -> "值是 " + number;
System.out.println("label.apply(42): " + label.apply(42));
// => label.apply(42): 值是 42
Function<String, String> upper = String::toUpperCase;
System.out.println("upper.apply(\"java\"): " + upper.apply("java"));
// => upper.apply("java"): JAVA
```
<!-- /doctest -->

实现里抛出的异常不会被接口吞掉，而是直接传给调用方。

<!-- doctest java/util/function/Function/FunctionBasics.java#apply-exception -->
```java
Function<String, Integer> parse = text -> Integer.parseInt(text);
System.out.println("parse.apply(\"123\"): " + parse.apply("123"));
// => parse.apply("123"): 123
try {
    parse.apply("abc");
} catch (NumberFormatException e) {
    System.out.println("parse.apply(\"abc\") 抛出: " + e.getClass().getSimpleName()
            + "，消息: " + e.getMessage());
// => parse.apply("abc") 抛出: NumberFormatException，消息: For input string: "abc"
}
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.function.Function#apply}}

## 参见

- {{Jref java.util.function.Function#andThen}} —— 先算当前函数，再算传入的函数
- {{Jref java.util.function.Function#compose}} —— 先算传入的函数，再算当前函数
- {{Jref java.util.function.Function#identity}} —— 原样返回输入的恒等函数
- [`Function`](../index.md) —— 这个接口的全部成员
