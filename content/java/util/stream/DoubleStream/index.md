---
title: DoubleStream
compat: java.util.stream.DoubleStream
---

# DoubleStream

**`DoubleStream` 是一串 `double` 原始值元素，支持顺序与并行的聚合操作，是 `Stream` 的 `double` 原始类型特化。**

```java
public interface DoubleStream extends java.util.stream.BaseStream<java.lang.Double, java.util.stream.DoubleStream>
```

## 描述

`DoubleStream` 是 `Stream` 的 `double` 原始类型特化：元素以 `double` 原始值的形式在流水线中传递，省去了逐个装箱成 `Double` 的开销。和所有流一样，它由数据源、零个或多个**中间操作**（返回流本身，惰性求值，不立即执行）以及一个**终结操作**（产生结果或副作用，并消费流）组成一条流水线；每条流只能被消费一次。

官方给出的典型聚合操作示例是对一组红色控件求权重之和：

```java
double sum = widgets.stream()
                    .filter(w -> w.getColor() == RED)
                    .mapToDouble(w -> w.getWeight())
                    .sum();
```

其中 `widgets.stream()` 得到 `Stream<Widget>`，`mapToDouble` 把它转换成 `DoubleStream`，最后由 `sum` 终结。关于流、流操作、流流水线和并行性的完整规范，见 `Stream` 的类文档与 `java.util.stream` 的包文档。

### 创建流

- 静态工厂：`empty()`、`of(double...)`、`builder()`（配合嵌套接口 `Builder`）、`generate(DoubleSupplier)`、`iterate(double, DoubleUnaryOperator)`、`concat(DoubleStream, DoubleStream)`；
- 从其它流映射而来：`Stream.mapToDouble`、`LongStream.mapToDouble`、`LongStream.asDoubleStream`、`IntStream.mapToDouble`；
- 从数组：`Arrays.stream(double[])`，或直接 `DoubleStream.of(double[])`。

### 中间操作与终结操作

中间操作是惰性的，常见的包括 `filter`、`map`、`flatMap`、`distinct`、`sorted`、`peek`、`limit`、`skip`、`boxed`、`mapToInt`、`mapToLong`、`mapToObj`，以及切换执行模式的 `parallel`、`sequential`。终结操作包括 `forEach`、`forEachOrdered`、`reduce`、`collect`、`sum`、`min`、`max`、`count`、`average`、`summaryStatistics`、`anyMatch`、`allMatch`、`noneMatch`、`findFirst`、`findAny`、`toArray`、`iterator`、`spliterator`。

### 数值语义与并行

- `distinct` 和 `sorted` 按 `Double.compare(double, double)` 比较元素：所有 `NaN` 互相相等，而 `0.0` 与 `-0.0` 视为不同的值；
- `sum`、`average` 等遵循浮点运算规则：出现 `NaN` 时结果传播为 `NaN`，`average` 可能依赖元素顺序，按绝对值递增顺序排列通常更精确；
- 调用 `parallel()` 后终结操作会以并行方式执行，但 `forEach` 不保证遇到顺序，需要顺序时用 `forEachOrdered`，或保持顺序流；
- 流在关闭时会执行通过 `onClose` 注册的关闭处理程序，需要释放资源的流水线可以用 `try`-with-resources 管理。

## 示例

下面演示由 `filter`、`map` 与 `sum` 组成的流水线，以及并行流的创建：

<!-- doctest java/util/stream/DoubleStream/DoubleStreamJob026.java#class-pipeline-basic -->
```java
double sum = DoubleStream.of(1.5, 2.5, 3.5, 4.5)
        .filter(w -> w > 2.0)
        .map(w -> w * 2)
        .sum();
System.out.println("过滤后翻倍求和: " + sum);
// => 过滤后翻倍求和: 21.0
System.out.println("元素个数: " + DoubleStream.of(1.5, 2.5, 3.5).count());
// => 元素个数: 3
System.out.println("stream().parallel() 后 isParallel: " + DoubleStream.of(1.5, 2.5).parallel().isParallel());
// => stream().parallel() 后 isParallel: true
```
<!-- /doctest -->

{{Members java.util.stream.DoubleStream}}

## 版本兼容性

下表列出本类型及其全部成员的版本情况：

{{Compat java.util.stream.DoubleStream}}

{{MemberCompat java.util.stream.DoubleStream}}

## 参见

- [`Stream`](../Stream/index.md) —— 引用类型元素的流，`DoubleStream` 是它的 `double` 原始类型特化
- [`LongStream`](../LongStream/index.md) —— `long` 原始类型流
- [`IntStream`](../IntStream/index.md) —— `int` 原始类型流
- [`DoubleSummaryStatistics`](../../DoubleSummaryStatistics/index.md) —— `summaryStatistics` 返回的统计对象
- [`Arrays`](../../Arrays/index.md) —— `Arrays.stream(double[])` 也能创建 `DoubleStream`
