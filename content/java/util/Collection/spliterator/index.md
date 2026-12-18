---
title: spliterator()
compat: java.util.Collection#spliterator
---

# spliterator()

```java
public Spliterator<E> spliterator()
```

## 描述

在集合的元素上创建一个 `Spliterator`（可切分迭代器），供流和并行遍历使用。

实现应当文档化该 spliterator 报告的特征值；如果 spliterator 报告了 `SIZED` 且集合没有元素，则可以不报告这些特征值。默认实现应当被那些能返回更高效 spliterator 的子类覆写。

为了保持 `stream()` 与 `parallelStream()` 预期的惰性行为，spliterator 应当具有 `IMMUTABLE` 或 `CONCURRENT` 特征，或者是**延迟绑定**（late-binding）的。如果这些都做不到，覆写的类应当说明自己关于绑定和结构干扰的策略，并把 `stream()` 与 `parallelStream()` 覆写为使用 spliterator 的 `Supplier` 来创建流，例如：

```java
Stream<E> s = StreamSupport.stream(() -> spliterator(), spliteratorCharacteristics)
```

这些要求保证了 `stream()` 和 `parallelStream()` 产生的流反映的是终止操作开始时集合的内容。默认实现从集合自身的 `Iterator` 创建一个延迟绑定的 spliterator，继承其快速失败特性，并报告 `SIZED`（此外还报告 `SUBSIZED`）。

## 返回值

返回遍历这个集合元素的 `Spliterator<E>`。默认实现创建的 spliterator 报告 `SIZED` 与 `SUBSIZED`，并继承集合迭代器的快速失败性质。

## 示例

<!-- doctest java/util/Collection/CollectionJob058.java#spliterator -->
```java
Collection<String> spList = new ArrayList<String>(Arrays.asList("a", "b", "c"));
Spliterator<String> sp = spList.spliterator();
System.out.println("estimateSize: " + sp.estimateSize());
// => estimateSize: 3
System.out.println("SIZED 特性: " + sp.hasCharacteristics(Spliterator.SIZED));
// => SIZED 特性: true
List<String> seen = new ArrayList<String>();
sp.forEachRemaining(seen::add);
System.out.println("forEachRemaining: " + seen);
// => forEachRemaining: [a, b, c]
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.Collection#spliterator}}

## 参见

- {{Jref java.util.Collection#stream}}：顺序流
- {{Jref java.util.Collection#parallelStream}}：并行流
- [`Collection`](../index.md)：这个接口的全部成员
