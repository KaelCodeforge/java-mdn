---
title: characteristics()
compat: java.util.Spliterator#characteristics
---

# characteristics()

```java
public abstract int characteristics()
```

## 描述

`Spliterator` 的 **`characteristics`** 返回这个 Spliterator 及其元素的一组特征，用 {{Jref java.util.Spliterator#ORDERED}}、{{Jref java.util.Spliterator#DISTINCT}}、{{Jref java.util.Spliterator#SORTED}}、{{Jref java.util.Spliterator#SIZED}}、{{Jref java.util.Spliterator#NONNULL}}、{{Jref java.util.Spliterator#IMMUTABLE}}、{{Jref java.util.Spliterator#CONCURRENT}}、{{Jref java.util.Spliterator#SUBSIZED}} 这些常量按位或（OR）组合而成的整数表示。

在调用 `trySplit()` 之前或两次 `trySplit()` 之间，对同一个 Spliterator 重复调用 `characteristics()` 应当总是返回相同的结果。如果一个 Spliterator 报告的特征集合自相矛盾（无论单次调用返回的集合本身矛盾，还是多次调用之间不一致），那么基于它的任何计算都没有保证。

分片前的特征可能与分片后不同：具体例子可以参考 `SIZED`、`SUBSIZED` 和 `CONCURRENT` 这几个特征值的说明（例如顶层 Spliterator 报告 `CONCURRENT` 时，其子 Spliterator 可能报告 `SIZED`）。

## 返回值

返回 `int`，是特征常量的按位或组合；没有任何特征时为 `0`。每个特征位用 `(c & Spliterator.ORDERED) != 0` 之类的方式检查，更常用的写法是直接调用 `hasCharacteristics`。返回值是快照式的整数，调用不影响遍历状态。

## 示例

<!-- doctest java/util/Spliterator/SpliteratorJob054.java#characteristics-basic -->
```java
{
Spliterator<String> listSp = new ArrayList<String>(Arrays.asList("a", "b")).spliterator();
int c = listSp.characteristics();
System.out.println("ArrayList 含 ORDERED -> " + ((c & Spliterator.ORDERED) != 0));
// => ArrayList 含 ORDERED -> true
System.out.println("ArrayList 含 SIZED -> " + ((c & Spliterator.SIZED) != 0));
// => ArrayList 含 SIZED -> true
System.out.println("ArrayList 含 SUBSIZED -> " + ((c & Spliterator.SUBSIZED) != 0));
// => ArrayList 含 SUBSIZED -> true
System.out.println("ArrayList 含 DISTINCT -> " + ((c & Spliterator.DISTINCT) != 0));
// => ArrayList 含 DISTINCT -> false
System.out.println("重复调用结果一致 -> " + (listSp.characteristics() == c));
// => 重复调用结果一致 -> true
TreeSet<String> set = new TreeSet<String>(Arrays.asList("b", "a"));
Spliterator<String> setSp = set.spliterator();
System.out.println("TreeSet 同时含 ORDERED/DISTINCT/SORTED/SIZED -> "
        + setSp.hasCharacteristics(Spliterator.ORDERED | Spliterator.DISTINCT | Spliterator.SORTED | Spliterator.SIZED));
// => TreeSet 同时含 ORDERED/DISTINCT/SORTED/SIZED -> true
}
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.Spliterator#characteristics}}

## 参见

- {{Jref java.util.Spliterator#hasCharacteristics}}：一次检查多个特征是否全部存在
- {{Jref java.util.Spliterator#getExactSizeIfKnown}}：依据 `SIZED` 特征给出大小
- {{Jref java.util.Spliterator#getComparator}}：依据 `SORTED` 特征给出比较器
- [`Spliterator`](../index.md)：这个接口的全部成员
