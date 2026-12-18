---
title: ObjLongConsumer
compat: java.util.function.ObjLongConsumer
---

# ObjLongConsumer

**`ObjLongConsumer<T>`** 是接收一个对象参数和一个 `long` 参数、不返回结果的函数式接口，是 `BiConsumer<T, Long>` 面向 `long` 原始类型的特化版本。

## 描述

`BiConsumer<T, Long>` 也能消费一个对象和一个 64 位整数，但第二个参数每次都要装箱成 `Long`。`ObjLongConsumer<T>` 的第二个参数保持为原始类型 `long`，省掉了这层装箱开销，适合“对一个对象施加一次长整数操作”的场合，例如给对象累加字节数、时间戳或计数器。

```java
public interface ObjLongConsumer<T>
```

类型参数 `T` 是操作所作用的对象参数的类型，由使用方在赋值或传参时确定。和其他大多只做转换的函数式接口不同，`ObjLongConsumer` 的约定是**通过副作用工作**：它不返回值，调用它的目的就是把对象和 64 位整数“送进去”，由实现去修改对象、打印、累加或记录。函数式方法是 {{Jref java.util.function.ObjLongConsumer#accept}}：

```java
StringBuilder log = new StringBuilder();
ObjLongConsumer<StringBuilder> appender = (sb, value) -> sb.append("值=").append(value);
appender.accept(log, 9000000000L);
```

它在 `java.util.function` 包里还有 `double` 和 `int` 的同族接口 `ObjDoubleConsumer`、`ObjIntConsumer`，成员结构完全一样，只是第二个参数的类型不同。`ObjLongConsumer` 只有 `accept` 一个抽象方法，没有 `andThen` 之类的组合方法。传入的对象可以是 `null`，接口不会检查，是否产生 `NullPointerException` 取决于实现；`long` 参数可以是任意 64 位整数，包括 `Long.MIN_VALUE` 和 `Long.MAX_VALUE`。实现里抛出的异常会原样传给调用方。

## 示例

<!-- doctest java/util/function/ObjLongConsumer/ObjLongConsumerBasics.java#intro -->
```java
StringBuilder seen = new StringBuilder();
ObjLongConsumer<StringBuilder> appender = (sb, value) -> sb.append("值=").append(value);
appender.accept(seen, 9000000000L);
System.out.println("消费到: " + seen);
// => 消费到: 值=9000000000
```
<!-- /doctest -->

{{Members java.util.function.ObjLongConsumer}}

## 版本兼容性

{{Compat java.util.function.ObjLongConsumer}}

{{MemberCompat java.util.function.ObjLongConsumer}}

## 参见

- [`ObjDoubleConsumer`](../ObjDoubleConsumer/index.md) —— 第二个参数是 `double` 的同族接口
- [`ObjIntConsumer`](../ObjIntConsumer/index.md) —— 第二个参数是 `int` 的同族接口
- [`BiConsumer`](../BiConsumer/index.md) —— 泛型版本 `BiConsumer<T, U>`
- [`LongConsumer`](../LongConsumer/index.md) —— 只消费一个 `long` 的接口
- {{Jref java.util.function.ObjLongConsumer#accept}} —— 函数式方法，消费一个对象和一个 `long`
- [`java.util`](../../index.md) —— 上层包 `java.util`
