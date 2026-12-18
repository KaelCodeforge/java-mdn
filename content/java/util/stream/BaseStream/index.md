---
title: BaseStream
compat: java.util.stream.BaseStream
---

# BaseStream

**`BaseStream`** 是所有流类型共有的基础接口：流是一串支持顺序或并行聚合操作的元素，而 `BaseStream` 统一规定了所有流都具备的遍历、并行切换、无序声明与关闭能力。

## 描述

`BaseStream` 把「一串元素加上一串聚合操作」抽象成流管道。官方文档给的典型例子是：从一组组件中筛出红色组件、取出重量并求和：

```java
int sum = widgets.stream()
                 .filter(w -> w.getColor() == RED)
                 .mapToInt(w -> w.getWeight())
                 .sum();
```

它有两个类型参数：

- `T`：流中元素的类型；
- `S`：实现 `BaseStream` 的具体流类型本身（自引用写法 `S extends BaseStream<T, S>`）。有了它，`sequential()`、`parallel()`、`unordered()`、`onClose()` 这些返回「等价流」的方法可以直接返回具体流类型，调用方不需要强转。

常见的具体流类型 `Stream`、`IntStream`、`LongStream`、`DoubleStream` 都继承 `BaseStream`。关于流操作、流管道与并行的完整规范，见 `Stream` 与 `java.util.stream` 包的文档，它们约束所有流类型的行为。

```java
public interface BaseStream<T, S> extends AutoCloseable
```

`BaseStream` 还继承了 `AutoCloseable`：它把 `close()` 的异常签名收窄为不抛受检异常，让流可以直接用在 try-with-resources 里，离开代码块时自动执行通过 `onClose` 注册的关闭处理器。

成员按用途分组：

| 用途 | 成员 | 要点 |
|---|---|---|
| 转为迭代方式 | {{Jref java.util.stream.BaseStream#iterator}} | 返回 `Iterator<T>`，终结操作，调用后流被消费 |
| | {{Jref java.util.stream.BaseStream#spliterator}} | 返回 `Spliterator<T>`，供并行拆分遍历，终结操作 |
| 查询执行模式 | {{Jref java.util.stream.BaseStream#isParallel}} | 若执行终结操作，是否会并行执行 |
| 切换执行模式 | {{Jref java.util.stream.BaseStream#parallel}} | 返回等价的并行流，中间操作 |
| | {{Jref java.util.stream.BaseStream#sequential}} | 返回等价的顺序流，中间操作 |
| | {{Jref java.util.stream.BaseStream#unordered}} | 声明遇到顺序无关，中间操作 |
| 生命周期 | {{Jref java.util.stream.BaseStream#onClose}} | 注册关闭处理器，中间操作 |
| | {{Jref java.util.stream.BaseStream#close}} | 关闭流并触发全部关闭处理器 |

## 示例

**筛选、映射并求和**

<!-- doctest java/util/stream/BaseStream/BaseStreamJob080.java#class-overview -->
```java
List<Widget> widgets = Arrays.asList(
        new Widget(Color.RED, 3),
        new Widget(Color.BLUE, 5),
        new Widget(Color.RED, 4));
int sum = widgets.stream()
        .filter(w -> w.getColor() == Color.RED)
        .mapToInt(w -> w.getWeight())
        .sum();
System.out.println("红色组件总重 = " + sum);
// => 红色组件总重 = 7
```
<!-- /doctest -->

`widgets.stream()` 创建的是一条 `Stream<Widget>`，`filter` 保留红色组件，`mapToInt` 把每个组件映射成 `int` 重量（得到 `IntStream`），`sum` 是终结操作，一口气算出结果。

{{Members java.util.stream.BaseStream}}

## 版本兼容性

{{Compat java.util.stream.BaseStream}}

{{MemberCompat java.util.stream.BaseStream}}

## 参见

- [`java.util`](../../index.md) —— 本包及子包的总览
- [Stream](../Stream/index.md) —— 引用类型元素的主要流实现
- [IntStream](../IntStream/index.md) / [LongStream](../LongStream/index.md) / [DoubleStream](../DoubleStream/index.md) —— 基本类型特化流
- {{Jref java.lang.AutoCloseable#close}} —— `BaseStream` 继承的关闭约定
