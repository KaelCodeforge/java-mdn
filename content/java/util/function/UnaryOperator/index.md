---
title: UnaryOperator
compat: java.util.function.UnaryOperator
---

# UnaryOperator

**`UnaryOperator<T>`** 是对单个操作数做运算、并返回同类型结果的函数式接口，是 `Function<T, T>` 的特化。

## 描述

`UnaryOperator<T>` 表示一个作用于单个操作数、产生与操作数同类型结果的操作，是 [`Function`](../Function/index.md) 在「操作数与结果类型相同」时的特化。把字符串转成大写、取绝对值、数值加一、给每个元素加统一前缀这类“一变一”的操作都可以用它表示。

```java
public interface UnaryOperator<T> extends java.util.function.Function<T, T>
```

它是函数式接口，函数式方法是继承自 `Function` 的 {{Jref java.util.function.Function#apply}}：把类型为 `T` 的参数传进去，返回一个 `T` 类型的结果。类型参数 `T` 既是操作数的类型，也是结果的类型。因为只有一个抽象方法，可以直接用 lambda 表达式或方法引用创建实例，例如 `UnaryOperator<String> exclaim = text -> text + "!";`。

`List.replaceAll` 等 API 直接接收 `UnaryOperator`：对列表中的每个元素应用同一个操作符并用结果替换原元素。继承自 `Function` 的 `andThen`、`compose` 也可以使用，不过它们的签名以 `Function<T, T>` 返回组合结果；需要保持 `UnaryOperator` 类型时可以直接写 lambda 组合。

接口还提供一个静态工厂方法：

| 成员 | 含义 |
|---|---|
| {{Jref java.util.function.UnaryOperator#identity}} | 返回始终原样返回输入参数的恒等操作符 |

`apply` 是否接受 `null`、是否可能返回 `null`，由具体实现决定；实现里抛出的异常会原样传给调用方。

## 示例

**创建与使用**

<!-- doctest java/util/function/UnaryOperator/UnaryOperatorJob113.java#class-basics -->
```java
UnaryOperator<String> exclaim = text -> text + "!";
System.out.println("exclaim.apply(\"java\"): " + exclaim.apply("java"));
// => exclaim.apply("java"): java!
UnaryOperator<Integer> doubleIt = value -> value * 2;
System.out.println("doubleIt.apply(21): " + doubleIt.apply(21));
// => doubleIt.apply(21): 42
System.out.println("是函数式接口: " + UnaryOperator.class.isAnnotationPresent(FunctionalInterface.class));
// => 是函数式接口: true
List<String> names = new ArrayList<String>(Arrays.asList("a", "b", "c"));
names.replaceAll(exclaim);
System.out.println("replaceAll 结果: " + names);
// => replaceAll 结果: [a!, b!, c!]
```
<!-- /doctest -->

**恒等操作符**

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

{{Members java.util.function.UnaryOperator}}

## 版本兼容性

{{Compat java.util.function.UnaryOperator}}

{{MemberCompat java.util.function.UnaryOperator}}

## 参见

- [`Function`](../Function/index.md) —— 父接口，接收一个参数并返回结果
- [`BinaryOperator`](../BinaryOperator/index.md) —— 两个操作数、输入输出同类型的 `BiFunction` 特化
- [`identity()`](identity/) —— 返回始终原样返回输入参数的恒等操作符
- [`java.util`](../../index.md) —— 上层包 `java.util`
