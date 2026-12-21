---
title: intStream()
compat: java.util.stream.StreamSupport#intStream
---

# intStream()

```java
public static IntStream intStream(java.util.Spliterator.OfInt spliterator, boolean parallel)
public static IntStream intStream(java.util.function.Supplier<? extends java.util.Spliterator.OfInt> supplier, int characteristics, boolean parallel)
```

## 描述

`StreamSupport.intStream` 把一个描述 `int` 元素的 `Spliterator.OfInt` 包装成 `IntStream`，可选顺序或并行。共有两个重载：一个直接接收已有的 `Spliterator.OfInt`，另一个接收提供 `Spliterator.OfInt` 的 `Supplier` 并显式声明它的特征。

**直接传入 `Spliterator.OfInt`。** 创建流时不会立刻读取元素：只有流的终端操作开始之后，这个 `Spliterator.OfInt` 才会被遍历、拆分或查询预估大小。

官方强烈建议这个 `Spliterator.OfInt` 报告 `IMMUTABLE` 或 `CONCURRENT` 特征，或者是延迟绑定（late-binding）的。否则应该改用带 `Supplier` 的重载，以缩小可能与数据源发生干扰的范围。

**传入 `Supplier`。** `Supplier.get()` 最多被调用一次，而且只在终端操作开始之后调用。由于 `Supplier` 推迟了 `Spliterator.OfInt` 的创建，在终端操作开始之前对数据源做的任何修改都会反映在流的结果里。对于已经报告 `IMMUTABLE`、`CONCURRENT` 或延迟绑定的 `Spliterator.OfInt`，直接用另一个重载通常更高效。

**空参数。** `spliterator` 为 `null` 会抛出 `NullPointerException`。

**与 `IntStream` 自带工厂方法的关系。** `IntStream.of`、`IntStream.range` 这些是面向使用者的便捷入口；`StreamSupport.intStream` 面向需要把自定义数据源包装成 `IntStream` 的场景，例如自己实现的 `Spliterator.OfInt`。

每次调用都创建一个新的流对象，元素在终端操作开始前不会被遍历。返回的流只能消费一次。

## 参数

<dl class="api-list">
<dt><code>spliterator</code></dt>
<dd>描述流元素的 <code>Spliterator.OfInt</code>。流只有在终端操作开始之后才会遍历、拆分或查询它的预估大小。</dd>
<dt><code>parallel</code></dt>
<dd><code>true</code> 返回并行流，<code>false</code> 返回顺序流。</dd>
<dt><code>supplier</code></dt>
<dd>提供 <code>Spliterator.OfInt</code> 的 <code>Supplier</code>。它的 <code>get()</code> 最多被调用一次，并且只在流的终端操作开始之后才被调用。</dd>
<dt><code>characteristics</code></dt>
<dd>所提供的 <code>Spliterator.OfInt</code> 的特征值（按位或的 <code>Spliterator</code> 常量）。它必须等于 <code>supplier.get().characteristics()</code>，否则终端操作开始时可能出现未定义行为。</dd>
</dl>

## 返回值

返回一个新的 `IntStream`：`parallel` 为 `false` 时是顺序流，为 `true` 时是并行流。元素来自传入的 `Spliterator.OfInt`。

## 示例

**从 `Spliterator.OfInt` 创建顺序流**

<!-- doctest java/util/stream/StreamSupport/StreamSupportBasics.java#intStream-sequential -->
```java
int[] ints = {3, 1, 4, 1, 5};
Spliterator.OfInt intSpliterator = Arrays.spliterator(ints);
IntStream intSequence = StreamSupport.intStream(intSpliterator, false);
System.out.println("求和: " + intSequence.sum());
// => 求和: 14
System.out.println("isParallel: " + StreamSupport.intStream(Arrays.spliterator(ints), false).isParallel());
// => isParallel: false
```
<!-- /doctest -->

**从 `Spliterator.OfInt` 创建并行流**

<!-- doctest java/util/stream/StreamSupport/StreamSupportBasics.java#intStream-parallel -->
```java
int[] range = new int[10];
for (int i = 0; i < range.length; i++) {
    range[i] = i + 1;
}
IntStream intParallel = StreamSupport.intStream(Arrays.spliterator(range), true);
System.out.println("并行流 isParallel: " + intParallel.isParallel());
// => 并行流 isParallel: true
System.out.println("平方和: " + StreamSupport.intStream(Arrays.spliterator(range), true)
        .map(n -> n * n)
        .sum());
// => 平方和: 385
```
<!-- /doctest -->

**用 `Supplier` 延迟提供 `Spliterator.OfInt`**

<!-- doctest java/util/stream/StreamSupport/StreamSupportBasics.java#intStream-supplier -->
```java
int[] data = {10, 20, 30};
final int[] intCalls = {0};
Supplier<Spliterator.OfInt> intSupplier = () -> {
    intCalls[0]++;
    return Arrays.spliterator(data);
};
int intChars = Arrays.spliterator(data).characteristics();
IntStream lazyInts = StreamSupport.intStream(intSupplier, intChars, false);
System.out.println("终端操作前 supplier 调用次数: " + intCalls[0]);
// => 终端操作前 supplier 调用次数: 0
System.out.println("最大值: " + lazyInts.max().getAsInt() + "，调用次数: " + intCalls[0]);
// => 最大值: 30，调用次数: 1
```
<!-- /doctest -->

`characteristics` 取自同一个 `Spliterator.OfInt` 的 `characteristics()`，保证与 `Supplier.get()` 返回的对象一致。终端操作 `max()` 开始前 `Supplier` 没有被调用，之后也只调用了一次。

**空参数抛异常**

<!-- doctest java/util/stream/StreamSupport/StreamSupportBasics.java#intStream-null -->
```java
try {
    StreamSupport.intStream((Spliterator.OfInt) null, false);
} catch (NullPointerException e) {
    System.out.println("OfInt 为 null -> " + e.getClass().getSimpleName());
// => OfInt 为 null -> NullPointerException
}
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.stream.StreamSupport#intStream-SpliteratorOfInt-boolean, java.util.stream.StreamSupport#intStream-Supplier-int-boolean}}

## 参见

- {{Jref java.util.stream.StreamSupport#stream}} —— 把 `Spliterator<T>` 包装成 `Stream<T>`
- {{Jref java.util.stream.StreamSupport#longStream}} —— `long` 版本
- {{Jref java.util.stream.StreamSupport#doubleStream}} —— `double` 版本
- [`IntStream`](../../IntStream/index.md) —— `intStream` 返回的流类型
- [`Spliterator`](../../../Spliterator/index.md) —— `Spliterator.OfInt` 与各特征常量的定义
- [`StreamSupport`](../index.md) —— 这个类型的全部成员
