---
title: sorted()
compat: java.util.stream.IntStream#sorted
---

# sorted()

`IntStream` 的 **`sorted()`** 返回元素按升序排列的新流。`int` 有自然顺序，所以这个重载不需要比较器。它是**有状态的中间操作**：排序要缓存元素或借助源的有序性。

```java
public abstract IntStream sorted()
```

## 返回值

返回按有符号数值从小到大排列的新 `IntStream`。它是惰性的，只有终端操作拉取元素时才发生排序；结果流保留原流的所有元素（包括重复值），不改变个数。空流排序后仍是空流。

## 说明

`IntStream` 只有这一个无参的 `sorted()`，没有接受自定义比较器的重载；要按别的规则排序，先 `boxed()` 或 `mapToObj` 转成对象流再排序。对已经有序的源（如 `range`），这个操作几乎不做事；对无序源则需要缓冲全部元素。

## 示例

<!-- doctest java/util/stream/IntStream/IntStreamJob24.java#sorted-basic -->
```java
System.out.println("原顺序: " + Arrays.toString(IntStream.of(5, 1, 4, 2, 3).toArray()));
// => 原顺序: [5, 1, 4, 2, 3]
System.out.println("sorted(): " + Arrays.toString(IntStream.of(5, 1, 4, 2, 3).sorted().toArray()));
// => sorted(): [1, 2, 3, 4, 5]
System.out.println("含负数: " + Arrays.toString(IntStream.of(-1, 3, -5, 0).sorted().toArray()));
// => 含负数: [-5, -1, 0, 3]
System.out.println("空流: " + Arrays.toString(IntStream.empty().sorted().toArray()));
// => 空流: []
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.stream.IntStream#sorted}}

## 参见

- {{Jref java.util.stream.IntStream#distinct}}：去重
- {{Jref java.util.stream.IntStream#boxed}}：装箱成对象流后可用带比较器的 `sorted`
- {{Jref java.util.stream.IntStream#min}}：只取最小值
- [`IntStream`](../index.md)：这个类型的全部成员
