---
title: LongConsumer
compat: java.util.function.LongConsumer
---

# LongConsumer

**`LongConsumer`** 是只接收一个 `long` 参数、不返回结果的函数式接口，是 `Consumer` 面向 `long` 原始类型的特化版本。

## 描述

`LongConsumer` 表示接受单个 `long` 值参数、不返回任何结果的操作，是 `Consumer` 针对 `long` 的原始类型特化。`Consumer<Long>` 也能消费长整数，但每次调用都要把 `long` 装箱成 `Long`。`LongConsumer` 的入参直接是原始类型 `long`，省掉了这层装箱开销，适合在循环、流式处理和数值统计里反复调用。

```java
public interface LongConsumer
```

和其他大多只做转换的函数式接口不同，`LongConsumer` 的约定是**通过副作用工作**：它不返回值，调用它的目的就是把值“送进去”，由实现去打印、累加、记录或转发。函数式方法是 {{Jref java.util.function.LongConsumer#accept}}：

```java
LongConsumer printer = value -> System.out.println("消费到: " + value);
printer.accept(42L);
```

它在 `java.util.function` 包里还有 `int` 和 `double` 的同族接口 `IntConsumer`、`DoubleConsumer`，成员结构完全一样，只是参数类型不同。唯一的非抽象方法是 `default` 方法 {{Jref java.util.function.LongConsumer#andThen}}：它返回一个新的 `LongConsumer`，先执行自己，再把**同一个** `long` 值交给传入的下一个消费者；两个操作按顺序执行，任一操作抛出的异常都会原样传给组合操作的调用方，如果第一个操作抛了异常，第二个不会被调用。传入 `null` 时 `andThen` 会立刻抛 `NullPointerException`。

## 示例

<!-- doctest java/util/function/LongConsumer/LongConsumerBasics.java#intro -->
```java
StringBuilder seen = new StringBuilder();
LongConsumer printer = value -> seen.append(value).append(' ');
printer.accept(42L);
printer.accept(-7L);
System.out.println("消费到: " + seen.toString().trim());
// => 消费到: 42 -7
```
<!-- /doctest -->

{{Members java.util.function.LongConsumer}}

## 版本兼容性

{{Compat java.util.function.LongConsumer}}

{{MemberCompat java.util.function.LongConsumer}}

## 参见

- [`IntConsumer`](../IntConsumer/index.md) —— 面向 `int` 的同族消费接口
- [`DoubleConsumer`](../DoubleConsumer/index.md) —— 面向 `double` 的同族消费接口
- [`LongPredicate`](../LongPredicate/index.md) —— 面向 `long` 的判断接口
- [`LongFunction`](../LongFunction/index.md) —— 面向 `long` 的转换接口
- {{Jref java.util.function.LongConsumer#accept}} —— 函数式方法，消费一个 `long`
- {{Jref java.util.function.LongConsumer#andThen}} —— 串联两个消费者
- [`java.util`](../../index.md) —— 上层包 `java.util`
