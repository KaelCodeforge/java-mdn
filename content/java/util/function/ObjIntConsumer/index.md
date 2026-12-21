---
title: ObjIntConsumer
compat: java.util.function.ObjIntConsumer
---

# ObjIntConsumer

**`ObjIntConsumer<T>`** 是接收一个对象参数和一个 `int` 参数、不返回结果的函数式接口，是 `BiConsumer<T, Integer>` 面向 `int` 原始类型的特化版本。

## 描述

`BiConsumer<T, Integer>` 也能消费一个对象和一个整数，但第二个参数每次都要装箱成 `Integer`。`ObjIntConsumer<T>` 的第二个参数保持为原始类型 `int`，省掉了这层装箱开销，适合“对一个对象施加一次整数操作”的场合，例如给集合按次数追加元素、给条目累加计数。

```java
public interface ObjIntConsumer<T>
```

类型参数 `T` 是操作所作用的对象参数的类型，由使用方在赋值或传参时确定。官方 javadoc 把它定义为 `BiConsumer` 的 `(引用类型, int)` 特化版本。这是一个函数式接口，和其他大多只做转换的函数式接口不同，`ObjIntConsumer` 的约定是**通过副作用工作**：它不返回值，调用它的目的就是把对象和整数“送进去”，由实现去修改对象、打印、累加或记录。它的函数式方法是 `accept(Object, int)`，即 {{Jref java.util.function.ObjIntConsumer#accept}}：

```java
StringBuilder stars = new StringBuilder();
ObjIntConsumer<StringBuilder> repeat = (sb, times) -> {
    for (int i = 0; i < times; i++) sb.append('*');
};
repeat.accept(stars, 5);
```

它在 `java.util.function` 包里还有 `double` 和 `long` 的同族接口 `ObjDoubleConsumer`、`ObjLongConsumer`，成员结构完全一样，只是第二个参数的类型不同。`ObjIntConsumer` 只有 `accept` 一个抽象方法，没有 `andThen` 之类的组合方法。传入的对象可以是 `null`，接口不会检查，是否产生 `NullPointerException` 取决于实现；`int` 参数可以是任意 32 位整数，包括 `Integer.MIN_VALUE` 和 `Integer.MAX_VALUE`。实现里抛出的异常会原样传给调用方。

## 示例

<!-- doctest java/util/function/ObjIntConsumer/ObjIntConsumerBasics.java#intro -->
```java
StringBuilder stars = new StringBuilder();
ObjIntConsumer<StringBuilder> repeat = (sb, times) -> {
    for (int i = 0; i < times; i++) {
        sb.append('*');
    }
};
repeat.accept(stars, 5);
System.out.println("重复结果: " + stars);
// => 重复结果: *****
```
<!-- /doctest -->

{{Members java.util.function.ObjIntConsumer}}

## 版本兼容性

{{Compat java.util.function.ObjIntConsumer}}

{{MemberCompat java.util.function.ObjIntConsumer}}

## 参见

- [`ObjDoubleConsumer`](../ObjDoubleConsumer/index.md) —— 第二个参数是 `double` 的同族接口
- [`ObjLongConsumer`](../ObjLongConsumer/index.md) —— 第二个参数是 `long` 的同族接口
- [`BiConsumer`](../BiConsumer/index.md) —— 泛型版本 `BiConsumer<T, U>`
- [`IntConsumer`](../IntConsumer/index.md) —— 只消费一个 `int` 的接口
- {{Jref java.util.function.ObjIntConsumer#accept}} —— 函数式方法，消费一个对象和一个 `int`
- [`java.util`](../../index.md) —— 上层包 `java.util`
