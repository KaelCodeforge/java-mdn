---
title: spliteratorUnknownSize()
compat: java.util.Spliterators#spliteratorUnknownSize
---

# spliteratorUnknownSize()

```java
public static Spliterator<T> spliteratorUnknownSize(java.util.Iterator<? extends T> iterator, int characteristics)
public static Spliterator.OfDouble spliteratorUnknownSize(java.util.PrimitiveIterator.OfDouble iterator, int characteristics)
public static Spliterator.OfInt spliteratorUnknownSize(java.util.PrimitiveIterator.OfInt iterator, int characteristics)
public static Spliterator.OfLong spliteratorUnknownSize(java.util.PrimitiveIterator.OfLong iterator, int characteristics)
```

## 描述

`Spliterators` 的 **`spliteratorUnknownSize`** 以给定的 `Iterator`、`PrimitiveIterator.OfInt`、`OfLong` 或 `OfDouble` 为元素源创建 spliterator，但不提供初始大小估计：`estimateSize()` 返回 `Long.MAX_VALUE`。

它和 `spliterator(Iterator, long, int)` 的区别只在「知不知道元素个数」：数据源大小未知或不便事先数出来时用这个。返回的 spliterator 不是延迟绑定的，继承迭代器的 fail-fast 特性，并实现 `trySplit` 以支持有限并行；传入的 `SIZED` 与 `SUBSIZED` 特征会被忽略，不会报告。

遍历应通过返回的 spliterator 完成；如果在 spliterator 返回后继续操作原迭代器，切分与遍历行为未定义。

## 参数

<dl class="api-list">
<dt><code>iterator</code></dt>
<dd>作为数据源的迭代器：对象版本接受 <code>Iterator&lt;? extends T&gt;</code>，基本类型版本分别接受 <code>PrimitiveIterator.OfInt</code>、<code>PrimitiveIterator.OfLong</code>、<code>PrimitiveIterator.OfDouble</code>。</dd>
<dt><code>characteristics</code></dt>
<dd>spliterator 要报告的特征位集合（如 <code>ORDERED</code>、<code>DISTINCT</code>）。其中 <code>SIZED</code> 与 <code>SUBSIZED</code> 即使传入也会被忽略，因为大小未知。</dd>
</dl>

## 返回值

返回一个新的 spliterator：对象 `Iterator` 重载返回 `Spliterator<T>`，`PrimitiveIterator.OfInt`、`OfLong`、`OfDouble` 重载分别返回 `Spliterator.OfInt`、`Spliterator.OfLong`、`Spliterator.OfDouble`。初始大小估计为 `Long.MAX_VALUE`，且不会报告 `SIZED` 特征。

## 异常

| 情况 | 抛出的异常 |
|---|---|
| `iterator` 为 `null` | `NullPointerException` |

## 示例

**对象迭代器：大小未知、`SIZED` 被忽略**

<!-- doctest java/util/Spliterators/SpliteratorsJob071.java#spliterator-unknown-size -->
```java
List<String> unkList = Arrays.asList("p", "q", "r");
Spliterator<String> unknown = Spliterators.spliteratorUnknownSize(unkList.iterator(),
        Spliterator.ORDERED | Spliterator.SIZED);
System.out.println("estimateSize: " + unknown.estimateSize());
// => estimateSize: 9223372036854775807
System.out.println("报告 SIZED: " + unknown.hasCharacteristics(Spliterator.SIZED)
        + "，报告 ORDERED: " + unknown.hasCharacteristics(Spliterator.ORDERED));
// => 报告 SIZED: false，报告 ORDERED: true
final StringBuilder unkSeen = new StringBuilder();
unknown.forEachRemaining(v -> unkSeen.append(v).append(','));
System.out.println("遍历结果: " + unkSeen);
// => 遍历结果: p,q,r,
try {
    Spliterators.spliteratorUnknownSize((Iterator<String>) null, 0);
} catch (NullPointerException e) {
    System.out.println("null iterator 抛 " + e.getClass().getSimpleName());
// => null iterator 抛 NullPointerException
}
```
<!-- /doctest -->

**基本类型迭代器：`OfInt`、`OfLong`、`OfDouble`**

<!-- doctest java/util/Spliterators/SpliteratorsJob071.java#spliterator-unknown-size-primitive -->
```java
Spliterator.OfInt unkInt = Spliterators.spliteratorUnknownSize(IntStream.range(1, 4).iterator(),
        Spliterator.ORDERED | Spliterator.SIZED);
System.out.println("OfInt estimateSize: " + unkInt.estimateSize()
        + "，SIZED: " + unkInt.hasCharacteristics(Spliterator.SIZED));
// => OfInt estimateSize: 9223372036854775807，SIZED: false
final StringBuilder unkIntSeen = new StringBuilder();
unkInt.forEachRemaining((int v) -> unkIntSeen.append(v).append(' '));
System.out.println("OfInt 遍历: " + unkIntSeen);
// => OfInt 遍历: 1 2 3 
Spliterator.OfLong unkLong = Spliterators.spliteratorUnknownSize(LongStream.of(7L, 8L).iterator(),
        Spliterator.ORDERED);
System.out.println("OfLong estimateSize: " + unkLong.estimateSize());
// => OfLong estimateSize: 9223372036854775807
final StringBuilder unkLongSeen = new StringBuilder();
unkLong.forEachRemaining((long v) -> unkLongSeen.append(v).append(' '));
System.out.println("OfLong 遍历: " + unkLongSeen);
// => OfLong 遍历: 7 8 
Spliterator.OfDouble unkDouble = Spliterators.spliteratorUnknownSize(DoubleStream.of(0.5, 1.5).iterator(),
        Spliterator.ORDERED);
System.out.println("OfDouble estimateSize: " + unkDouble.estimateSize());
// => OfDouble estimateSize: 9223372036854775807
final StringBuilder unkDoubleSeen = new StringBuilder();
unkDouble.forEachRemaining((double v) -> unkDoubleSeen.append(v).append(' '));
System.out.println("OfDouble 遍历: " + unkDoubleSeen);
// => OfDouble 遍历: 0.5 1.5 
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.Spliterators#spliteratorUnknownSize-Iterator-int, java.util.Spliterators#spliteratorUnknownSize-PrimitiveIteratorOfDouble-int, java.util.Spliterators#spliteratorUnknownSize-PrimitiveIteratorOfInt-int, java.util.Spliterators#spliteratorUnknownSize-PrimitiveIteratorOfLong-int}}

## 参见

- {{Jref java.util.Spliterators#spliterator-Iterator-long-int}} —— 已知元素个数时的对应重载
- {{Jref java.util.Spliterators#iterator}} —— 把 spliterator 包回迭代器
- [`Spliterator`](../../Spliterator/) —— 大小估计与特征的含义
- [`Spliterators`](../index.md) —— 这个类型的全部成员
