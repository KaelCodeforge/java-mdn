---
title: AbstractDoubleSpliterator
compat: java.util.Spliterators#AbstractDoubleSpliterator
---

# AbstractDoubleSpliterator

`Spliterators` 的嵌套抽象类 **`AbstractDoubleSpliterator`** 是一个已经实现了 `trySplit`（支持有限并行）的 `Spliterator.OfDouble` 骨架。继承它的类只需要实现 `tryAdvance(DoubleConsumer)`，就能直接拥有基类提供的大小估计、特征报告与切分逻辑。

## 语法

```java
public static abstract class AbstractDoubleSpliterator implements java.util.Spliterator$OfDouble
```

## 描述

- **最小实现**：子类只需实现 `tryAdvance(DoubleConsumer)`。如果能提供更高性能的遍历，应当重写 `forEachRemaining(DoubleConsumer)`。
- **构造器**：`protected AbstractDoubleSpliterator(long est, int additionalCharacteristics)` 接收估计大小 `est`（不知道时传 `Long.MAX_VALUE`）和附加特征。如果 `additionalCharacteristics` 里包含 `SIZED`，这个 spliterator 会自动额外报告 `SUBSIZED`。
- **切分**：`trySplit()` 以逐步增大的批量从数据源读取 `double` 元素到数组中，返回一个由该数组支撑的子 spliterator；当估计大小不是未知值（`Long.MAX_VALUE`）时，估计大小会随切分减少。切分提供的是有限并行，不会试图把源均等地一分为二。
- **适用场景**：元素源无法或难以高效地均衡切分、但想支持一定并行时使用；这是面向 `double` 基本类型免装箱的版本。
- **替代方案**：用 `PrimitiveIterator.OfDouble` 创建 spliterator（例如 `Spliterators.spliterator(PrimitiveIterator.OfDouble, long, int)` 或 `spliteratorUnknownSize`）同样提供有限并行，手上已有迭代器时往往比继承本类更方便。

## 示例

**继承 `AbstractDoubleSpliterator` 只实现 `tryAdvance(DoubleConsumer)`，用基类的 `trySplit` 切分**

<!-- doctest java/util/Spliterators/SpliteratorsJob071.java#abstract-double-spliterator -->
```java
Spliterators.AbstractDoubleSpliterator doubleCounting = new DoubleCountingSpliterator(1.0, 2049.0);
System.out.println("estimateSize: " + doubleCounting.estimateSize());
// => estimateSize: 2048
System.out.println("ORDERED|SIZED|SUBSIZED: "
        + doubleCounting.hasCharacteristics(Spliterator.ORDERED | Spliterator.SIZED | Spliterator.SUBSIZED));
// => ORDERED|SIZED|SUBSIZED: true
Spliterator.OfDouble doublePrefix = doubleCounting.trySplit();
System.out.println("trySplit 分出: " + (doublePrefix != null ? doublePrefix.estimateSize() : 0)
        + "，原 spliterator 剩余估计: " + doubleCounting.estimateSize());
// => trySplit 分出: 1024，原 spliterator 剩余估计: 1024
final double[] doublePrefixSum = {0};
final int[] doublePrefixCount = {0};
doublePrefix.forEachRemaining((double v) -> {
    doublePrefixSum[0] += v;
    doublePrefixCount[0]++;
});
final double[] doubleRestSum = {0};
final int[] doubleRestCount = {0};
doubleCounting.forEachRemaining((double v) -> {
    doubleRestSum[0] += v;
    doubleRestCount[0]++;
});
System.out.println("前缀: 个数 " + doublePrefixCount[0] + "，总和 " + (long) doublePrefixSum[0]);
// => 前缀: 个数 1024，总和 524800
System.out.println("剩余: 个数 " + doubleRestCount[0] + "，总和 " + (long) doubleRestSum[0]);
// => 剩余: 个数 1024，总和 1573376
```
<!-- /doctest -->

构造时传入了 `ORDERED | SIZED`，所以特征里自动带上了 `SUBSIZED`；2048 个元素的源第一次 `trySplit()` 分出 1024 个，原 spliterator 的估计大小随之减半，两者遍历结果合起来恰好是全部元素。

## 版本兼容性

{{Compat java.util.Spliterators#AbstractDoubleSpliterator}}

## 参见

- {{Jref java.util.Spliterators#spliterator-PrimitiveIteratorOfDouble-long-int}} —— 用 `PrimitiveIterator.OfDouble` 创建支持有限并行的 spliterator
- {{Jref java.util.Spliterators#AbstractSpliterator}} —— 对象类型版本
- {{Jref java.util.Spliterators#AbstractIntSpliterator}} —— `int` 基本类型特化版本
- {{Jref java.util.Spliterators#AbstractLongSpliterator}} —— `long` 基本类型特化版本
- [`Spliterators`](../index.md) —— 这个类型的全部成员
