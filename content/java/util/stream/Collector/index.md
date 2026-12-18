---
title: Collector
compat: java.util.stream.Collector
---

# Collector

**`Collector`** 描述一次**可变归约**（mutable reduction）：把输入元素累加进一个可变的结果容器，全部处理完后再（可选地）把容器转换成最终结果，串行流和并行流都能用。

## 描述

可变归约的典型例子包括：把元素收集进 `Collection`；用 `StringBuilder` 拼接字符串；求元素的个数、和、最小值、最大值、平均值等摘要信息；做"透视表"这类分组汇总（例如"每位卖家的最大金额交易"）。`Collectors` 类提供了大量常用可变归约的实现。

```java
public interface Collector<T, A, R>
```

类型参数含义：

- `T`：参与归约的输入元素类型；
- `A`：归约过程中可变累加类型（通常是实现细节，对外隐藏）；
- `R`：归约的最终结果类型。

一个 `Collector` 由四个函数共同描述如何把条目累加进可变容器，并可选地对结果做最终变换：

| 函数 | 作用 |
|---|---|
| {{Jref java.util.stream.Collector#supplier}} | 创建新的结果容器 |
| {{Jref java.util.stream.Collector#accumulator}} | 把一个新元素并入结果容器 |
| {{Jref java.util.stream.Collector#combiner}} | 把两个结果容器合并成一个 |
| {{Jref java.util.stream.Collector#finisher}} | 对容器做可选的最终变换，得到最终结果 |

收集器还有一组**特性**（`Characteristics`），例如 `CONCURRENT`，它们是给归约实现提供优化提示的。

串行实现会调用一次 `supplier` 创建一个容器，然后对每个输入元素调用一次 `accumulator`。并行实现会把输入划分为若干分片，为每个分片各建一个容器、各自累加，再用 `combiner` 把各部分结果合并起来。

### 恒等约束与结合性约束

为了让串行和并行得到等价结果，收集器的函数必须满足**恒等**与**结合性**两个约束。

**恒等约束**：对任意部分累加结果，把它与一个空容器合并，必须得到等价的结果。也就是说，若 `a` 是若干次 `accumulator` 和 `combiner` 调用得到的结果，则 `a` 必须等价于 `combiner.apply(a, supplier.get())`。

**结合性约束**：拆分计算不能改变结果。对任意输入元素 `t1` 和 `t2`，下面两段计算得到的结果 `r1` 和 `r2` 必须等价：

```java
A a1 = supplier.get();
accumulator.accept(a1, t1);
accumulator.accept(a1, t2);
R r1 = finisher.apply(a1);  // 不拆分的结果

A a2 = supplier.get();
accumulator.accept(a2, t1);
A a3 = supplier.get();
accumulator.accept(a3, t2);
R r2 = finisher.apply(combiner.apply(a2, a3));  // 拆分后再合并的结果
```

对没有 `UNORDERED` 特性的收集器，两个累加结果 `a1` 和 `a2` 等价是指 `finisher.apply(a1).equals(finisher.apply(a2))`。对无序收集器，等价性会放宽：仅因顺序差异导致的不相等也算等价（例如把元素收进 `List` 的无序收集器，只要两个列表包含相同的元素，就视为等价，忽略顺序）。

### 使用 Collectors 的库必须遵守的约束

基于 `Collector` 实现归约的库（如 `Stream.collect(Collector)`）必须遵守以下规则：

- 传给 `accumulator` 的第一个参数、传给 `combiner` 的两个参数、传给 `finisher` 的参数，都必须是之前某次 `supplier`、`accumulator` 或 `combiner` 调用的结果；
- 实现不应以任何方式使用这些函数返回的结果，只能把它们再次传给 `accumulator`、`combiner`、`finisher`，或返回给归约操作的调用方；
- 若某个结果被传给 `combiner` 或 `finisher`，而该函数没有返回同一个对象，则这个结果不会被再次使用；
- 结果一旦传给 `combiner` 或 `finisher`，就不会再传给 `accumulator`；
- 对非并发收集器，`supplier`、`accumulator`、`combiner` 返回的任何结果都必须**串行线程封闭**（同一时刻只被一个线程使用）。这样并行收集时收集器无需额外同步，由归约实现保证输入正确分片、分片隔离处理、累加完成后再合并；
- 对并发收集器，实现可以（但不要求）并发地执行归约：多个线程用同一个可并发修改的容器同时调用 `accumulator`，而不是在累加期间保持结果隔离。并发归约只应在收集器带 `UNORDERED` 特性、或源数据本身无序时使用。

### 用 of 工厂构造自定义收集器

除 `Collectors` 提供的预定义实现外，静态工厂 {{Jref java.util.stream.Collector#of}} 可以根据传入的函数构造收集器。例如，下面的收集器把元素收进一个 `TreeSet`：

```java
Collector<Widget, ?, TreeSet<Widget>> intoSet =
    Collector.of(TreeSet::new, TreeSet::add,
                 (left, right) -> { left.addAll(right); return left; });
```

（`Collectors.toCollection(Supplier)` 提供的就是相同的行为。）

用 `Collector` 执行归约，在语义上等价于：

```java
R container = collector.supplier().get();
for (T t : data)
    collector.accumulator().accept(container, t);
return collector.finisher().apply(container);
```

不过库可以选择把输入切开，在各分片上分别归约，再用 `combiner` 合并部分结果，从而完成并行归约。具体是变快还是变慢，取决于 `accumulator` 和 `combiner` 的相对开销。

`Collector` 设计成可**组合**的：`Collectors` 中的许多方法都接收一个收集器并返回一个新的收集器。例如，给定一个计算员工薪资总和的收集器：

```java
Collector<Employee, ?, Integer> summingSalaries
    = Collectors.summingInt(Employee::getSalary);
```

如果要按部门汇总薪资总和，可以用 `Collectors.groupingBy(Function, Collector)` 复用"薪资求和"的逻辑：

```java
Collector<Employee, ?, Map<Department, Integer>> summingSalariesByDept
    = Collectors.groupingBy(Employee::getDepartment, summingSalaries);
```

`{{Members}}` 列出的实例方法正是这四个函数与特性查询；要直接写收集器时，通常从自定义实现这四个函数或调用 `Collector.of` 开始。

{{Members java.util.stream.Collector}}

## 示例

用 `Collector.of` 拼一个基于 `StringBuilder` 的字符串拼接收集器，并与内置的 `Collectors.joining` 对照：

<!-- doctest java/util/stream/Collector/CollectorJob081.java#class-overview -->
```java
System.out.println("Collectors.joining -> " + Stream.of("a", "b", "c").collect(Collectors.joining(", ")));
// => Collectors.joining -> a, b, c
Collector<String, StringBuilder, String> overviewJoiner = makeJoiner();
System.out.println("自定义 Collector -> " + Arrays.asList("x", "y", "z").stream().collect(overviewJoiner));
// => 自定义 Collector -> xyz
System.out.println("字符总数 -> " + Stream.of("ab", "cde", "f").collect(Collectors.summingInt(String::length)));
// => 字符总数 -> 6
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.stream.Collector}}

{{MemberCompat java.util.stream.Collector}}

## 参见

- [`Collectors`](../Collectors/index.md) —— 预定义收集器工厂
- [`Stream`](../Stream/index.md) —— `collect(Collector)` 把流收成结果
- [`java.util.stream`](../index.md) —— 本包全部类型
