---
title: ToIntBiFunction
compat: java.util.function.ToIntBiFunction
---

# ToIntBiFunction

**`ToIntBiFunction<T, U>`** 是接收两个参数 `T` 和 `U`、产出 `int` 结果的函数式接口，是 `BiFunction` 面向 `int` 结果的原始类型特化版本。

## 描述

`ToIntBiFunction<T, U>` 表示接受两个参数并产生 `int` 结果的函数，是 [`BiFunction`](../BiFunction/index.md) 的 `int` 产出特化：`BiFunction<T, U, Integer>` 也能用，但每次返回都要把结果装箱成 `Integer`，而这里直接返回原始类型 `int`。

```java
public interface ToIntBiFunction<T, U>
```

这是一个函数式接口，唯一的抽象方法（函数式方法）是 {{Jref java.util.function.ToIntBiFunction#applyAsInt}}，把给定的两个参数传给它就能得到计算结果。类型参数 `T` 是函数的第一个参数类型，`U` 是第二个参数类型；结果类型固定为 `int`。因为只有一个抽象方法，可以直接用 lambda 表达式或方法引用创建实例，例如 `ToIntBiFunction<Integer, Integer> add = (left, right) -> left + right;`。

`applyAsInt` 是否接受 `null`、参数为 `null` 时如何处理，都由具体实现决定，接口本身不作约定；实现里抛出的异常会原样传给调用方。只接收一个参数的 `int` 产出函数见 [`ToIntFunction`](../ToIntFunction/index.md)。

## 示例

<!-- doctest java/util/function/ToIntBiFunction/ToIntBiFunctionBasics.java#class-basics -->
```java
ToIntBiFunction<Integer, Integer> add = (left, right) -> left + right;
System.out.println("add.applyAsInt(2, 3): " + add.applyAsInt(2, 3));
// => add.applyAsInt(2, 3): 5
ToIntBiFunction<String, Character> countChar = (text, target) -> {
    int count = 0;
    for (int i = 0; i < text.length(); i++) {
        if (text.charAt(i) == target) {
            count++;
        }
    }
    return count;
};
System.out.println("countChar.applyAsInt(\"banana\", 'a'): " + countChar.applyAsInt("banana", 'a'));
// => countChar.applyAsInt("banana", 'a'): 3
System.out.println("是函数式接口: " + ToIntBiFunction.class.isAnnotationPresent(FunctionalInterface.class));
// => 是函数式接口: true
```
<!-- /doctest -->

{{Members java.util.function.ToIntBiFunction}}

## 版本兼容性

{{Compat java.util.function.ToIntBiFunction}}

{{MemberCompat java.util.function.ToIntBiFunction}}

## 参见

- [`BiFunction`](../BiFunction/index.md) —— 泛型版本 `BiFunction<T, U, R>`
- [`ToIntFunction`](../ToIntFunction/index.md) —— 只接收一个参数的 `int` 产出函数
- [`ToDoubleBiFunction`](../ToDoubleBiFunction/index.md) / [`ToLongBiFunction`](../ToLongBiFunction/index.md) —— 同族的 `double` / `long` 产出双参数函数
- {{Jref java.util.function.ToIntBiFunction#applyAsInt}} —— 本接口的函数式方法
- [`java.util`](../../index.md) —— 上层包 `java.util`
