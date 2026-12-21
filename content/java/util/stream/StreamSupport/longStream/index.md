---
title: longStream()
compat: java.util.stream.StreamSupport#longStream
---

# longStream()

```java
public static LongStream longStream(java.util.Spliterator.OfLong spliterator, boolean parallel)
public static LongStream longStream(java.util.function.Supplier<? extends java.util.Spliterator.OfLong> supplier, int characteristics, boolean parallel)
```

## 描述

`StreamSupport.longStream` 把一个描述 `long` 元素的 `Spliterator.OfLong` 包装成 `LongStream`，可选顺序或并行。共有两个重载：一个直接接收已有的 `Spliterator.OfLong`，另一个接收提供 `Spliterator.OfLong` 的 `Supplier` 并显式声明它的特征。

**直接传入 `Spliterator.OfLong`。** 创建流时不会立刻读取元素：只有流的终端操作开始之后，这个 `Spliterator.OfLong` 才会被遍历、拆分或查询预估大小。

官方强烈建议这个 `Spliterator.OfLong` 报告 `IMMUTABLE` 或 `CONCURRENT` 特征，或者是延迟绑定（late-binding）的。否则应该改用带 `Supplier` 的重载，以缩小可能与数据源发生干扰的范围。

**传入 `Supplier`。** `Supplier.get()` 最多被调用一次，而且只在终端操作开始之后调用。由于 `Supplier` 推迟了 `Spliterator.OfLong` 的创建，在终端操作开始之前对数据源做的任何修改都会反映在流的结果里。对于已经报告 `IMMUTABLE`、`CONCURRENT` 或延迟绑定的 `Spliterator.OfLong`，直接用另一个重载通常更高效。

**空参数。** `spliterator` 为 `null` 会抛出 `NullPointerException`。

**与 `LongStream` 自带工厂方法的关系。** `LongStream.of`、`LongStream.range` 这些是面向使用者的便捷入口；`StreamSupport.longStream` 面向需要把自定义数据源包装成 `LongStream` 的场景，例如自己实现的 `Spliterator.OfLong`。

每次调用都创建一个新的流对象，元素在终端操作开始前不会被遍历。返回的流只能消费一次。

## 参数

<dl class="api-list">
<dt><code>spliterator</code></dt>
<dd>描述流元素的 <code>Spliterator.OfLong</code>。流只有在终端操作开始之后才会遍历、拆分或查询它的预估大小。</dd>
<dt><code>parallel</code></dt>
<dd><code>true</code> 返回并行流，<code>false</code> 返回顺序流。</dd>
<dt><code>supplier</code></dt>
<dd>提供 <code>Spliterator.OfLong</code> 的 <code>Supplier</code>。它的 <code>get()</code> 最多被调用一次，并且只在流的终端操作开始之后才被调用。</dd>
<dt><code>characteristics</code></dt>
<dd>所提供的 <code>Spliterator.OfLong</code> 的特征值（按位或的 <code>Spliterator</code> 常量）。它必须等于 <code>supplier.get().characteristics()</code>，否则终端操作开始时可能出现未定义行为。</dd>
</dl>

## 返回值

返回一个新的 `LongStream`：`parallel` 为 `false` 时是顺序流，为 `true` 时是并行流。元素来自传入的 `Spliterator.OfLong`。

## 示例

**从 `Spliterator.OfLong` 创建顺序流**

<!-- doctest java/util/stream/StreamSupport/StreamSupportBasics.java#longStream-sequential -->
```java
long[] longs = {100L, 200L, 300L};
Spliterator.OfLong longSpliterator = Arrays.spliterator(longs);
LongStream longSequence = StreamSupport.longStream(longSpliterator, false);
System.out.println("求和: " + longSequence.sum());
// => 求和: 600
System.out.println("isParallel: " + StreamSupport.longStream(Arrays.spliterator(longs), false).isParallel());
// => isParallel: false
```
<!-- /doctest -->

**从 `Spliterator.OfLong` 创建并行流**

<!-- doctest java/util/stream/StreamSupport/StreamSupportBasics.java#longStream-parallel -->
```java
long[] big = {1000000000L, 2000000000L, 3000000000L};
LongStream longParallel = StreamSupport.longStream(Arrays.spliterator(big), true);
System.out.println("并行流 isParallel: " + longParallel.isParallel());
// => 并行流 isParallel: true
System.out.println("求和: " + StreamSupport.longStream(Arrays.spliterator(big), true).sum());
// => 求和: 6000000000
```
<!-- /doctest -->

**用 `Supplier` 延迟提供 `Spliterator.OfLong`**

<!-- doctest java/util/stream/StreamSupport/StreamSupportBasics.java#longStream-supplier -->
```java
final int[] longCalls = {0};
Supplier<Spliterator.OfLong> longSupplier = () -> {
    longCalls[0]++;
    return Arrays.spliterator(longs);
};
int longChars = Arrays.spliterator(longs).characteristics();
LongStream lazyLongs = StreamSupport.longStream(longSupplier, longChars, false);
System.out.println("终端操作前 supplier 调用次数: " + longCalls[0]);
// => 终端操作前 supplier 调用次数: 0
System.out.println("个数: " + lazyLongs.count() + "，调用次数: " + longCalls[0]);
// => 个数: 3，调用次数: 1
```
<!-- /doctest -->

`characteristics` 取自同一个 `Spliterator.OfLong` 的 `characteristics()`，保证与 `Supplier.get()` 返回的对象一致。终端操作 `count()` 开始前 `Supplier` 没有被调用，之后也只调用了一次。

**空参数抛异常**

<!-- doctest java/util/stream/StreamSupport/StreamSupportBasics.java#longStream-null -->
```java
try {
    StreamSupport.longStream((Spliterator.OfLong) null, false);
} catch (NullPointerException e) {
    System.out.println("OfLong 为 null -> " + e.getClass().getSimpleName());
// => OfLong 为 null -> NullPointerException
}
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.stream.StreamSupport#longStream-SpliteratorOfLong-boolean, java.util.stream.StreamSupport#longStream-Supplier-int-boolean}}

## 参见

- {{Jref java.util.stream.StreamSupport#stream}} —— 把 `Spliterator<T>` 包装成 `Stream<T>`
- {{Jref java.util.stream.StreamSupport#intStream}} —— `int` 版本
- {{Jref java.util.stream.StreamSupport#doubleStream}} —— `double` 版本
- [`LongStream`](../../LongStream/index.md) —— `longStream` 返回的流类型
- [`Spliterator`](../../../Spliterator/index.md) —— `Spliterator.OfLong` 与各特征常量的定义
- [`StreamSupport`](../index.md) —— 这个类型的全部成员
