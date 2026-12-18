---
title: ObjDoubleConsumer
compat: java.util.function.ObjDoubleConsumer
---

# ObjDoubleConsumer

**`ObjDoubleConsumer<T>`** 是接收一个对象参数和一个 `double` 参数、不返回结果的函数式接口，是 `BiConsumer<T, Double>` 面向 `double` 原始类型的特化版本。

## 描述

`BiConsumer<T, Double>` 也能消费一个对象和一个浮点数，但第二个参数每次都要装箱成 `Double`。`ObjDoubleConsumer<T>` 的第二个参数保持为原始类型 `double`，省掉了这层装箱开销，适合“对一个对象施加一次浮点数值操作”的场合，例如给账户按利率累加、给条目累加权重。

```java
public interface ObjDoubleConsumer<T>
```

类型参数 `T` 是操作所作用的对象参数的类型，由使用方在赋值或传参时确定。和其他大多只做转换的函数式接口不同，`ObjDoubleConsumer` 的约定是**通过副作用工作**：它不返回值，调用它的目的就是把对象和数值“送进去”，由实现去修改对象、打印、累加或记录。函数式方法是 {{Jref java.util.function.ObjDoubleConsumer#accept}}：

```java
StringBuilder log = new StringBuilder();
ObjDoubleConsumer<StringBuilder> appender = (sb, score) -> sb.append("得分:").append(score);
appender.accept(log, 95.5);
```

它在 `java.util.function` 包里还有 `int` 和 `long` 的同族接口 `ObjIntConsumer`、`ObjLongConsumer`，成员结构完全一样，只是第二个参数的类型不同。`ObjDoubleConsumer` 只有 `accept` 一个抽象方法，没有 `andThen` 之类的组合方法。传入的对象可以是 `null`，接口不会检查，是否产生 `NullPointerException` 取决于实现；`double` 参数可以是 `NaN`、正负无穷或 `-0.0`，同样原样传给实现。实现里抛出的异常会原样传给调用方。

## 示例

<!-- doctest java/util/function/ObjDoubleConsumer/ObjDoubleConsumerBasics.java#intro -->
```java
StringBuilder seen = new StringBuilder();
ObjDoubleConsumer<StringBuilder> appender = (sb, score) -> sb.append("得分:").append(score);
appender.accept(seen, 95.5);
System.out.println("消费到: " + seen);
// => 消费到: 得分:95.5
```
<!-- /doctest -->

{{Members java.util.function.ObjDoubleConsumer}}

## 版本兼容性

{{Compat java.util.function.ObjDoubleConsumer}}

{{MemberCompat java.util.function.ObjDoubleConsumer}}

## 参见

- [`ObjIntConsumer`](../ObjIntConsumer/index.md) —— 第二个参数是 `int` 的同族接口
- [`ObjLongConsumer`](../ObjLongConsumer/index.md) —— 第二个参数是 `long` 的同族接口
- [`BiConsumer`](../BiConsumer/index.md) —— 泛型版本 `BiConsumer<T, U>`
- [`DoubleConsumer`](../DoubleConsumer/index.md) —— 只消费一个 `double` 的接口
- {{Jref java.util.function.ObjDoubleConsumer#accept}} —— 函数式方法，消费一个对象和一个 `double`
- [`java.util`](../../index.md) —— 上层包 `java.util`
