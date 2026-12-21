---
title: Stream
compat: java.util.stream.Stream
---

# Stream

**`Stream`** 是支持顺序与并行聚合操作的元素序列：源数据不直接修改，而是把过滤、映射、归约等操作声明式地串成一条**流管道**，由终结操作触发惰性求值。

## 描述

`Stream` 是一组元素组成的序列，支持顺序和并行的聚合操作。类型参数 `T` 是流元素的类型。类文档用 `Stream` 与 `IntStream` 配合给出一个例子：

```java
int sum = widgets.stream()
                 .filter(w -> w.getColor() == RED)
                 .mapToInt(w -> w.getWeight())
                 .sum();
```

这里 `widgets` 是一个 `Collection<Widget>`：通过 `Collection.stream()` 创建 `Widget` 对象流，`filter` 过滤出红色部件，`mapToInt` 把它转换成表示重量的 `int` 流，最后 `sum()` 求和得到总重量。

除了表示对象引用的 `Stream`，还有原始类型特化版本 `IntStream`、`LongStream` 和 `DoubleStream`；它们统称为流，并遵循这里描述的全部特征与限制。

### 流管道与操作分类

要完成一次计算，把若干流操作组合成一条**流管道**（stream pipeline）。一条管道由三部分组成：

- **源**（source）：数组、集合、生成器函数、I/O 通道等；
- **零个或多个中间操作**（intermediate operation）：把一条流变换成另一条流，例如 `filter`；
- **一个终结操作**（terminal operation）：产生结果或副作用，例如 `count` 或 `forEach`。

流是**惰性**的：对源数据的计算只在终结操作启动时才执行，而且只在需要时消费源元素。

本接口的成员按角色可以这样归类：

| 角色 | 成员 |
|---|---|
| 创建流（静态工厂方法） | {{Jref java.util.stream.Stream#empty}}、{{Jref java.util.stream.Stream#of}}、{{Jref java.util.stream.Stream#iterate}}、{{Jref java.util.stream.Stream#generate}}、{{Jref java.util.stream.Stream#concat}}、{{Jref java.util.stream.Stream#builder}} |
| 中间操作 | {{Jref java.util.stream.Stream#filter}}、{{Jref java.util.stream.Stream#map}}、{{Jref java.util.stream.Stream#mapToInt}}、{{Jref java.util.stream.Stream#mapToLong}}、{{Jref java.util.stream.Stream#mapToDouble}}、{{Jref java.util.stream.Stream#flatMap}}、{{Jref java.util.stream.Stream#flatMapToInt}}、{{Jref java.util.stream.Stream#flatMapToLong}}、{{Jref java.util.stream.Stream#flatMapToDouble}}、{{Jref java.util.stream.Stream#distinct}}、{{Jref java.util.stream.Stream#sorted}}、{{Jref java.util.stream.Stream#peek}}、{{Jref java.util.stream.Stream#limit}}、{{Jref java.util.stream.Stream#skip}} |
| 终结操作 | {{Jref java.util.stream.Stream#forEach}}、{{Jref java.util.stream.Stream#forEachOrdered}}、{{Jref java.util.stream.Stream#toArray}}、{{Jref java.util.stream.Stream#reduce}}、{{Jref java.util.stream.Stream#collect}}、{{Jref java.util.stream.Stream#min}}、{{Jref java.util.stream.Stream#max}}、{{Jref java.util.stream.Stream#count}}、{{Jref java.util.stream.Stream#anyMatch}}、{{Jref java.util.stream.Stream#allMatch}}、{{Jref java.util.stream.Stream#noneMatch}}、{{Jref java.util.stream.Stream#findFirst}}、{{Jref java.util.stream.Stream#findAny}} |
| 执行方式与资源（继承自 `BaseStream`） | {{Jref java.util.stream.BaseStream#iterator}}、{{Jref java.util.stream.BaseStream#spliterator}}、{{Jref java.util.stream.BaseStream#sequential}}、{{Jref java.util.stream.BaseStream#parallel}}、{{Jref java.util.stream.BaseStream#isParallel}}、{{Jref java.util.stream.BaseStream#unordered}}、{{Jref java.util.stream.BaseStream#onClose}}、{{Jref java.util.stream.BaseStream#close}} |

### 与集合的区别

集合与流有一些表面上的相似之处，但目标不同。集合主要关注对元素的高效管理与访问；流则不提供直接访问或操作元素的手段，而是声明式地描述它的源以及将在源上聚合执行的计算。如果现有的流操作无法满足需求，可以用 `iterator()` 和 `spliterator()` 进行受控的遍历。

像上面的 `widgets` 例子那样，流管道可以看作对源的一次**查询**。除非源是专门为并发修改设计的（例如 `ConcurrentHashMap`），否则在查询过程中修改流的源可能产生不可预测或错误的行为。

### 行为参数

大多数流操作接受描述用户指定行为的参数，例如例子中传给 `mapToInt` 的 lambda `w -> w.getWeight()`。为保证行为正确，这些**行为参数**：

- 必须是非干扰的（non-interfering）：不修改流的源；
- 在大多数情况下必须是无状态的（stateless）：结果不依赖可能在管道执行期间改变的状态。

这类参数总是函数式接口（例如 `Function`）的实例，通常是 lambda 表达式或方法引用；除非另有说明，这些参数都不能为 `null`。

### 惰性、短路与并行

- **惰性**：中间操作只记录要做的变换，不立刻运行；源元素逐个流经各级操作，不会为每一步生成中间集合。
- **短路**：部分操作在能确定结果后就不再处理剩余元素，例如 `limit`、`findFirst`、`findAny`、`anyMatch`、`allMatch`、`noneMatch`。无限源 `generate`、`iterate` 必须配合这类操作才能结束。
- **并行**：流管道的执行方式可以是顺序的，也可以是并行的，这是流本身的一个属性。流创建时就带有初始选择（例如 `Collection.stream()` 创建顺序流，`Collection.parallelStream()` 创建并行流）；可以用 `sequential()` 或 `parallel()` 修改，用 `isParallel()` 查询。

### 只能操作一次

一条流只应当被操作一次（调用一次中间操作或终结操作）。这排除了「分叉」的流，即同一个源供给两条或更多管道，以及对同一条流进行多次遍历。如果实现检测到流被重用，可能抛出 `IllegalStateException`；不过有些流操作可能返回接收者本身而不是新流对象，因此并非所有情况都能检测到重用。

### 关闭资源

流有 `close()` 方法并实现了 `AutoCloseable`，但几乎所有的流实例在使用后都不需要关闭。通常只有源是 I/O 通道的流（例如 `Files.lines(Path, Charset)` 返回的流）才需要关闭；大多数流由集合、数组或生成函数支撑，不需要特殊的资源管理。需要关闭的流可以声明在 try-with-resources 语句中。

### 原始类型特化

`Stream` 是对象引用的流，`IntStream`、`LongStream`、`DoubleStream` 分别是基本类型 `int`、`long`、`double` 的流。对象流需要原始类型结果时用 `mapToInt`、`mapToLong`、`mapToDouble` 或 `flatMapToInt`、`flatMapToLong`、`flatMapToDouble` 转换，避免每个元素的装箱与拆箱开销。

## 示例

**过滤、映射、归约组成一条管道**

<!-- doctest java/util/stream/Stream/StreamJob033.java#class-overview -->
```java
long redCount = Stream.of("red", "blue", "red")
        .filter(color -> "red".equals(color))
        .count();
System.out.println("红色水果数量 = " + redCount);
// => 红色水果数量 = 2
int totalLength = Stream.of("a", "bb", "ccc").mapToInt(String::length).sum();
System.out.println("字符串长度总和 = " + totalLength);
// => 字符串长度总和 = 6
List<String> upper = Stream.of("one", "two").map(String::toUpperCase).collect(Collectors.toList());
System.out.println("转大写 = " + upper);
// => 转大写 = [ONE, TWO]
```
<!-- /doctest -->

`filter`、`map` 只是搭建管道，直到 `count`、`sum`、`collect` 这类终结操作被调用时才真正执行。流一旦被终结操作消费就不能再用，需要再次计算时从源重新创建流。

{{Members java.util.stream.Stream}}

## 版本兼容性

下表逐行列出全部成员的兼容情况：

{{Compat java.util.stream.Stream}}

{{MemberCompat java.util.stream.Stream}}

## 参见

- [`IntStream`](../IntStream/index.md)：`int` 原始类型流
- [`LongStream`](../LongStream/index.md)：`long` 原始类型流
- [`DoubleStream`](../DoubleStream/index.md)：`double` 原始类型流
- [`BaseStream`](../BaseStream/index.md)：顺序、并行切换与关闭等公共接口
- [`Collectors`](../Collectors/index.md)：配合 `collect` 使用的收集器
- [`java.util`](../../index.md)：上层包概览
