---
title: BinaryOperator
compat: java.util.function.BinaryOperator
---

# BinaryOperator

**`BinaryOperator<T>`** 是对两个**同类型**操作数做运算、并返回**同类型**结果的函数式接口，是 `BiFunction<T, T, T>` 的特化。

## 描述

`BinaryOperator<T>` 表示一个作用于两个操作数、产生与操作数同类型结果的操作，是 `BiFunction` 在「两个操作数与结果全都是同一种类型」时的特化。合并两个值、取较大值或较小值、求和、取最短字符串这类运算都可以用它表示。

```java
public interface BinaryOperator<T> extends java.util.function.BiFunction<T, T, T>
```

它是函数式接口，函数式方法是继承自 `BiFunction` 的 {{Jref java.util.function.BiFunction#apply}}：把两个 `T` 类型的参数传进去，返回一个 `T` 类型的结果。类型参数 `T` 既是两个操作数的类型，也是结果的类型。因为只有一个抽象方法，可以直接用 lambda 表达式或方法引用创建实例，例如 `BinaryOperator<Integer> add = (left, right) -> left + right;`。

`Stream.reduce` 就是接收 `BinaryOperator` 的典型 API：把一个二元运算反复应用到流的元素上，把它们归并成一个结果。

除继承来的 `apply` 外，接口还提供两个静态工厂方法，按给定的比较器从两个操作数中取值：

| 成员 | 含义 |
|---|---|
| {{Jref java.util.function.BinaryOperator#minBy}} | 返回取两个操作数中**较小者**的 `BinaryOperator`，大小由比较器决定 |
| {{Jref java.util.function.BinaryOperator#maxBy}} | 返回取两个操作数中**较大者**的 `BinaryOperator`，大小由比较器决定 |

两个工厂方法都要求比较器非 `null`，否则当场抛出 `NullPointerException`。`apply` 是否接受 `null`、是否可能返回 `null`，由具体实现决定。

## 示例

<!-- doctest java/util/function/BinaryOperator/BinaryOperatorJob096.java#class-basics -->
```java
BinaryOperator<Integer> add = (left, right) -> left + right;
List<Integer> numbers = Arrays.asList(1, 2, 3, 4);
Optional<Integer> total = numbers.stream().reduce(add);
System.out.println("add.apply(2, 3): " + add.apply(2, 3));
// => add.apply(2, 3): 5
System.out.println("reduce 求和: " + total.get());
// => reduce 求和: 10
BinaryOperator<String> longer = (left, right) -> left.length() >= right.length() ? left : right;
System.out.println("longer.apply(\"cat\", \"elephant\"): " + longer.apply("cat", "elephant"));
// => longer.apply("cat", "elephant"): elephant
```
<!-- /doctest -->

把 `add` 传给 `Stream.reduce` 就得到求和；`longer` 则是自写的「取较长字符串」运算。

用静态工厂方法按比较器取值：

<!-- doctest java/util/function/BinaryOperator/BinaryOperatorJob096.java#maxBy-basic -->
```java
List<Integer> maxNumbers = Arrays.asList(1, 2, 3, 4);
BinaryOperator<Integer> maxNatural = BinaryOperator.maxBy(Comparator.<Integer>naturalOrder());
System.out.println("maxBy(naturalOrder).apply(3, 7): " + maxNatural.apply(3, 7));
// => maxBy(naturalOrder).apply(3, 7): 7
System.out.println("maxBy(naturalOrder).apply(7, 3): " + maxNatural.apply(7, 3));
// => maxBy(naturalOrder).apply(7, 3): 7
System.out.println("maxBy(naturalOrder).apply(5, 5): " + maxNatural.apply(5, 5));
// => maxBy(naturalOrder).apply(5, 5): 5
System.out.println("reduce 取最大值: " + maxNumbers.stream().reduce(maxNatural).get());
// => reduce 取最大值: 4
BinaryOperator<String> maxByLength = BinaryOperator.maxBy(Comparator.comparingInt(String::length));
System.out.println("按长度取较长: " + maxByLength.apply("cat", "elephant"));
// => 按长度取较长: elephant
System.out.println("按长度取较长: " + maxByLength.apply("elephant", "cat"));
// => 按长度取较长: elephant
```
<!-- /doctest -->

{{Members java.util.function.BinaryOperator}}

## 版本兼容性

{{Compat java.util.function.BinaryOperator}}

{{MemberCompat java.util.function.BinaryOperator}}

## 参见

- [`BiFunction`](../BiFunction/index.md) —— 本接口的父接口，接收两个参数并返回结果
- [`UnaryOperator`](../UnaryOperator/index.md) —— 单操作数、输入输出同类型的 `Function` 特化
- [`Function`](../Function/index.md) —— 接收一个参数并返回结果的函数
- [`java.util`](../../index.md) —— 上层包 `java.util`
