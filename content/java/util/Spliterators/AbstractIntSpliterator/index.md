---
title: AbstractIntSpliterator
compat: java.util.Spliterators#AbstractIntSpliterator
---

# AbstractIntSpliterator

`Spliterators` 的嵌套抽象类 **`AbstractIntSpliterator`** 是一个已经实现了 `trySplit`（支持有限并行）的 `Spliterator.OfInt` 骨架。继承它的类只需要实现 `tryAdvance(IntConsumer)`，就能直接拥有基类提供的大小估计、特征报告与切分逻辑。

## 语法

```java
public static abstract class AbstractIntSpliterator implements java.util.Spliterator$OfInt
```

## 描述

- **最小实现**：子类只需实现 `tryAdvance(IntConsumer)`。如果能提供更高性能的遍历，应当重写 `forEachRemaining(IntConsumer)`。
- **构造器**：`protected AbstractIntSpliterator(long est, int additionalCharacteristics)` 接收估计大小 `est`（不知道时传 `Long.MAX_VALUE`）和附加特征。如果 `additionalCharacteristics` 里包含 `SIZED`，这个 spliterator 会自动额外报告 `SUBSIZED`。
- **切分**：`trySplit()` 以逐步增大的批量从数据源读取 `int` 元素到数组中，返回一个由该数组支撑的子 spliterator；当估计大小不是未知值（`Long.MAX_VALUE`）时，估计大小会随切分减少。切分提供的是有限并行，不会试图把源均等地一分为二。
- **适用场景**：元素源无法或难以高效地均衡切分、但想支持一定并行时使用；这是面向 `int` 基本类型免装箱的版本。
- **替代方案**：用 `PrimitiveIterator.OfInt` 创建 spliterator（例如 `Spliterators.spliterator(PrimitiveIterator.OfInt, long, int)` 或 `spliteratorUnknownSize`）同样提供有限并行，手上已有迭代器时往往比继承本类更方便。

## 示例

**继承 `AbstractIntSpliterator` 只实现 `tryAdvance(IntConsumer)`，用基类的 `trySplit` 切分**

<!-- doctest java/util/Spliterators/SpliteratorsJob071.java#abstract-int-spliterator -->
```java
Spliterators.AbstractIntSpliterator intCounting = new IntCountingSpliterator(1, 2049);
System.out.println("estimateSize: " + intCounting.estimateSize());
// => estimateSize: 2048
System.out.println("ORDERED|SIZED|SUBSIZED: "
        + intCounting.hasCharacteristics(Spliterator.ORDERED | Spliterator.SIZED | Spliterator.SUBSIZED));
// => ORDERED|SIZED|SUBSIZED: true
Spliterator.OfInt intPrefix = intCounting.trySplit();
System.out.println("trySplit 分出: " + (intPrefix != null ? intPrefix.estimateSize() : 0)
        + "，原 spliterator 剩余估计: " + intCounting.estimateSize());
// => trySplit 分出: 1024，原 spliterator 剩余估计: 1024
final long[] intPrefixSum = {0};
final int[] intPrefixCount = {0};
intPrefix.forEachRemaining((int v) -> {
    intPrefixSum[0] += v;
    intPrefixCount[0]++;
});
final long[] intRestSum = {0};
final int[] intRestCount = {0};
intCounting.forEachRemaining((int v) -> {
    intRestSum[0] += v;
    intRestCount[0]++;
});
System.out.println("前缀: 个数 " + intPrefixCount[0] + "，总和 " + intPrefixSum[0]);
// => 前缀: 个数 1024，总和 524800
System.out.println("剩余: 个数 " + intRestCount[0] + "，总和 " + intRestSum[0]);
// => 剩余: 个数 1024，总和 1573376
```
<!-- /doctest -->

构造时传入了 `ORDERED | SIZED`，所以特征里自动带上了 `SUBSIZED`；2048 个元素的源第一次 `trySplit()` 分出 1024 个，原 spliterator 的估计大小随之减半，两者遍历结果合起来恰好是全部元素。

## 版本兼容性

{{Compat java.util.Spliterators#AbstractIntSpliterator}}

## 参见

- {{Jref java.util.Spliterators#spliterator-PrimitiveIteratorOfInt-long-int}} —— 用 `PrimitiveIterator.OfInt` 创建支持有限并行的 spliterator
- {{Jref java.util.Spliterators#AbstractSpliterator}} —— 对象类型版本
- {{Jref java.util.Spliterators#AbstractLongSpliterator}} —— `long` 基本类型特化版本
- {{Jref java.util.Spliterators#AbstractDoubleSpliterator}} —— `double` 基本类型特化版本
- [`Spliterators`](../index.md) —— 这个类型的全部成员
