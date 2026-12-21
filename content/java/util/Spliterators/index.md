---
title: Spliterators
compat: java.util.Spliterators
---

# Spliterators

**`Spliterators`** 是操作和创建 `Spliterator` 及其基本类型特化（`Spliterator.OfInt`、`Spliterator.OfLong`、`Spliterator.OfDouble`）的静态工具类：提供空 spliterator、数组/集合/迭代器的适配、`Spliterator` 与 `Iterator` 的互转，以及四个便于自定义实现的抽象基类。

## 描述

```java
public final class Spliterators
```

`Spliterators` 提供用于操作或创建 `Spliterator` 实例及其基本类型特化 `Spliterator.OfInt`、`Spliterator.OfLong`、`Spliterator.OfDouble` 实例的静态类与方法。它是 `final` 类、构造器私有，全部成员都是静态的，不能 `new`。成员按用途分为五组：

| 用途 | 成员 | 一句话 |
|---|---|---|
| 空 spliterator | {{Jref java.util.Spliterators#emptySpliterator}}、{{Jref java.util.Spliterators#emptyIntSpliterator}}、{{Jref java.util.Spliterators#emptyLongSpliterator}}、{{Jref java.util.Spliterators#emptyDoubleSpliterator}} | 不含任何元素的 spliterator，大小估计为 0，遍历立即结束 |
| 数组适配 | {{Jref java.util.Spliterators#spliterator}} 的数组重载 | 把对象数组或 `int`、`long`、`double` 数组（或其一段区间）包装成 `Spliterator` |
| 集合与迭代器适配 | {{Jref java.util.Spliterators#spliterator}} 的集合/迭代器重载、{{Jref java.util.Spliterators#spliteratorUnknownSize}} | 以 `Collection`、`Iterator` 或 `PrimitiveIterator` 为数据源 |
| 转成迭代器 | {{Jref java.util.Spliterators#iterator}} | 把 `Spliterator` 包成 `Iterator` 或 `PrimitiveIterator` |
| 自定义实现的基类 | {{Jref java.util.Spliterators#AbstractSpliterator}}、{{Jref java.util.Spliterators#AbstractIntSpliterator}}、{{Jref java.util.Spliterators#AbstractLongSpliterator}}、{{Jref java.util.Spliterators#AbstractDoubleSpliterator}} | 只需实现 `tryAdvance`，基类提供有限并行的 `trySplit` 与大小估计 |

相比直接使用 `Arrays.spliterator` 或 `Collection.spliterator`，这里的适配方法允许调用方自行指定特征集合（`characteristics`）和初始大小估计：

- **数组重载**：返回的 spliterator 总是报告 `SIZED` 与 `SUBSIZED`，再加上调用方给出的附加特征（常见的是 `IMMUTABLE`、`ORDERED`）。数组在遍历期间不应被修改。
- **集合、已知大小迭代器的重载**：除非传入 `CONCURRENT`，否则也会额外报告 `SIZED` 与 `SUBSIZED`。从 `Collection` 创建的是延迟绑定的，从已知大小的 `Iterator` 创建的不是延迟绑定的；两者都继承数据源的 fail-fast 特性，并通过 `trySplit` 支持有限并行。迭代期间如果继续操作原迭代器，或初始大小与实际元素数不符，切分与遍历行为未定义。
- **未知大小的重载**（`spliteratorUnknownSize`）：没有初始大小估计，`estimateSize()` 返回 `Long.MAX_VALUE`，传入的 `SIZED` 与 `SUBSIZED` 会被忽略。
- **`iterator`**：把 `Spliterator` 反向包成迭代器，遍历应通过返回的迭代器完成；返回之后如果继续操作原 spliterator，遍历行为未定义。

如果元素源无法或难以高效地均衡切分，可以继承四个 `Abstract*Spliterator` 之一：只需实现 `tryAdvance`，基类就提供了支持有限并行的 `trySplit`。另一种替代方案是直接用迭代器创建 spliterator（`spliterator(Iterator, long, int)` 或 `spliteratorUnknownSize`），尤其是手上已经有一个现成的迭代器时。

## 示例

**从集合创建 spliterator，再转成迭代器遍历**

<!-- doctest java/util/Spliterators/SpliteratorsJob071.java#overview -->
```java
List<String> overviewList = Arrays.asList("a", "b", "c");
Spliterator<String> overviewSp = Spliterators.spliterator(overviewList, Spliterator.ORDERED);
System.out.println("从集合创建: estimateSize=" + overviewSp.estimateSize()
        + "，ORDERED=" + overviewSp.hasCharacteristics(Spliterator.ORDERED));
// => 从集合创建: estimateSize=3，ORDERED=true
List<String> overviewSeen = new ArrayList<String>();
Spliterators.iterator(overviewSp).forEachRemaining(overviewSeen::add);
System.out.println("经 Spliterators.iterator 遍历: " + overviewSeen);
// => 经 Spliterators.iterator 遍历: [a, b, c]
```
<!-- /doctest -->

## 成员一览

{{Members java.util.Spliterators}}

## 版本兼容性

{{Compat java.util.Spliterators}}

{{MemberCompat java.util.Spliterators}}

## 参见

- [`Spliterator`](../Spliterator/index.md) —— 这里所有工厂方法的产物类型及其特征、切分协议
- [`Arrays`](../Arrays/index.md) —— 数组转 spliterator / 流的常用入口
- [`java.util`](../index.md) —— 本包全部类型
