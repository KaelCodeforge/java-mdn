---
title: StreamSupport
compat: java.util.stream.StreamSupport
---

# StreamSupport

**`StreamSupport`** 是创建和操纵流的底层工具类：它把已有的 `Spliterator`（或生成 `Spliterator` 的 `Supplier`）包装成 `Stream`、`IntStream`、`LongStream`、`DoubleStream`。

```java
public final class StreamSupport
```

## 描述

`StreamSupport` 提供创建与操纵流的底层工具方法。它主要面向库的编写者：要把一个自定义数据结构以流的视图呈现出去时，由它负责把描述元素来源的 `Spliterator` 接到流管线上。面向最终用户的静态工厂方法则放在各个流类型里，例如 `Stream.of`、`IntStream.range`。

这个类是 `final` 的，构造器私有，不能实例化，全部方法都是静态的。成员按流类型分成四组，每组有两个重载：

| 目标类型 | 直接包装已有 `Spliterator` | 由 `Supplier` 延迟提供 `Spliterator` |
|---|---|---|
| `Stream<T>` | {{Jref java.util.stream.StreamSupport#stream-Spliterator-boolean}} | {{Jref java.util.stream.StreamSupport#stream-Spliterator-int-boolean}} |
| `IntStream` | {{Jref java.util.stream.StreamSupport#intStream-SpliteratorOfInt-boolean}} | {{Jref java.util.stream.StreamSupport#intStream-Supplier-int-boolean}} |
| `LongStream` | {{Jref java.util.stream.StreamSupport#longStream-SpliteratorOfLong-boolean}} | {{Jref java.util.stream.StreamSupport#longStream-Supplier-int-boolean}} |
| `DoubleStream` | {{Jref java.util.stream.StreamSupport#doubleStream-SpliteratorOfDouble-boolean}} | {{Jref java.util.stream.StreamSupport#doubleStream-Supplier-int-boolean}} |

### 两种重载的分工

**直接传 `Spliterator`**：把已有的 `Spliterator` 交给流管线。这个 `Spliterator` 只有在流的终端操作开始之后才会被遍历、拆分或查询预估大小。

**传 `Supplier` 加 `characteristics`**：`Supplier.get()` 最多被调用一次，而且同样要等到终端操作开始之后才调用。它多了一层间接，作用是把与数据源潜在干扰的作用域缩到最小：在终端操作开始之前对数据源做的修改，都会反映到流的结果里。`characteristics` 必须等于之后 `supplier.get().characteristics()` 的返回值，否则终端操作开始时可能出现未定义行为。

### 选择哪一种

官方建议 `Spliterator` 报告 `IMMUTABLE` 或 `CONCURRENT` 特征，或者是延迟绑定（late-binding）的。满足这些条件时，直接用 `Spliterator` 版本通常更高效；做不到时，就应该用 `Supplier` 版本缩小与源之间可能相互干扰的范围。`Spliterator` 的各特征值见 [`Spliterator`](../../Spliterator/index.md) 页面。

### 并行与顺序

每个方法的最后一个参数 `parallel`：为 `true` 时返回并行流，为 `false` 时返回顺序流。返回的流可以用 `BaseStream.isParallel()` 查看是否为并行流；它和普通的流一样只能消费一次。

### 空参数

传入 `null` 的 `spliterator`，或 `stream(Supplier, int, boolean)` 传入 `null` 的 `supplier`，会直接抛出 `NullPointerException`。

## 示例

**把自定义 `Spliterator` 包装成流**

<!-- doctest java/util/stream/StreamSupport/StreamSupportBasics.java#overview-custom-spliterator -->
```java
Spliterator<String> custom = new Spliterator<String>() {
    private final String[] words = {"alpha", "beta", "gamma"};
    private int index = 0;

    @Override
    public boolean tryAdvance(Consumer<? super String> action) {
        if (index < words.length) {
            action.accept(words[index++]);
            return true;
        }
        return false;
    }

    @Override
    public Spliterator<String> trySplit() {
        return null;
    }

    @Override
    public long estimateSize() {
        return words.length - index;
    }

    @Override
    public int characteristics() {
        return Spliterator.ORDERED | Spliterator.SIZED;
    }
};
Stream<String> wrapped = StreamSupport.stream(custom, false);
System.out.println("自定义 Spliterator 包装成流: " + wrapped.collect(Collectors.joining(" -> ")));
// => 自定义 Spliterator 包装成流: alpha -> beta -> gamma
System.out.println("IntStream 逐项乘 10 后求和: " + StreamSupport.intStream(Arrays.spliterator(new int[]{2, 3, 4}), false)
        .map(n -> n * 10)
        .sum());
// => IntStream 逐项乘 10 后求和: 90
```
<!-- /doctest -->

自定义 `Spliterator` 只需要实现 `tryAdvance`、`trySplit`、`estimateSize`、`characteristics` 四个方法；`StreamSupport.stream` 把它接入流管线后，`collect`、`filter`、`map` 等标准中间操作和终端操作都能直接使用。

{{Members java.util.stream.StreamSupport}}

## 版本兼容性

{{Compat java.util.stream.StreamSupport}}

{{MemberCompat java.util.stream.StreamSupport}}

## 参见

- [`Stream`](../Stream/index.md)：对象流，`StreamSupport.stream` 返回的类型
- [`IntStream`](../IntStream/index.md)：`int` 原始类型流
- [`LongStream`](../LongStream/index.md)：`long` 原始类型流
- [`DoubleStream`](../DoubleStream/index.md)：`double` 原始类型流
- [`Spliterator`](../../Spliterator/index.md)：流的元素来源，包装操作的输入
- `java.util.stream`：本包所属的包（包页还没写）
