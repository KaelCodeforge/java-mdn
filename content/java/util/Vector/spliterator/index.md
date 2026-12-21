---
title: spliterator()
compat: java.util.Vector#spliterator
---

# spliterator()

```java
public Spliterator<E> spliterator()
```

## 描述

创建一个 **late-binding** 且 **fail-fast** 的 `Spliterator`，用于遍历此列表中的元素。

late-binding 指分割迭代器在首次开始遍历时才绑定到向量的当前内容，而不是在创建那一刻。它报告 `Spliterator.SIZED`、`Spliterator.SUBSIZED` 和 `Spliterator.ORDERED` 三个特征值：估计大小准确、可分割且分割后的子迭代器同样报告大小、遍历顺序就是向量下标顺序。继承实现类时应在文档里说明额外报告的特征值。`estimateSize()` 返回剩余元素数，`trySplit()` 尝试拆出一半交给并行任务（元素太少或无法拆分时返回 `null`），`tryAdvance` / `forEachRemaining` 消费元素。如果遍历期间向量被结构修改，会抛 `ConcurrentModificationException`。

## 返回值

返回 `Spliterator<E>`，每次调用都会新建一个覆盖整个向量的分割迭代器。

## 示例

<!-- doctest java/util/Vector/VectorOps.java#spliterator-basic -->
```java
Vector<String> v25 = new Vector<>(Arrays.asList("a", "b", "c", "d"));
Spliterator<String> sp = v25.spliterator();
System.out.println("SIZED: " + sp.hasCharacteristics(Spliterator.SIZED)
        + "，SUBSIZED: " + sp.hasCharacteristics(Spliterator.SUBSIZED)
        + "，ORDERED: " + sp.hasCharacteristics(Spliterator.ORDERED));
// => SIZED: true，SUBSIZED: true，ORDERED: true
System.out.println("estimateSize: " + sp.estimateSize());
// => estimateSize: 4
Spliterator<String> half = sp.trySplit();
System.out.println("前半 estimateSize: " + (half == null ? -1 : half.estimateSize()) + "，后半 estimateSize: " + sp.estimateSize());
// => 前半 estimateSize: 2，后半 estimateSize: 2
```
<!-- /doctest -->

<!-- doctest java/util/Vector/VectorOps.java#spliterator-advance -->
```java
Vector<String> v26 = new Vector<>(Arrays.asList("x", "y", "z"));
Spliterator<String> sp2 = v26.spliterator();
StringBuilder seen = new StringBuilder();
sp2.tryAdvance(s -> seen.append(s));
System.out.println("tryAdvance 一个: " + seen);
// => tryAdvance 一个: x
sp2.forEachRemaining(s -> seen.append(s));
System.out.println("forEachRemaining 后: " + seen);
// => forEachRemaining 后: xyz
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.Vector#spliterator}}

## 参见

- {{Jref java.util.Vector#iterator}} —— 单线程顺序迭代器
- {{Jref java.util.Vector#listIterator}} —— 可双向移动、可修改的列表迭代器
- {{Jref java.util.Vector#forEach}} —— 逐个消费元素的函数式写法
- [`Vector`](../index.md) —— 这个类型的全部成员
