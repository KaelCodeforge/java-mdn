---
title: AbstractSpliterator
compat: java.util.Spliterators#AbstractSpliterator
---

# AbstractSpliterator

`Spliterators` 的嵌套抽象类 **`AbstractSpliterator<T>`** 是一个已经实现了 `trySplit`（支持有限并行）的 `Spliterator<T>` 骨架。继承它的类只需要实现 `tryAdvance`，就能直接拥有基类提供的大小估计、特征报告与切分逻辑。

## 语法

```java
public static abstract class AbstractSpliterator<T> implements java.util.Spliterator<T>
```

## 描述

- **最小实现**：子类只需实现 `tryAdvance(Consumer)`。如果它能提供比逐个 `tryAdvance` 更高效的遍历，应当重写 `forEachRemaining(Consumer)`。
- **构造器**：`protected AbstractSpliterator(long est, int additionalCharacteristics)` 接收估计大小 `est`（不知道时传 `Long.MAX_VALUE`）和附加特征。如果 `additionalCharacteristics` 里包含 `SIZED`，这个 spliterator 会自动额外报告 `SUBSIZED`。
- **切分**：`trySplit()` 以逐步增大的批量从数据源读取元素到数组中，返回一个由该数组支撑的子 spliterator；当 `estimateSize()` 不是未知值（`Long.MAX_VALUE`）时，估计大小会随切分减少。这种切分提供的是有限并行（切分次数与元素数的平方根同阶），不会试图把源均等地一分为二。
- **适用场景**：元素源无法或难以高效地均衡切分、但又想支持一定的并行时，这个类是有用的辅助工具。
- **替代方案**：用迭代器创建 spliterator（例如 `Spliterators.spliterator(Iterator, long, int)` 或 `spliteratorUnknownSize`）同样能提供有限并行，手上已有迭代器时往往比继承本类更方便。

## 示例

**继承 `AbstractSpliterator` 只实现 `tryAdvance`，用基类的 `trySplit` 切分**

<!-- doctest java/util/Spliterators/SpliteratorsJob071.java#abstract-spliterator -->
```java
Spliterators.AbstractSpliterator<Integer> counting = new CountingSpliterator(1, 2049);
System.out.println("estimateSize: " + counting.estimateSize());
// => estimateSize: 2048
System.out.println("ORDERED|SIZED|SUBSIZED: "
        + counting.hasCharacteristics(Spliterator.ORDERED | Spliterator.SIZED | Spliterator.SUBSIZED));
// => ORDERED|SIZED|SUBSIZED: true
Spliterator<Integer> countingPrefix = counting.trySplit();
System.out.println("trySplit 分出: " + (countingPrefix != null ? countingPrefix.estimateSize() : 0)
        + "，原 spliterator 剩余估计: " + counting.estimateSize());
// => trySplit 分出: 1024，原 spliterator 剩余估计: 1024
final long[] countingPrefixSum = {0};
final int[] countingPrefixCount = {0};
countingPrefix.forEachRemaining(v -> {
    countingPrefixSum[0] += v;
    countingPrefixCount[0]++;
});
final long[] countingRestSum = {0};
final int[] countingRestCount = {0};
counting.forEachRemaining(v -> {
    countingRestSum[0] += v;
    countingRestCount[0]++;
});
System.out.println("前缀: 个数 " + countingPrefixCount[0] + "，总和 " + countingPrefixSum[0]);
// => 前缀: 个数 1024，总和 524800
System.out.println("剩余: 个数 " + countingRestCount[0] + "，总和 " + countingRestSum[0]);
// => 剩余: 个数 1024，总和 1573376
```
<!-- /doctest -->

构造时传入了 `ORDERED | SIZED`，所以特征里自动带上了 `SUBSIZED`；2048 个元素的源第一次 `trySplit()` 分出 1024 个，原 spliterator 的估计大小随之减半，两者遍历结果合起来恰好是全部元素。

## 版本兼容性

{{Compat java.util.Spliterators#AbstractSpliterator}}

## 参见

- {{Jref java.util.Spliterators#spliterator-Iterator-long-int}} —— 用迭代器创建支持有限并行的 spliterator
- {{Jref java.util.Spliterators#AbstractIntSpliterator}} —— `int` 基本类型特化版本
- {{Jref java.util.Spliterators#AbstractLongSpliterator}} —— `long` 基本类型特化版本
- {{Jref java.util.Spliterators#AbstractDoubleSpliterator}} —— `double` 基本类型特化版本
- [`Spliterators`](../index.md) —— 这个类型的全部成员
