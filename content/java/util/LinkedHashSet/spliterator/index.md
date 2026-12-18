---
title: spliterator()
compat: java.util.LinkedHashSet#spliterator
---

# spliterator()

```java
public Spliterator<E> spliterator()
```

## 描述

在本集合的元素上创建一个**延迟绑定**且 **fail-fast** 的 `Spliterator`。

`Spliterator` 报告 `Spliterator.SIZED`（遍历前能准确估计元素个数）、`Spliterator.DISTINCT`（元素互不相同）和 `Spliterator.ORDERED`（有确定的遍历顺序）三个特征：顺序就是集合的插入顺序。实现说明：具体实现从集合的 `Iterator` 创建延迟绑定的 `Spliterator`，因此继承了集合迭代器的 fail-fast 特性，并额外报告 `Spliterator.SUBSIZED`。重写此方法的实现应当说明自己额外报告了哪些特征值。

要点：

- **延迟绑定**：调用 `spliterator()` 时并不绑定集合内容，迭代器要到第一次遍历（`tryAdvance` 或 `forEachRemaining`）时才创建；在此之前对集合的修改会被遍历看到。
- **快速失败**：迭代器创建之后，如果集合被结构性修改（增删元素），继续遍历会抛出 `ConcurrentModificationException`。
- **遍历顺序**：按插入顺序输出元素，与增强 `for` 遍历集合一致。

## 返回值

返回一个覆盖本集合元素的新 `Spliterator<E>`。它报告 `SIZED`、`DISTINCT`、`ORDERED` 特征（实现还报告 `SUBSIZED`），`estimateSize()` 与集合当时的 `size()` 一致。每次调用都返回新的实例，多个 `Spliterator` 互不影响。

## 异常

| 情况 | 抛出的异常 |
|---|---|
| 遍历开始后集合被结构性修改（fail-fast 机制） | `ConcurrentModificationException` |

## 示例

**特征值与遍历顺序**

<!-- doctest java/util/LinkedHashSet/LinkedHashSetJob096.java#spliterator-ordered -->
```java
LinkedHashSet<String> set = new LinkedHashSet<String>(Arrays.asList("c", "a", "b"));
Spliterator<String> sp = set.spliterator();
System.out.println("ORDERED=" + sp.hasCharacteristics(Spliterator.ORDERED)
        + "，DISTINCT=" + sp.hasCharacteristics(Spliterator.DISTINCT));
// => ORDERED=true，DISTINCT=true
System.out.println("SIZED=" + sp.hasCharacteristics(Spliterator.SIZED)
        + "，SUBSIZED=" + sp.hasCharacteristics(Spliterator.SUBSIZED));
// => SIZED=true，SUBSIZED=true
System.out.println("estimateSize=" + sp.estimateSize());
// => estimateSize=3
List<String> seen = new ArrayList<String>();
sp.forEachRemaining(seen::add);
System.out.println("遍历顺序: " + seen);
// => 遍历顺序: [c, a, b]
```
<!-- /doctest -->

四行输出显示它报告了 `ORDERED`、`DISTINCT`、`SIZED`、`SUBSIZED`，并且按插入顺序 `c, a, b` 遍历。

**空集合**

<!-- doctest java/util/LinkedHashSet/LinkedHashSetJob096.java#spliterator-empty -->
```java
LinkedHashSet<String> emptySet = new LinkedHashSet<String>();
Spliterator<String> emptySp = emptySet.spliterator();
System.out.println("空集合 estimateSize=" + emptySp.estimateSize());
// => 空集合 estimateSize=0
System.out.println("空集合 tryAdvance=" + emptySp.tryAdvance(s -> { }));
// => 空集合 tryAdvance=false
```
<!-- /doctest -->

**延迟绑定**

<!-- doctest java/util/LinkedHashSet/LinkedHashSetJob096.java#spliterator-late-binding -->
```java
LinkedHashSet<String> late = new LinkedHashSet<String>();
late.add("a");
Spliterator<String> lateSp = late.spliterator();
late.add("b");
System.out.println("创建后 add 的 b，estimateSize=" + lateSp.estimateSize());
// => 创建后 add 的 b，estimateSize=2
List<String> lateSeen = new ArrayList<String>();
lateSp.forEachRemaining(lateSeen::add);
System.out.println("遍历结果包含后来添加的 b: " + lateSeen);
// => 遍历结果包含后来添加的 b: [a, b]
```
<!-- /doctest -->

创建 `Spliterator` 之后、开始遍历之前才加入的 `b`，遍历时照样能看到。

**快速失败**

<!-- doctest java/util/LinkedHashSet/LinkedHashSetJob096.java#spliterator-fail-fast -->
```java
LinkedHashSet<String> failSet = new LinkedHashSet<String>(Arrays.asList("a", "b"));
Spliterator<String> failSp = failSet.spliterator();
StringBuilder first = new StringBuilder();
failSp.tryAdvance(first::append);
failSet.add("c");
try {
    failSp.forEachRemaining(s -> { });
} catch (ConcurrentModificationException e) {
    System.out.println("已取出 " + first + " 后修改集合，再遍历抛出: " + e.getClass().getSimpleName());
// => 已取出 a 后修改集合，再遍历抛出: ConcurrentModificationException
}
```
<!-- /doctest -->

先用 `tryAdvance` 取出一个元素、让遍历真正开始，再修改集合，随后的 `forEachRemaining` 就抛出了 `ConcurrentModificationException`。

## 版本兼容性

{{Compat java.util.LinkedHashSet#spliterator}}

## 参见

- {{Jref java.util.Set#iterator}} —— 普通的顺序迭代器
- {{Jref java.util.Set#size}} —— `SIZED` 特征对应的元素个数
- [`LinkedHashSet`](../index.md) —— 这个类型的全部成员
