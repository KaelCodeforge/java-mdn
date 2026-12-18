---
title: spliterator()
compat: java.util.stream.DoubleStream#spliterator
---

# spliterator()

```java
public abstract Spliterator.OfDouble spliterator()
```

## 描述

`DoubleStream` 的 **`spliterator`** 返回流元素的专用分割迭代器 `Spliterator.OfDouble`。

这是**终止操作**（terminal operation）：调用后原流即被视为已消费，不能再对它执行其他流操作。返回的 `Spliterator.OfDouble` 可以配合 `tryAdvance`、`forEachRemaining` 等逐个遍历元素，也可以用于了解顺序、大小等特征（例如 `ORDERED`、`estimateSize`）。因为针对 `double` 做了特化，使用 `DoubleConsumer` 避免了装箱。

## 返回值

返回一个用于遍历该流元素的 `Spliterator.OfDouble`。它是终止操作，返回后原流不能再被使用；分割迭代器本身是否有序、大小是否可估计，取决于原流的来源。

## 示例

**获取分割迭代器并遍历元素**

<!-- doctest java/util/stream/DoubleStream/DoubleStreamJob027.java#spliterator-basic -->
```java
Spliterator.OfDouble spliterator = DoubleStream.of(1.5, 2.5, 3.5).spliterator();
System.out.println("estimateSize: " + spliterator.estimateSize());
// => estimateSize: 3
System.out.println("按顺序遍历: " + spliterator.hasCharacteristics(Spliterator.ORDERED));
// => 按顺序遍历: true
StringBuilder elements = new StringBuilder();
while (spliterator.tryAdvance((DoubleConsumer) d -> elements.append(d).append(' '))) {
    // 逐个取元素
}
System.out.println("遍历结果: " + elements.toString().trim());
// => 遍历结果: 1.5 2.5 3.5
System.out.println("耗尽后 estimateSize: " + spliterator.estimateSize());
// => 耗尽后 estimateSize: 0
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.stream.DoubleStream#spliterator}}

## 参见

- {{Jref java.util.stream.DoubleStream#iterator}} —— 获取元素迭代器
- {{Jref java.util.stream.DoubleStream#sequential}} —— 切回顺序流
- {{Jref java.util.stream.DoubleStream#parallel}} —— 切换为并行流
- [`DoubleStream`](../index.md) —— 这个类型的全部成员
