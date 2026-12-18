---
title: IntFunction
compat: java.util.function.IntFunction
---

# IntFunction

**`IntFunction<R>`** 是接收一个 `int` 参数、产出任意类型结果 `R` 的函数式接口，是 `Function<Integer, R>` 面向 `int` 原始类型的特化版本。

## 描述

`Function<Integer, R>` 也能把整数映射成结果，但入参要先装箱成 `Integer`。`IntFunction<R>` 的入参保持为原始类型 `int`，省掉了这一层装箱开销；返回类型 `R` 仍是引用类型，可以是对象、数组，也可以是装箱后的 `Integer`、`Long` 等。

```java
public interface IntFunction<R>
```

它是函数式接口，唯一的抽象方法（函数式方法）是 {{Jref java.util.function.IntFunction#apply}}，用 lambda 实现最直接：

```java
IntFunction<String> label = n -> "item-" + n;
String s = label.apply(3);   // "item-3"
```

类型参数 `R` 是函数结果的类型，由使用方在赋值或传参时确定。下面两种写法很常见：

| 场景 | 写法 |
|---|---|
| 按下标构造数组 | `IntFunction<String[]> factory = String[]::new;`，`factory.apply(3)` 得到长度为 3 的 `String[]` |
| 按整数构造对象 | `IntFunction<List<String>> lists = n -> new ArrayList<>(n);` |

`apply` 不对输入范围或返回值做任何限制：实现可以返回 `null`，也可以对负数、零、极大值自由定义行为；实现里抛出的异常会原样传给调用方。

## 示例

<!-- doctest java/util/function/IntFunction/IntFunctionBasics.java#intro -->
```java
IntFunction<String> label = n -> "item-" + n;
System.out.println("label.apply(3): " + label.apply(3));
// => label.apply(3): item-3
IntFunction<Integer> square = n -> n * n;
System.out.println("square.apply(5): " + square.apply(5));
// => square.apply(5): 25
```
<!-- /doctest -->

{{Members java.util.function.IntFunction}}

## 版本兼容性

{{Compat java.util.function.IntFunction}}

{{MemberCompat java.util.function.IntFunction}}

## 参见

- [`Function`](../Function/index.md) —— 泛型版本 `Function<T, R>`，两端都是引用类型
- [`LongFunction`](../LongFunction/index.md) —— 面向 `long` 的同族接口
- [`IntSupplier`](../IntSupplier/index.md) —— 不接收参数、直接产出 `int` 的接口
- {{Jref java.util.function.IntFunction#apply}} —— 本接口的函数式方法
- [`java.util`](../../index.md) —— 上层包 `java.util`
