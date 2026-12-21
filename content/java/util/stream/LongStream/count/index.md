---
title: count()
compat: java.util.stream.LongStream#count
---

# count()

```java
public abstract long count()
```

## 描述

返回流中元素的个数。

## 返回值

返回 `long` 类型的元素个数，空流返回 `0`。这是终结操作，也是归约的特例，效果等价于把每个元素映射成 `1L` 再求和。对某些源实现可能不遍历全部元素就能得出个数，但无论哪种情况，调用后流都会被消费。

## 示例

<!-- doctest java/util/stream/LongStream/LongStreamExtrasCore.java#count-basic -->
```java
System.out.println("of(1, 2, 3).count() = " + LongStream.of(1L, 2L, 3L).count());
// => of(1, 2, 3).count() = 3
System.out.println("rangeClosed(1, 100).count() = " + LongStream.rangeClosed(1L, 100L).count());
// => rangeClosed(1, 100).count() = 100
System.out.println("empty().count() = " + LongStream.empty().count());
// => empty().count() = 0
System.out.println("filter 之后的 count = " + LongStream.rangeClosed(1L, 10L).filter(n -> n % 2L == 0L).count());
// => filter 之后的 count = 5
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.stream.LongStream#count}}

## 参见

- {{Jref java.util.stream.LongStream#filter}}：先筛选再计数
- {{Jref java.util.stream.LongStream#distinct}}：去重后再计数
- {{Jref java.util.stream.LongStream#summaryStatistics}}：一并得到个数等统计量
- [`LongStream`](../index.md) —— 这个类型的全部成员
