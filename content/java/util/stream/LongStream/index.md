---
title: LongStream
compat: java.util.stream.LongStream
---

# LongStream

**`LongStream`** 是元素为基本类型 `long` 的流：支持顺序和并行的聚合操作，是 `Stream<Long>` 的原始类型特化版本，整条管道都在 `long` 上计算，省去装箱和拆箱。

## 描述

`LongStream` 是一串 `long` 值元素组成的序列，支持顺序与并行的聚合操作。它是通用流接口 [`Stream`](../Stream/index.md) 的 `long` 原始类型特化版本：`Stream<Long>` 也能完成同样的计算，但每个元素都要装箱成 `Long` 对象、计算时再拆箱回 `long`；数值密集或数据量大的管道用 `LongStream` 更省内存、也更快。

官方给出的聚合操作示例：用 `Stream` 与 `LongStream` 计算红色小部件的总重量：

```java
long sum = widgets.stream()
                  .filter(w -> w.getColor() == RED)
                  .mapToLong(w -> w.getWeight())
                  .sum();
```

`filter` 筛选出红色部件，`mapToLong` 把对象流映射到 `LongStream`，`sum` 求和。关于流管道、流操作的完整规范以及并行性，参见 [`Stream`](../Stream/index.md) 的类文档以及 [`java.util.stream`](../index.md) 的包文档。

### 流管道与操作分类

流操作分成两类，可以任意串联组成一条管道：

- **中间操作**：返回一个新的流，惰性执行，直到终结操作启动才一起运行。
- **终结操作**：遍历流并产生结果或副作用（求和、收集、遍历等）；执行后流被消费，不能再重复使用。

本接口的成员按角色可以这样归类：

| 角色 | 成员 |
|---|---|
| 创建流（静态工厂方法） | {{Jref java.util.stream.LongStream#empty}}、{{Jref java.util.stream.LongStream#of}}、{{Jref java.util.stream.LongStream#range}}、{{Jref java.util.stream.LongStream#rangeClosed}}、{{Jref java.util.stream.LongStream#generate}}、{{Jref java.util.stream.LongStream#iterate}}、{{Jref java.util.stream.LongStream#concat}}、{{Jref java.util.stream.LongStream#builder}} |
| 中间操作 | {{Jref java.util.stream.LongStream#filter}}、{{Jref java.util.stream.LongStream#map}}、{{Jref java.util.stream.LongStream#mapToObj}}、{{Jref java.util.stream.LongStream#mapToInt}}、{{Jref java.util.stream.LongStream#mapToDouble}}、{{Jref java.util.stream.LongStream#flatMap}}、{{Jref java.util.stream.LongStream#distinct}}、{{Jref java.util.stream.LongStream#sorted}}、{{Jref java.util.stream.LongStream#peek}}、{{Jref java.util.stream.LongStream#limit}}、{{Jref java.util.stream.LongStream#skip}}、{{Jref java.util.stream.LongStream#boxed}}、{{Jref java.util.stream.LongStream#asDoubleStream}} |
| 终结操作 | {{Jref java.util.stream.LongStream#forEach}}、{{Jref java.util.stream.LongStream#forEachOrdered}}、{{Jref java.util.stream.LongStream#toArray}}、{{Jref java.util.stream.LongStream#reduce-long-LongBinaryOperator}}、{{Jref java.util.stream.LongStream#collect}}、{{Jref java.util.stream.LongStream#sum}}、{{Jref java.util.stream.LongStream#min}}、{{Jref java.util.stream.LongStream#max}}、{{Jref java.util.stream.LongStream#count}}、{{Jref java.util.stream.LongStream#average}}、{{Jref java.util.stream.LongStream#summaryStatistics}}、{{Jref java.util.stream.LongStream#anyMatch}}、{{Jref java.util.stream.LongStream#allMatch}}、{{Jref java.util.stream.LongStream#noneMatch}}、{{Jref java.util.stream.LongStream#findFirst}}、{{Jref java.util.stream.LongStream#findAny}}、{{Jref java.util.stream.LongStream#iterator}}、{{Jref java.util.stream.LongStream#spliterator}} |
| 切换执行方式 | {{Jref java.util.stream.LongStream#sequential}}、{{Jref java.util.stream.LongStream#parallel}}，以及继承自 [`BaseStream`](../BaseStream/index.md) 的 `unordered()` |

### 惰性、短路与并行

- **惰性**：`filter`、`map` 等中间操作只是记下要做的事，不会立刻运行。`LongStream.rangeClosed(1, 1_000_000).filter(n -> n % 2 == 0)` 在没有终结操作时什么都不会算；一旦接上 `count()` 或 `sum()`，整条管道才开始消费元素，并且元素是一个一个流经各级操作的，不会为每一步生成中间数组。
- **短路**：部分操作在能确定结果后就不再处理剩余元素。`limit(n)` 截断长度，`findFirst`、`findAny`、`anyMatch`、`allMatch`、`noneMatch` 拿到答案就停。无限源 `generate`、`iterate` 必须配合 `limit` 这类短路操作才能结束。
- **并行**：`parallel()` 把流切换为并行执行，`sequential()` 切回顺序执行；管道中任一中间流是并行的，整个管道就按并行执行，除非后面显式切回顺序。传给流的函数必须是非干扰（不修改数据源）且无状态的，否则并行结果不可预测；并行下 `forEach` 不保证遇到顺序，需要顺序时用 `forEachOrdered`，而 `findAny` 允许任取一个元素以换取更高并行性能。
- **消费一次**：一个流只能执行一次终结操作，再次对同一流调用终结操作会抛 `IllegalStateException`。需要重新遍历时，从数据源重新创建流。
- **关闭资源**：`LongStream` 继承了 `AutoCloseable`，只有管道持有需要释放的资源（文件、IO 通道等）时才需要用 try-with-resources；关闭结果流时，通过 `onClose` 注册的处理器会按注册的逆序执行，`concat` 得到的流关闭时会同时关闭两个输入流。

### 原始类型特化

与 `Stream<Long>` 相比，`LongStream` 提供的是 `LongPredicate`、`LongUnaryOperator`、`LongConsumer`、`LongSupplier`、`LongFunction`、`ObjLongConsumer` 等针对 `long` 的函数式接口，以及 `long[] toArray()`、`long sum()`、`OptionalLong`、`OptionalDouble`、`LongSummaryStatistics` 这些直接面向原始类型的结果类型。需要对象特性时，用 `boxed()` 转成 `Stream<Long>`，或 `mapToObj(...)` 映射成任意对象类型的流；需要浮点结果时用 `asDoubleStream()` 或 `mapToDouble(...)`。

## 示例

**筛选、映射、求和一条管道**

<!-- doctest java/util/stream/LongStream/LongStreamExtrasCore.java#class-overview -->
```java
long total = LongStream.of(10L, 20L, 30L, 40L)
        .filter(weight -> weight >= 20L)
        .map(weight -> weight * 2L)
        .sum();
System.out.println("筛选后翻倍求和 = " + total);
// => 筛选后翻倍求和 = 180
System.out.println("range(1, 5) 的元素 = " + Arrays.toString(LongStream.range(1L, 5L).toArray()));
// => range(1, 5) 的元素 = [1, 2, 3, 4]
System.out.println("rangeClosed(1, 5) 的元素 = " + Arrays.toString(LongStream.rangeClosed(1L, 5L).toArray()));
// => rangeClosed(1, 5) 的元素 = [1, 2, 3, 4, 5]
```
<!-- /doctest -->

`range(1, 5)` 是左闭右开区间 `[1, 5)`，只含 1 到 4；`rangeClosed(1, 5)` 两端都包含。

{{Members java.util.stream.LongStream}}

## 版本兼容性

下表逐行列出全部成员的兼容情况：

{{Compat java.util.stream.LongStream}}

{{MemberCompat java.util.stream.LongStream}}

## 参见

- [`Stream`](../Stream/index.md) —— 对象流，理解流管道与操作规范的通用文档
- [`IntStream`](../IntStream/index.md) / [`DoubleStream`](../DoubleStream/index.md) —— 另外两个原始类型特化流
- [`BaseStream`](../BaseStream/index.md) —— 顺序、并行切换与关闭等公共接口
- [`java.util.stream.Collectors`](../Collectors/index.md) —— 用 `boxed()` 之后配合收集器
- [`java.util`](../../index.md) —— 上层包概览
