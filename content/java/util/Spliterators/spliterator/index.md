---
title: spliterator()
compat: java.util.Spliterators#spliterator
---

# spliterator()

```java
public static Spliterator<T> spliterator(java.util.Collection<? extends T> collection, int characteristics)
public static Spliterator<T> spliterator(java.util.Iterator<? extends T> iterator, long size, int characteristics)
public static Spliterator<T> spliterator(Object[] array, int additionalCharacteristics)
public static Spliterator<T> spliterator(Object[] array, int fromIndex, int toIndex, int additionalCharacteristics)
public static Spliterator.OfDouble spliterator(java.util.PrimitiveIterator.OfDouble iterator, long size, int characteristics)
public static Spliterator.OfInt spliterator(java.util.PrimitiveIterator.OfInt iterator, long size, int characteristics)
public static Spliterator.OfLong spliterator(java.util.PrimitiveIterator.OfLong iterator, long size, int characteristics)
public static Spliterator.OfDouble spliterator(double[] array, int additionalCharacteristics)
public static Spliterator.OfDouble spliterator(double[] array, int fromIndex, int toIndex, int additionalCharacteristics)
public static Spliterator.OfInt spliterator(int[] array, int additionalCharacteristics)
public static Spliterator.OfInt spliterator(int[] array, int fromIndex, int toIndex, int additionalCharacteristics)
public static Spliterator.OfLong spliterator(long[] array, int additionalCharacteristics)
public static Spliterator.OfLong spliterator(long[] array, int fromIndex, int toIndex, int additionalCharacteristics)
```

## 描述

`Spliterators` 的 **`spliterator`** 是把已有的数据源（`Collection`、`Iterator`、`PrimitiveIterator`、对象数组或基本类型数组）适配成 `Spliterator` 的工厂方法族，共 13 个重载；调用方可以同时指定 spliterator 要报告的特征集合，数组重载还可以只覆盖一段区间。

它们可以分成三类：

| 数据源 | 重载 | 是否延迟绑定 | 大小与特征 |
|---|---|---|---|
| 集合 | `Collection<? extends T>` + `characteristics` | 延迟绑定，继承集合迭代器的 fail-fast 特性 | 以 `Collection.size()` 作为初始大小；除非传入 `CONCURRENT`，否则额外报告 `SIZED`、`SUBSIZED` |
| 迭代器 | `Iterator<? extends T>` 或 `PrimitiveIterator` + `size` + `characteristics` | 非延迟绑定，继承迭代器的 fail-fast 特性 | 以 `size` 作为初始 `estimateSize`；除非传入 `CONCURRENT`，否则额外报告 `SIZED`、`SUBSIZED` |
| 数组 | `Object[]`、`int[]`、`long[]`、`double[]`（全数组或 `fromIndex` 到 `toIndex` 区间） | 直接覆盖数组 | 总是报告 `SIZED`、`SUBSIZED`，再加上 `additionalCharacteristics` |

各类重载都通过 `trySplit` 支持有限并行。迭代器作为数据源时，遍历应通过返回的 spliterator 完成：如果在 spliterator 返回后继续操作原迭代器，或者报告的大小 `size` 与数据源实际元素数不相等，切分与遍历行为未定义。

数组重载是给「把元素分段存在数组里的 spliterator 实现」提供的便利方法，需要精细控制特征时使用；如果只是把整个数组变成 spliterator，通常直接用 `Arrays.spliterator` 更方便，它返回的 spliterator 报告 `SIZED`、`SUBSIZED`、`IMMUTABLE` 与 `ORDERED`。数组在遍历期间应假定不被修改。

## 参数

<dl class="api-list">
<dt><code>collection</code></dt>
<dd>作为数据源的集合。spliterator 延迟到首次遍历、首次切分或首次查询大小时才通过它的 <code>iterator()</code> 绑定；大小取 <code>size()</code>。</dd>
<dt><code>characteristics</code></dt>
<dd>集合/迭代器重载要报告的特征位集合（如 <code>ORDERED</code>、<code>DISTINCT</code>）。未传 <code>CONCURRENT</code> 时会自动补上 <code>SIZED</code> 与 <code>SUBSIZED</code>。</dd>
<dt><code>iterator</code></dt>
<dd>作为数据源的迭代器，可以是对象 <code>Iterator</code>，也可以是 <code>PrimitiveIterator.OfInt</code>、<code>OfLong</code>、<code>OfDouble</code>。</dd>
<dt><code>size</code></dt>
<dd>迭代器数据源的初始大小估计，作为返回的 spliterator 报告的 <code>estimateSize()</code>，并会被当作源的实际元素个数。</dd>
<dt><code>array</code></dt>
<dd>作为数据源的数组（对象数组或 <code>int</code>、<code>long</code>、<code>double</code> 数组），假定在遍历期间不被修改。</dd>
<dt><code>fromIndex</code></dt>
<dd>区间重载要覆盖的最小下标（包含）。</dd>
<dt><code>toIndex</code></dt>
<dd>区间重载要覆盖的「最大下标加一」（不包含），即区间为 <code>[fromIndex, toIndex)</code>。</dd>
<dt><code>additionalCharacteristics</code></dt>
<dd>数组重载在总是报告的 <code>SIZED</code> 与 <code>SUBSIZED</code> 之外附加的特征，常见的有 <code>IMMUTABLE</code> 与 <code>ORDERED</code>。</dd>
</dl>

## 返回值

返回一个新的 spliterator：

- 集合与对象 `Iterator` 重载返回 `Spliterator<T>`；
- `PrimitiveIterator.OfInt`、`OfLong`、`OfDouble` 重载分别返回 `Spliterator.OfInt`、`Spliterator.OfLong`、`Spliterator.OfDouble`；
- `Object[]` 重载返回 `Spliterator<T>`，`int[]`、`long[]`、`double[]` 重载分别返回 `Spliterator.OfInt`、`Spliterator.OfLong`、`Spliterator.OfDouble`。

数组重载返回的 spliterator 的 `estimateSize()` 等于覆盖的元素个数（全数组时是数组长度，区间版是 `toIndex - fromIndex`）；集合与已知大小迭代器重载的初始大小分别是 `Collection.size()` 与传入的 `size`。

## 异常

| 情况 | 抛出的异常 |
|---|---|
| `collection`、`iterator` 或 `array` 为 `null` | `NullPointerException` |
| 区间重载中 `fromIndex` 为负、`toIndex` 小于 `fromIndex`，或 `toIndex` 大于数组长度 | `ArrayIndexOutOfBoundsException` |

## 示例

**从集合创建：延迟绑定、自动补 `SIZED`，以及 `CONCURRENT` 的影响**

<!-- doctest java/util/Spliterators/SpliteratorsJob071.java#spliterator-collection -->
```java
List<String> col = new ArrayList<String>(Arrays.asList("x", "y", "z"));
Spliterator<String> fromCollection = Spliterators.spliterator(col, Spliterator.ORDERED);
System.out.println("estimateSize: " + fromCollection.estimateSize());
// => estimateSize: 3
System.out.println("ORDERED|SIZED|SUBSIZED: "
        + fromCollection.hasCharacteristics(Spliterator.ORDERED | Spliterator.SIZED | Spliterator.SUBSIZED));
// => ORDERED|SIZED|SUBSIZED: true
final StringBuilder colSeen = new StringBuilder();
fromCollection.forEachRemaining(v -> colSeen.append(v).append(','));
System.out.println("遍历结果: " + colSeen);
// => 遍历结果: x,y,z,
Spliterator<String> concurrent = Spliterators.spliterator(col, Spliterator.CONCURRENT);
System.out.println("传 CONCURRENT 后报告 SIZED: " + concurrent.hasCharacteristics(Spliterator.SIZED)
        + "，报告 CONCURRENT: " + concurrent.hasCharacteristics(Spliterator.CONCURRENT));
// => 传 CONCURRENT 后报告 SIZED: false，报告 CONCURRENT: true
try {
    Spliterators.spliterator((Collection<String>) null, Spliterator.ORDERED);
} catch (NullPointerException e) {
    System.out.println("null collection 抛 " + e.getClass().getSimpleName());
// => null collection 抛 NullPointerException
}
```
<!-- /doctest -->

**从已知大小的 `Iterator` 创建**

<!-- doctest java/util/Spliterators/SpliteratorsJob071.java#spliterator-iterator -->
```java
List<String> iterList = Arrays.asList("a", "b", "c");
Spliterator<String> fromIterator = Spliterators.spliterator(iterList.iterator(), iterList.size(),
        Spliterator.ORDERED);
System.out.println("estimateSize: " + fromIterator.estimateSize());
// => estimateSize: 3
System.out.println("ORDERED|SIZED|SUBSIZED: "
        + fromIterator.hasCharacteristics(Spliterator.ORDERED | Spliterator.SIZED | Spliterator.SUBSIZED));
// => ORDERED|SIZED|SUBSIZED: true
final StringBuilder iterSeen = new StringBuilder();
fromIterator.forEachRemaining(v -> iterSeen.append(v).append(','));
System.out.println("遍历结果: " + iterSeen);
// => 遍历结果: a,b,c,
try {
    Spliterators.spliterator((Iterator<String>) null, 0L, Spliterator.ORDERED);
} catch (NullPointerException e) {
    System.out.println("null iterator 抛 " + e.getClass().getSimpleName());
// => null iterator 抛 NullPointerException
}
```
<!-- /doctest -->

**从基本类型迭代器创建**

<!-- doctest java/util/Spliterators/SpliteratorsJob071.java#spliterator-primitive-iterator -->
```java
Spliterator.OfInt fromPi = Spliterators.spliterator(IntStream.range(1, 4).iterator(), 3L, Spliterator.ORDERED);
System.out.println("OfInt estimateSize: " + fromPi.estimateSize());
// => OfInt estimateSize: 3
final StringBuilder piSeen = new StringBuilder();
fromPi.forEachRemaining((int v) -> piSeen.append(v).append(' '));
System.out.println("OfInt 遍历结果: " + piSeen);
// => OfInt 遍历结果: 1 2 3 
Spliterator.OfLong fromPl = Spliterators.spliterator(LongStream.of(5L, 6L).iterator(), 2L, Spliterator.ORDERED);
System.out.println("OfLong estimateSize: " + fromPl.estimateSize());
// => OfLong estimateSize: 2
final StringBuilder plSeen = new StringBuilder();
fromPl.forEachRemaining((long v) -> plSeen.append(v).append(' '));
System.out.println("OfLong 遍历结果: " + plSeen);
// => OfLong 遍历结果: 5 6 
Spliterator.OfDouble fromPd = Spliterators.spliterator(DoubleStream.of(1.5, 2.5).iterator(), 2L,
        Spliterator.ORDERED);
System.out.println("OfDouble estimateSize: " + fromPd.estimateSize());
// => OfDouble estimateSize: 2
final StringBuilder pdSeen = new StringBuilder();
fromPd.forEachRemaining((double v) -> pdSeen.append(v).append(' '));
System.out.println("OfDouble 遍历结果: " + pdSeen);
// => OfDouble 遍历结果: 1.5 2.5 
```
<!-- /doctest -->

**从对象数组创建**

<!-- doctest java/util/Spliterators/SpliteratorsJob071.java#spliterator-array -->
```java
String[] arr = {"red", "green", "blue"};
Spliterator<String> fromArray = Spliterators.spliterator(arr, Spliterator.IMMUTABLE | Spliterator.ORDERED);
System.out.println("estimateSize: " + fromArray.estimateSize());
// => estimateSize: 3
System.out.println("ORDERED|IMMUTABLE|SIZED|SUBSIZED: " + fromArray.hasCharacteristics(
        Spliterator.ORDERED | Spliterator.IMMUTABLE | Spliterator.SIZED | Spliterator.SUBSIZED));
// => ORDERED|IMMUTABLE|SIZED|SUBSIZED: true
final StringBuilder arrSeen = new StringBuilder();
fromArray.forEachRemaining(v -> arrSeen.append(v).append(','));
System.out.println("遍历结果: " + arrSeen);
// => 遍历结果: red,green,blue,
try {
    Spliterators.spliterator((String[]) null, 0);
} catch (NullPointerException e) {
    System.out.println("null array 抛 " + e.getClass().getSimpleName());
// => null array 抛 NullPointerException
}
```
<!-- /doctest -->

**从对象数组的区间创建，以及非法区间的异常**

<!-- doctest java/util/Spliterators/SpliteratorsJob071.java#spliterator-array-range -->
```java
String[] rangeArr = {"zero", "one", "two", "three"};
Spliterator<String> range = Spliterators.spliterator(rangeArr, 1, 3, Spliterator.ORDERED);
System.out.println("estimateSize: " + range.estimateSize());
// => estimateSize: 2
final StringBuilder rangeSeen = new StringBuilder();
range.forEachRemaining(v -> rangeSeen.append(v).append(','));
System.out.println("遍历区间 [1, 3): " + rangeSeen);
// => 遍历区间 [1, 3): one,two,
try {
    Spliterators.spliterator(rangeArr, -1, 3, Spliterator.ORDERED);
} catch (ArrayIndexOutOfBoundsException e) {
    System.out.println("fromIndex 为负抛 " + e.getClass().getSimpleName());
// => fromIndex 为负抛 ArrayIndexOutOfBoundsException
}
try {
    Spliterators.spliterator(rangeArr, 3, 2, Spliterator.ORDERED);
} catch (ArrayIndexOutOfBoundsException e) {
    System.out.println("toIndex 小于 fromIndex 抛 " + e.getClass().getSimpleName());
// => toIndex 小于 fromIndex 抛 ArrayIndexOutOfBoundsException
}
try {
    Spliterators.spliterator(rangeArr, 0, 5, Spliterator.ORDERED);
} catch (ArrayIndexOutOfBoundsException e) {
    System.out.println("toIndex 超过数组长度抛 " + e.getClass().getSimpleName());
// => toIndex 超过数组长度抛 ArrayIndexOutOfBoundsException
}
```
<!-- /doctest -->

**从 `int`、`long`、`double` 数组及其区间创建**

<!-- doctest java/util/Spliterators/SpliteratorsJob071.java#spliterator-array-primitive -->
```java
Spliterator.OfInt ints = Spliterators.spliterator(new int[]{10, 20, 30}, Spliterator.ORDERED);
System.out.println("OfInt estimateSize: " + ints.estimateSize());
// => OfInt estimateSize: 3
final StringBuilder intsSeen = new StringBuilder();
ints.forEachRemaining((int v) -> intsSeen.append(v).append(' '));
System.out.println("OfInt 遍历: " + intsSeen);
// => OfInt 遍历: 10 20 30 
Spliterator.OfLong longs = Spliterators.spliterator(new long[]{100L, 200L}, Spliterator.ORDERED);
System.out.println("OfLong estimateSize: " + longs.estimateSize());
// => OfLong estimateSize: 2
final StringBuilder longsSeen = new StringBuilder();
longs.forEachRemaining((long v) -> longsSeen.append(v).append(' '));
System.out.println("OfLong 遍历: " + longsSeen);
// => OfLong 遍历: 100 200 
Spliterator.OfDouble doubles = Spliterators.spliterator(new double[]{1.5, 2.5}, Spliterator.ORDERED);
System.out.println("OfDouble estimateSize: " + doubles.estimateSize());
// => OfDouble estimateSize: 2
final StringBuilder doublesSeen = new StringBuilder();
doubles.forEachRemaining((double v) -> doublesSeen.append(v).append(' '));
System.out.println("OfDouble 遍历: " + doublesSeen);
// => OfDouble 遍历: 1.5 2.5 
```
<!-- /doctest -->

<!-- doctest java/util/Spliterators/SpliteratorsJob071.java#spliterator-array-primitive-range -->
```java
Spliterator.OfInt intRange = Spliterators.spliterator(new int[]{1, 2, 3, 4}, 1, 3, Spliterator.ORDERED);
System.out.println("OfInt 区间 estimateSize: " + intRange.estimateSize());
// => OfInt 区间 estimateSize: 2
final StringBuilder intRangeSeen = new StringBuilder();
intRange.forEachRemaining((int v) -> intRangeSeen.append(v).append(' '));
System.out.println("OfInt 区间遍历: " + intRangeSeen);
// => OfInt 区间遍历: 2 3 
Spliterator.OfLong longRange = Spliterators.spliterator(new long[]{10L, 20L, 30L, 40L}, 1, 3, Spliterator.ORDERED);
System.out.println("OfLong 区间 estimateSize: " + longRange.estimateSize());
// => OfLong 区间 estimateSize: 2
final StringBuilder longRangeSeen = new StringBuilder();
longRange.forEachRemaining((long v) -> longRangeSeen.append(v).append(' '));
System.out.println("OfLong 区间遍历: " + longRangeSeen);
// => OfLong 区间遍历: 20 30 
Spliterator.OfDouble doubleRange = Spliterators.spliterator(new double[]{0.5, 1.5, 2.5, 3.5}, 1, 3,
        Spliterator.ORDERED);
System.out.println("OfDouble 区间 estimateSize: " + doubleRange.estimateSize());
// => OfDouble 区间 estimateSize: 2
final StringBuilder doubleRangeSeen = new StringBuilder();
doubleRange.forEachRemaining((double v) -> doubleRangeSeen.append(v).append(' '));
System.out.println("OfDouble 区间遍历: " + doubleRangeSeen);
// => OfDouble 区间遍历: 1.5 2.5 
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.Spliterators#spliterator-Collection-int, java.util.Spliterators#spliterator-Iterator-long-int, java.util.Spliterators#spliterator-Object-int, java.util.Spliterators#spliterator-Object-int-int-int, java.util.Spliterators#spliterator-PrimitiveIteratorOfDouble-long-int, java.util.Spliterators#spliterator-PrimitiveIteratorOfInt-long-int, java.util.Spliterators#spliterator-PrimitiveIteratorOfLong-long-int, java.util.Spliterators#spliterator-double-int, java.util.Spliterators#spliterator-double-int-int-int, java.util.Spliterators#spliterator-int-int, java.util.Spliterators#spliterator-int-int-int-int, java.util.Spliterators#spliterator-long-int, java.util.Spliterators#spliterator-long-int-int-int}}

## 参见

- {{Jref java.util.Spliterators#spliteratorUnknownSize}} —— 数据源大小未知时的同类工厂
- {{Jref java.util.Spliterators#iterator}} —— 反方向：把 spliterator 包回迭代器
- {{Jref java.util.Arrays#spliterator}} —— 数组转 spliterator 的常用入口
- [`Spliterators`](../index.md) —— 这个类型的全部成员
