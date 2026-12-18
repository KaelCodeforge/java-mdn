---
title: DoubleConsumer
compat: java.util.function.DoubleConsumer
---

# DoubleConsumer

**`DoubleConsumer`** 是只接收一个 `double` 参数、不返回结果的函数式接口，是 `Consumer` 面向 `double` 原始类型的特化版本。

## 描述

`Consumer<Double>` 也能消费浮点数，但每次调用都要把 `double` 装箱成 `Double`。`DoubleConsumer` 的入参直接是原始类型 `double`，省掉了这层装箱开销，适合在循环、流式处理和数值统计里反复调用。

```java
public interface DoubleConsumer
```

和其他大多只做转换的函数式接口不同，`DoubleConsumer` 的约定是**通过副作用工作**：它不返回值，调用它的目的就是把值“送进去”，由实现去打印、累加、记录或转发。函数式方法是 {{Jref java.util.function.DoubleConsumer#accept}}：

```java
DoubleConsumer printer = value -> System.out.println("消费到: " + value);
printer.accept(3.5);
```

它在 `java.util.function` 包里还有 `int` 和 `long` 的同族接口 `IntConsumer`、`LongConsumer`，成员结构完全一样，只是参数类型不同。唯一的非抽象方法是 `default` 方法 {{Jref java.util.function.DoubleConsumer#andThen}}：它返回一个新的 `DoubleConsumer`，先执行自己，再把**同一个** `double` 值交给传入的下一个消费者；两个操作按顺序执行，任一操作抛出的异常都会原样传给组合操作的调用方，如果第一个操作抛了异常，第二个不会被调用。传入 `null` 时 `andThen` 会立刻抛 `NullPointerException`。

## 示例

<!-- doctest java/util/function/DoubleConsumer/DoubleConsumerBasics.java#intro -->
```java
StringBuilder seen = new StringBuilder();
DoubleConsumer printer = value -> seen.append(value).append(' ');
printer.accept(3.5);
printer.accept(-0.25);
System.out.println("消费到: " + seen.toString().trim());
// => 消费到: 3.5 -0.25
```
<!-- /doctest -->

{{Members java.util.function.DoubleConsumer}}

## 版本兼容性

{{Compat java.util.function.DoubleConsumer}}

{{MemberCompat java.util.function.DoubleConsumer}}

## 参见

- [`IntConsumer`](../IntConsumer/index.md) —— 面向 `int` 的同族消费接口
- [`LongConsumer`](../LongConsumer/index.md) —— 面向 `long` 的同族消费接口
- [`DoublePredicate`](../DoublePredicate/index.md) —— 面向 `double` 的判断接口
- {{Jref java.util.function.DoubleConsumer#accept}} —— 函数式方法，消费一个 `double`
- {{Jref java.util.function.DoubleConsumer#andThen}} —— 串联两个消费者
- [`java.util`](../../index.md) —— 上层包 `java.util`
