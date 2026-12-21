---
title: trySplit()
compat: java.util.Spliterator#trySplit
---

# trySplit()

```java
public abstract Spliterator<T> trySplit()
```

## 描述

`Spliterator` 的 **`trySplit`** 尝试把元素划分成两部分：如果这个 Spliterator 可以分片，就返回一个覆盖其中一部分元素的 Spliterator，而这些元素在方法返回后不再由原来的 Spliterator 覆盖。报告了 {{Jref java.util.Spliterator#ORDERED}} 时，返回的 Spliterator 必须覆盖元素的**严格前缀**。

除非这个 Spliterator 覆盖无限多个元素，反复调用 `trySplit()` 最终必须返回 `null`。返回非 `null` 时有两个约束：

- 分片前 `estimateSize()` 报告的值，必须大于或等于分片后原 Spliterator 与返回的 Spliterator 各自的 `estimateSize()`；
- 如果这个 Spliterator 报告了 {{Jref java.util.Spliterator#SUBSIZED}}，那么分片前的 `estimateSize()` 必须等于分片后两者 `estimateSize()` 之和。

这个方法可以因任何理由返回 `null`，包括源为空、遍历已经开始后无法再分、数据结构本身限制，以及出于效率的考虑。

理想的 `trySplit` 应当不遍历元素就把元素恰好对半分，从而支撑平衡的并行计算。许多偏离理想的实现依然高效，例如对近似平衡的树只做近似切分，或对叶子节点只含一两个元素的树不再往下分；但平衡严重偏离或切分机制过于低效，通常会导致并行性能很差。

## 返回值

返回一个覆盖部分元素的 `Spliterator<T>`；如果这个 Spliterator 无法分片，返回 `null`。返回非 `null` 时，返回的 Spliterator 与原 Spliterator 覆盖的元素互不重叠，原 Spliterator 继续覆盖剩下的部分；返回 `null` 时原 Spliterator 保持不变。返回的通常是新的 Spliterator 对象，而不是原对象本身。

## 示例

<!-- doctest java/util/Spliterator/SpliteratorJob054.java#trySplit-basic -->
```java
{
List<String> source = new ArrayList<String>(Arrays.asList("a", "b", "c", "d", "e", "f"));
Spliterator<String> sp = source.spliterator();
Spliterator<String> prefix = sp.trySplit();
System.out.println("原 Spliterator 的 estimateSize() -> " + sp.estimateSize()
        + "，分出的前缀 -> " + prefix.estimateSize());
// => 原 Spliterator 的 estimateSize() -> 3，分出的前缀 -> 3
List<String> left = new ArrayList<String>();
prefix.forEachRemaining(left::add);
List<String> right = new ArrayList<String>();
sp.forEachRemaining(right::add);
System.out.println("分出的覆盖前缀 -> " + left + "，原 Spliterator 覆盖剩余 -> " + right);
// => 分出的覆盖前缀 -> [a, b, c]，原 Spliterator 覆盖剩余 -> [d, e, f]
Spliterator<String> one = new ArrayList<String>(Arrays.asList("x")).spliterator();
System.out.println("只剩一个元素时 trySplit() -> " + one.trySplit());
// => 只剩一个元素时 trySplit() -> null
Spliterator<String> empty = Spliterators.emptySpliterator();
System.out.println("空 spliterator 的 trySplit() -> " + empty.trySplit());
// => 空 spliterator 的 trySplit() -> null
}
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.Spliterator#trySplit}}

## 参见

- {{Jref java.util.Spliterator#estimateSize}}：分片前后的大小关系
- {{Jref java.util.Spliterator#SUBSIZED}}：子 Spliterator 也保持精确大小
- {{Jref java.util.Spliterator#tryAdvance}}：逐个遍历这一部分
- [`Spliterator`](../index.md)：这个接口的全部成员
