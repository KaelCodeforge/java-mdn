---
title: Consumer
compat: java.util.function.Consumer
---

# Consumer

**`Consumer<T>`** 是接收一个参数、不返回结果的函数式接口：它把「对某个值做点有副作用的事」表示成一个对象，`forEach` 里的回调就是它。

## 描述

`Consumer<T>` 表示一个接受单个输入参数、不返回结果的操作，是 Java 函数式编程里「消费」这件事的标准形状。与大多数其他函数式接口不同，`Consumer` 预期通过**副作用**来工作：它通常不产出值，而是修改外部状态、打印、记录或写入某个容器。

```java
public interface Consumer<T>
```

它是函数式接口，唯一的抽象方法（函数式方法）是 {{Jref java.util.function.Consumer#accept}}，调用它就是把值真正消费一次。类型参数 `T` 是这个操作输入参数的类型。因为只有一个抽象方法，可以直接用 lambda 表达式或方法引用创建实例，例如 `Consumer<String> toUpper = name -> upper.add(name.toUpperCase());`。`Iterable.forEach` 和 `Stream.forEach` 接收的就是 `Consumer`：对每个元素依次调用它的 `accept`。

除了抽象方法，接口还提供一个默认方法用于串联：

| 成员 | 含义 |
|---|---|
| {{Jref java.util.function.Consumer#accept}} | 对给定的参数执行本操作，没有返回值 |
| {{Jref java.util.function.Consumer#andThen}} | 返回新的 `Consumer`，先执行自己，再把同一个值交给传入的 `Consumer` |

`andThen` 返回的是**新的**组合对象，不会修改原对象；传入的 `Consumer` 为 `null` 时，调用 `andThen` 当场抛出 `NullPointerException`。只接收两个输入的类似接口是 `BiConsumer`；只产出结果、不接收输入的接口是 `Supplier`。

## 示例

<!-- doctest java/util/function/Consumer/ConsumerJob096.java#class-basics -->
```java
List<String> names = Arrays.asList("alice", "bob", "carol");
List<String> upper = new ArrayList<String>();
Consumer<String> toUpper = name -> upper.add(name.toUpperCase());
names.forEach(toUpper);
System.out.println("forEach 结果: " + upper);
// => forEach 结果: [ALICE, BOB, CAROL]
System.out.println("toUpper 是 Consumer 实例: " + (toUpper instanceof Consumer));
// => toUpper 是 Consumer 实例: true
```
<!-- /doctest -->

`names.forEach(toUpper)` 把列表的每个元素依次交给 `toUpper.accept`，大写后的结果收集到另一个列表里。

<!-- doctest java/util/function/Consumer/ConsumerJob096.java#andThen-basic -->
```java
StringBuilder order = new StringBuilder();
Consumer<String> first = value -> order.append("first(").append(value).append(") ");
Consumer<String> second = value -> order.append("second(").append(value).append(") ");
Consumer<String> third = value -> order.append("third(").append(value).append(") ");
Consumer<String> chain = first.andThen(second).andThen(third);
chain.accept("v");
System.out.println("andThen 执行顺序: " + order.toString().trim());
// => andThen 执行顺序: first(v) second(v) third(v)
first.accept("w");
System.out.println("原 Consumer 仍是单独一个: " + order.toString().trim());
// => 原 Consumer 仍是单独一个: first(v) second(v) third(v) first(w)
```
<!-- /doctest -->

`andThen` 链起来的三个操作按顺序对同一个值执行，原 `Consumer` 不受影响。

{{Members java.util.function.Consumer}}

## 版本兼容性

{{Compat java.util.function.Consumer}}

{{MemberCompat java.util.function.Consumer}}

## 参见

- [`BiConsumer`](../BiConsumer/index.md) —— 接收两个参数的消费型接口
- [`Function`](../Function/index.md) —— 接收一个参数并返回结果的函数
- [`Predicate`](../Predicate/index.md) —— 接收一个参数并返回 `boolean` 的谓词
- [`Supplier`](../Supplier/index.md) —— 不接收参数、只产出结果的接口
- [`java.util`](../../index.md) —— 上层包 `java.util`
