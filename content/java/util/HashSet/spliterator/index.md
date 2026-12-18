---
title: spliterator()
compat: java.util.HashSet#spliterator
---

# spliterator()

```java
public Spliterator<E> spliterator()
```

## 描述

在此集合的元素上创建一个**延迟绑定**且 **fail-fast** 的 `Spliterator`。

它报告 `Spliterator.SIZED`（遍历前能准确估计元素个数）与 `Spliterator.DISTINCT`（元素互不相同）两个特征，供并行流等人群按特征优化遍历策略。延迟绑定意味着绑定发生在第一次遍历时：创建 `spliterator` 之后、开始遍历之前对集合做的修改，会在遍历结果中体现出来。fail-fast 与类文档的描述一致：开始绑定之后如果集合被结构性修改，遍历可能抛出 `ConcurrentModificationException`。重写此方法的实现应当说明自己额外报告了哪些特征值。

## 返回值

返回 `Spliterator<E>`：覆盖集合全部元素的拆分迭代器；每次调用返回一个新的实例，其 `estimateSize()` 与集合大小一致。

## 示例

<!-- doctest java/util/HashSet/HashSetJob072.java#spliterator -->
```java
HashSet<String> splSet = new HashSet<String>(Arrays.asList("a", "b", "c"));
Spliterator<String> sp = splSet.spliterator();
System.out.println("报告 SIZED: " + sp.hasCharacteristics(Spliterator.SIZED));
// => 报告 SIZED: true
System.out.println("报告 DISTINCT: " + sp.hasCharacteristics(Spliterator.DISTINCT));
// => 报告 DISTINCT: true
System.out.println("estimateSize 等于 size: " + (sp.estimateSize() == splSet.size()));
// => estimateSize 等于 size: true
List<String> collected = new ArrayList<String>();
sp.forEachRemaining(collected::add);
java.util.Collections.sort(collected);
System.out.println("遍历得到(排序后): " + collected);
// => 遍历得到(排序后): [a, b, c]
```
<!-- /doctest -->

**延迟绑定**

<!-- doctest java/util/HashSet/HashSetJob072.java#spliterator-late-binding -->
```java
HashSet<String> late = new HashSet<String>();
late.add("a");
Spliterator<String> lateSp = late.spliterator();
late.add("b");
System.out.println("创建后再 add 的 b，遍历前 estimateSize 已是 " + lateSp.estimateSize());
// => 创建后再 add 的 b，遍历前 estimateSize 已是 2
List<String> lateCollected = new ArrayList<String>();
lateSp.forEachRemaining(lateCollected::add);
java.util.Collections.sort(lateCollected);
System.out.println("创建后再 add 的 b 也能被遍历到: " + lateCollected);
// => 创建后再 add 的 b 也能被遍历到: [a, b]
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.HashSet#spliterator}}

## 参见

- {{Jref java.util.HashSet#iterator}}：普通的顺序迭代器
- {{Jref java.util.HashSet#size}}：`SIZED` 特征对应的元素个数
- [`HashSet`](../index.md)：这个类型的全部成员
