---
title: Function
compat: java.util.function.Function
---

# Function

**`Function<T, R>`** 是接收一个参数 `T`、产出一个结果 `R` 的函数式接口，是 Java 函数式编程里“映射”这件事的标准形状。

## 描述

`Function` 表示一个接收单个参数并产生一个结果的函数；它是一个函数式接口，函数式方法是 `apply(Object)`。

把“输入怎么变成输出”的那段逻辑当作值来传递时，用的就是 `Function`：`map`、`compose`、各种转换回调的参数类型都是它。它的抽象方法只有一个，所以 lambda、方法引用都能直接写成 `Function`：

```java
public interface Function<T, R>
```

最小的实现是唯一的抽象方法（函数式方法） {{Jref java.util.function.Function#apply}}，调用它就是把函数真正执行一次：

```java
Function<String, Integer> length = text -> text.length();
int n = length.apply("hello");   // 5
```

其余成员用于组合与占位：

| 成员 | 含义 | 结果顺序 |
|---|---|---|
| {{Jref java.util.function.Function#andThen}} | 先算当前函数，再算传入的函数 | `f.andThen(g)` 即 `g(f(x))` |
| {{Jref java.util.function.Function#compose}} | 先算传入的函数，再算当前函数 | `f.compose(g)` 即 `f(g(x))` |
| {{Jref java.util.function.Function#identity}} | 恒等函数，原样返回输入 | `identity().apply(x) == x` |

`andThen` 与 `compose` 返回的都是**新的** `Function`，原函数不变；它们在调用时就检查传入的函数是否非 `null`，为 `null` 会立刻抛 `NullPointerException`。求值时任一函数抛出的异常都会原样传给调用方，前一步抛异常则后一步不会执行。注意两个方法对类型参数的影响正好相反：`f.andThen(after)` 把结果类型从 `R` 变成 `V`；`f.compose(before)` 把输入类型从 `T` 变成 `V`。

`identity()` 在需要“不做任何变换”的默认值或占位时使用，例如转换步骤可选时默认给一个恒等函数。`apply` 是否接受 `null`、是否可能返回 `null`，由具体实现决定，接口本身不作约定。

## 示例

<!-- doctest java/util/function/Function/FunctionBasics.java#intro -->
```java
Function<String, Integer> length = text -> text.length();
Function<Integer, String> toText = number -> "#" + number;
System.out.println("length.apply(\"hello\"): " + length.apply("hello"));
// => length.apply("hello"): 5
System.out.println("length.andThen(toText).apply(\"hello\"): "
        + length.andThen(toText).apply("hello"));
// => length.andThen(toText).apply("hello"): #5
```
<!-- /doctest -->

{{Members java.util.function.Function}}

## 版本兼容性

{{Compat java.util.function.Function}}

{{MemberCompat java.util.function.Function}}

## 参见

- [`UnaryOperator`](../UnaryOperator/index.md) —— 输入和输出类型相同的特化 `Function<T, T>`
- [`BiFunction`](../BiFunction/index.md) —— 接收两个参数的函数
- [`Predicate`](../Predicate/index.md) —— 返回 `boolean` 的特化判断接口
- [`Consumer`](../Consumer/index.md) —— 只接收参数、没有返回值的接口
- [`Supplier`](../Supplier/index.md) —— 不接收参数、只产出结果的接口
- [`java.util`](../../index.md) —— 上层包 `java.util`
