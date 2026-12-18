---
title: BiFunction
compat: java.util.function.BiFunction
---

# BiFunction

**`BiFunction<T, U, R>`** 是接收两个参数 `T` 和 `U`、产出一个结果 `R` 的函数式接口，是 `Function` 的双参数特化版本。

## 描述

`BiFunction<T, U, R>` 表示一个接受两个参数并产生结果的函数，是 `Function` 的二元特化。`Map.compute`、`Map.merge`、`Map.replaceAll` 等需要「按旧值算新值」的 API 都接收它。

```java
public interface BiFunction<T, U, R>
```

它是函数式接口，唯一的抽象方法（函数式方法）是 {{Jref java.util.function.BiFunction#apply}}，把给定的两个参数传给它就能得到计算结果。类型参数 `T` 是函数的第一个参数类型，`U` 是第二个参数类型，`R` 是结果类型。因为只有一个抽象方法，可以直接用 lambda 表达式或方法引用创建实例，例如 `BiFunction<Integer, Integer, Integer> add = (left, right) -> left + right;`。

除了抽象方法，接口还提供一个默认方法：

| 成员 | 含义 |
|---|---|
| {{Jref java.util.function.BiFunction#apply}} | 对给定的两个参数应用本函数，返回结果 `R` |
| {{Jref java.util.function.BiFunction#andThen}} | 返回新的 `BiFunction`：先算出 `R`，再把结果交给 `Function` 得到 `V` |

当两个参数和结果类型都相同时，可以用它的子接口 `BinaryOperator`（`BinaryOperator<T>` 继承自 `BiFunction<T, T, T>`）。`apply` 是否接受 `null`、是否可能返回 `null`，由具体实现决定，接口本身不作约定。

## 示例

<!-- doctest java/util/function/BiFunction/BiFunctionJob096.java#class-basics -->
```java
BiFunction<Integer, Integer, Integer> add = (left, right) -> left + right;
Function<Integer, String> label = sum -> "合计 " + sum;
BiFunction<Integer, Integer, String> addThenLabel = add.andThen(label);
System.out.println("add.apply(2, 3): " + add.apply(2, 3));
// => add.apply(2, 3): 5
System.out.println("addThenLabel.apply(2, 3): " + addThenLabel.apply(2, 3));
// => addThenLabel.apply(2, 3): 合计 5
System.out.println("add 是 BiFunction 实例: " + (add instanceof BiFunction));
// => add 是 BiFunction 实例: true
```
<!-- /doctest -->

`andThen` 把结果类型从 `Integer` 变成了 `String`：先 `apply` 算出和，再由 `label` 函数包成一句话。

{{Members java.util.function.BiFunction}}

## 版本兼容性

{{Compat java.util.function.BiFunction}}

{{MemberCompat java.util.function.BiFunction}}

## 参见

- [`Function`](../Function/index.md) —— 只接收一个参数的函数
- [`BinaryOperator`](../BinaryOperator/index.md) —— 两个操作数与结果同类型的特化 `BiFunction<T, T, T>`
- [`BiConsumer`](../BiConsumer/index.md) —— 接收两个参数、没有返回值的接口
- [`BiPredicate`](../BiPredicate/index.md) —— 接收两个参数、返回 `boolean` 的谓词
- [`java.util`](../../index.md) —— 上层包 `java.util`
