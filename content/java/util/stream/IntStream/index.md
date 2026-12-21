---
title: IntStream
compat: java.util.stream.IntStream
---

# IntStream

**`IntStream`** 是元素为原始 `int` 的流，是 `Stream<Integer>` 面向 `int` 的原始类型特化：支持顺序与并行的聚合操作，整条管道里都不需要把 `int` 装箱成 `Integer`。

## 描述

官方定义：`IntStream` 是原始 `int` 值元素的序列，支持顺序和并行的聚合操作，是 `Stream` 的 `int` 原始类型特化。`Stream` 上的 `filter`、`map`、`reduce`、`collect` 等操作在这里都有对应版本，只是元素类型固定为 `int`，函数式接口换成了 `IntPredicate`、`IntUnaryOperator`、`IntConsumer`、`IntFunction` 等原始类型特化。

```java
public interface IntStream extends java.util.stream.BaseStream<java.lang.Integer, java.util.stream.IntStream>
```

把对象流里的元素经过 `mapToInt` 提取出 `int` 字段、再对这些 `int` 做聚合，是最常见的用法。官方文档里的例子是计算红色控件的重量总和：

```java
int sum = widgets.stream()
                 .filter(w -> w.getColor() == RED)
                 .mapToInt(w -> w.getWeight())
                 .sum();
```

用 `IntStream` 代替 `Stream<Integer>` 的好处是整条管道都在原始 `int` 上运算，省掉了每个元素的装箱和拆箱，也避免了 `Integer` 缓存之外的临时对象。流管道、操作分类（中间操作、终端操作）、短路与并行等更完整的规范，参见 [`Stream`](../Stream/index.md) 的类文档和 `java.util.stream` 包文档。

### 创建流

`IntStream` 提供了一组静态工厂方法：

| 方法 | 作用 |
|---|---|
| {{Jref java.util.stream.IntStream#of}} | 由若干 `int` 值创建流 |
| {{Jref java.util.stream.IntStream#range}} | `[startInclusive, endExclusive)` 的连续整数，步长 1 |
| {{Jref java.util.stream.IntStream#rangeClosed}} | `[startInclusive, endInclusive]` 的连续整数，步长 1 |
| {{Jref java.util.stream.IntStream#empty}} | 空流 |
| {{Jref java.util.stream.IntStream#builder}} | 通过 `Builder` 逐个添加元素 |
| {{Jref java.util.stream.IntStream#generate}} | 由 `IntSupplier` 生成的无限无序流 |
| {{Jref java.util.stream.IntStream#iterate}} | 由 seed 和函数迭代产生的无限有序流 |
| {{Jref java.util.stream.IntStream#concat}} | 延迟拼接两个流 |

### 中间操作与终端操作

中间操作返回新的流、延迟执行，可以任意串联：

| 方法 | 作用 |
|---|---|
| {{Jref java.util.stream.IntStream#filter}} | 只保留满足谓词的元素 |
| {{Jref java.util.stream.IntStream#map}} | 一对一地变换每个元素 |
| {{Jref java.util.stream.IntStream#flatMap}} | 把每个元素展开成一个流再摊平 |
| {{Jref java.util.stream.IntStream#mapToObj}} / {{Jref java.util.stream.IntStream#mapToLong}} / {{Jref java.util.stream.IntStream#mapToDouble}} | 映射为对象流、`LongStream`、`DoubleStream` |
| {{Jref java.util.stream.IntStream#distinct}} | 去重 |
| {{Jref java.util.stream.IntStream#sorted}} | 排序 |
| {{Jref java.util.stream.IntStream#peek}} | 元素经过时顺带执行动作，主要用于调试 |
| {{Jref java.util.stream.IntStream#limit}} / {{Jref java.util.stream.IntStream#skip}} | 截断长度、跳过开头若干元素 |
| {{Jref java.util.stream.IntStream#boxed}} / {{Jref java.util.stream.IntStream#asLongStream}} / {{Jref java.util.stream.IntStream#asDoubleStream}} | 转换为 `Stream<Integer>`、`LongStream`、`DoubleStream` |

终端操作消费流并产生结果，执行后流不能再被使用：

| 方法 | 作用 |
|---|---|
| {{Jref java.util.stream.IntStream#sum}} | 求和 |
| {{Jref java.util.stream.IntStream#min}} / {{Jref java.util.stream.IntStream#max}} / {{Jref java.util.stream.IntStream#average}} | 最小值、最大值、平均值 |
| {{Jref java.util.stream.IntStream#count}} / {{Jref java.util.stream.IntStream#summaryStatistics}} | 计数；一次算出多种统计量 |
| {{Jref java.util.stream.IntStream#reduce}} | 用二元运算把元素归约成一个值 |
| {{Jref java.util.stream.IntStream#collect}} | 可变归约，收集到可变容器 |
| {{Jref java.util.stream.IntStream#toArray}} | 收集到 `int[]` |
| {{Jref java.util.stream.IntStream#forEach}} / {{Jref java.util.stream.IntStream#forEachOrdered}} | 对每个元素执行动作 |
| {{Jref java.util.stream.IntStream#findFirst}} / {{Jref java.util.stream.IntStream#findAny}} | 取出第一个或任意一个元素，返回 `OptionalInt` |
| {{Jref java.util.stream.IntStream#allMatch}} / {{Jref java.util.stream.IntStream#anyMatch}} / {{Jref java.util.stream.IntStream#noneMatch}} | 短路判断是否全部、存在、没有元素匹配 |
| {{Jref java.util.stream.IntStream#iterator}} / {{Jref java.util.stream.IntStream#spliterator}} | 取得迭代器或分隔器，自行遍历 |

### 顺序与并行

`IntStream` 同样继承自 `BaseStream`，可以通过 `sequential()` 和 `parallel()` 在顺序与并行模式之间切换。并行流适合元素多、每个元素计算量大且操作无状态的场景；大多数日常聚合用顺序流就足够，而且结果更容易预测。短路操作（`findFirst`、`anyMatch`、`limit` 等）与无限流配合使用时，要确保能及时终止。

### 原始类型的好处

数值流避免了装箱：

<!-- doctest java/util/stream/IntStream/IntStreamJob023.java#class-boxing -->
```java
int primitiveSum = IntStream.of(1, 2, 3, 4).sum();
List<Integer> boxed = IntStream.of(1, 2, 3, 4).boxed().collect(Collectors.toList());
System.out.println("原始 int 求和: " + primitiveSum + "，boxed 列表: " + boxed);
// => 原始 int 求和: 10，boxed 列表: [1, 2, 3, 4]
```
<!-- /doctest -->

`boxed()` 之后回到 `Stream<Integer>`，可以配合 `Collectors` 收集成集合；但只在需要对象语义时才做这一步。

## 示例

**过滤、映射与聚合**

<!-- doctest java/util/stream/IntStream/IntStreamJob023.java#class-pipeline -->
```java
int oddSquareSum = IntStream.rangeClosed(1, 5)
        .filter(n -> n % 2 == 1)
        .map(n -> n * n)
        .sum();
System.out.println("1..5 奇数平方和: " + oddSquareSum);
// => 1..5 奇数平方和: 35
```
<!-- /doctest -->

**中间操作串联**

<!-- doctest java/util/stream/IntStream/IntStreamJob023.java#class-intermediate-terminal -->
```java
int[] pipeline = IntStream.of(5, 3, 8, 1, 9)
        .filter(n -> n > 2)
        .sorted()
        .limit(3)
        .toArray();
System.out.println("filter -> sorted -> limit: " + Arrays.toString(pipeline));
// => filter -> sorted -> limit: [3, 5, 8]
```
<!-- /doctest -->

`filter`、`sorted`、`limit` 都是中间操作，直到调用终端操作 `toArray()` 才真正执行。

**并行流**

<!-- doctest java/util/stream/IntStream/IntStreamJob023.java#class-parallel -->
```java
long evenCount = IntStream.range(0, 1000).parallel().filter(n -> n % 2 == 0).count();
System.out.println("parallel count: " + evenCount);
// => parallel count: 500
```
<!-- /doctest -->

`parallel()` 让聚合操作在多个线程上分段计算，再由流的框架合并结果；`filter` 与 `count` 在这个例子里不需要额外的同步。

{{Members java.util.stream.IntStream}}

## 版本兼容性

{{Compat java.util.stream.IntStream}}

{{MemberCompat java.util.stream.IntStream}}

## 参见

- [`Stream`](../Stream/index.md)：对象流，`IntStream` 的泛型版本
- [`LongStream`](../LongStream/index.md)：`long` 原始类型流
- [`DoubleStream`](../DoubleStream/index.md)：`double` 原始类型流
- `java.util.stream`：本包所属的包
- [`IntSummaryStatistics`](../../IntSummaryStatistics/index.md)：`summaryStatistics()` 返回的统计类
