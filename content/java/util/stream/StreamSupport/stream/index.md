---
title: stream()
compat: java.util.stream.StreamSupport#stream
---

# stream()

```java
public static Stream<T> stream(java.util.Spliterator<T> spliterator, boolean parallel)
public static Stream<T> stream(java.util.function.Supplier<? extends java.util.Spliterator<T>> supplier, int characteristics, boolean parallel)
```

## 描述

`StreamSupport.stream` 把一个描述对象元素的 `Spliterator<T>` 包装成 `Stream<T>`，可选顺序或并行。共有两个重载：一个直接接收已有的 `Spliterator`，另一个接收提供 `Spliterator` 的 `Supplier` 并显式声明它的特征。

**直接传入 `Spliterator`。** 创建流时不会立刻读取元素：`Spliterator` 只有在流的终端操作开始之后才会被遍历、拆分或查询预估大小。

官方强烈建议这个 `Spliterator` 报告 `IMMUTABLE` 或 `CONCURRENT` 特征，或者是延迟绑定（late-binding）的。否则应该改用带 `Supplier` 的重载，以缩小可能与数据源发生干扰的范围。

**传入 `Supplier`。** `Supplier.get()` 最多被调用一次，而且只在终端操作开始之后调用。由于 `Supplier` 推迟了 `Spliterator` 的创建，在终端操作开始之前对数据源做的任何修改都会反映在流的结果里。对于已经报告 `IMMUTABLE`、`CONCURRENT` 或延迟绑定的 `Spliterator`，直接用另一个重载通常更高效；`Supplier` 版本的价值在于那层间接带来的隔离。

**空参数。** `spliterator` 为 `null`，或 `supplier` 为 `null`，都会立即抛出 `NullPointerException`。

**并行。** `parallel` 为 `true` 时返回并行流，可以用 `isParallel()` 确认。并行流适合无状态、彼此独立的元素处理；在共享的可变状态上做归并时要注意线程安全。

每次调用都创建一个新的流对象，`Spliterator` 在终端操作开始前不会被遍历。返回的流只能消费一次。

## 参数

<dl class="api-list">
<dt><code>spliterator</code></dt>
<dd>描述流元素的 <code>Spliterator</code>。流只有在终端操作开始之后才会遍历、拆分或查询它的预估大小。</dd>
<dt><code>parallel</code></dt>
<dd><code>true</code> 返回并行流，<code>false</code> 返回顺序流。</dd>
<dt><code>supplier</code></dt>
<dd>提供 <code>Spliterator</code> 的 <code>Supplier</code>。它的 <code>get()</code> 最多被调用一次，并且只在流的终端操作开始之后才被调用。</dd>
<dt><code>characteristics</code></dt>
<dd>所提供的 <code>Spliterator</code> 的特征值（按位或的 <code>Spliterator</code> 常量）。它必须等于 <code>supplier.get().characteristics()</code>，否则终端操作开始时可能出现未定义行为。</dd>
</dl>

## 返回值

返回一个新的 `Stream<T>`：`parallel` 为 `false` 时是顺序流，为 `true` 时是并行流。元素来自传入的 `Spliterator`。

## 示例

**从 `Spliterator` 创建顺序流**

<!-- doctest java/util/stream/StreamSupport/StreamSupportBasics.java#stream-spliterator-sequential -->
```java
List<String> names = Arrays.asList("alice", "bob", "carol");
Stream<String> sequence = StreamSupport.stream(names.spliterator(), false);
System.out.println("顺序流: " + sequence.collect(Collectors.joining(", ")));
// => 顺序流: alice, bob, carol
System.out.println("isParallel: " + StreamSupport.stream(names.spliterator(), false).isParallel());
// => isParallel: false
```
<!-- /doctest -->

**从 `Spliterator` 创建并行流**

<!-- doctest java/util/stream/StreamSupport/StreamSupportBasics.java#stream-spliterator-parallel -->
```java
List<Integer> numbers = Arrays.asList(1, 2, 3, 4, 5);
Stream<Integer> parallelStream = StreamSupport.stream(numbers.spliterator(), true);
System.out.println("并行流 isParallel: " + parallelStream.isParallel());
// => 并行流 isParallel: true
System.out.println("平方和: " + StreamSupport.stream(numbers.spliterator(), true)
        .mapToInt(n -> n * n)
        .sum());
// => 平方和: 55
```
<!-- /doctest -->

**`Supplier` 只在终端操作开始时才被调用**

<!-- doctest java/util/stream/StreamSupport/StreamSupportBasics.java#stream-supplier-lazy -->
```java
List<String> source = new ArrayList<>(Arrays.asList("a", "bb", "ccc"));
int[] calls = {0};
Supplier<Spliterator<String>> supplier = () -> {
    calls[0]++;
    return source.spliterator();
};
int characteristics = source.spliterator().characteristics();
Stream<String> lazy = StreamSupport.stream(supplier, characteristics, false);
System.out.println("终端操作前 supplier 调用次数: " + calls[0]);
// => 终端操作前 supplier 调用次数: 0
System.out.println("元素: " + lazy.collect(Collectors.joining(",")) + "，调用次数: " + calls[0]);
// => 元素: a,bb,ccc，调用次数: 1
```
<!-- /doctest -->

创建流之后 `calls[0]` 仍然是 `0`，开始收集元素时才变成 `1`：`Supplier.get()` 最多调用一次，而且只在终端操作开始之后。

**终端操作开始之前的修改会反映到结果里**

<!-- doctest java/util/stream/StreamSupport/StreamSupportBasics.java#stream-supplier-reflects-changes -->
```java
List<String> mutable = new ArrayList<>(Arrays.asList("x", "y"));
Supplier<Spliterator<String>> lateSupplier = mutable::spliterator;
Stream<String> late = StreamSupport.stream(lateSupplier, mutable.spliterator().characteristics(), false);
mutable.add("z");
System.out.println("创建流之后追加的元素也被包含: " + late.collect(Collectors.joining(",")));
// => 创建流之后追加的元素也被包含: x,y,z
```
<!-- /doctest -->

因为是 `Supplier` 版本，`Spliterator` 在 `collect` 开始时才创建，此时 `mutable` 里已经有 `"z"` 了。

**空参数抛异常**

<!-- doctest java/util/stream/StreamSupport/StreamSupportBasics.java#stream-null -->
```java
try {
    StreamSupport.stream((Spliterator<String>) null, false);
} catch (NullPointerException e) {
    System.out.println("spliterator 为 null -> " + e.getClass().getSimpleName());
// => spliterator 为 null -> NullPointerException
}
try {
    StreamSupport.stream((Supplier<Spliterator<String>>) null, 0, false);
} catch (NullPointerException e) {
    System.out.println("supplier 为 null -> " + e.getClass().getSimpleName());
// => supplier 为 null -> NullPointerException
}
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.stream.StreamSupport#stream-Spliterator-boolean, java.util.stream.StreamSupport#stream-Spliterator-int-boolean}}

## 参见

- {{Jref java.util.stream.StreamSupport#intStream}} —— 把 `Spliterator.OfInt` 包装成 `IntStream`
- {{Jref java.util.stream.StreamSupport#longStream}} —— 把 `Spliterator.OfLong` 包装成 `LongStream`
- {{Jref java.util.stream.StreamSupport#doubleStream}} —— 把 `Spliterator.OfDouble` 包装成 `DoubleStream`
- [`Spliterator`](../../../Spliterator/index.md) —— 流的元素来源，`characteristics` 常量的出处
- [`Stream`](../../Stream/index.md) —— `StreamSupport.stream` 返回的流类型
- [`StreamSupport`](../index.md) —— 这个类型的全部成员
