---
title: max()
compat: java.util.stream.LongStream#max
---

# max()

```java
public abstract OptionalLong max()
```

## 描述

`max` 返回描述本流最大元素的 `OptionalLong`；如果流为空则返回空的 `OptionalLong`。它是终结操作，也是归约的特例，等价于 `reduce(Long::max)`。

## 返回值

返回 `OptionalLong`：流非空时包含按 `long` 数值大小比较得到的最大元素，调用 `getAsLong()` 或 `orElse(...)` 取值；流为空时返回 `OptionalLong.empty()`，不能直接调用 `getAsLong()`。

## 示例

<!-- doctest java/util/stream/LongStream/LongStreamJob026.java#max-basic -->
```java
System.out.println("max: " + LongStream.of(3, 1, 4, 1, 5).max());
// => max: OptionalLong[5]
System.out.println("getAsLong: " + LongStream.of(3, 1, 4, 1, 5).max().getAsLong());
// => getAsLong: 5
System.out.println("空流: " + LongStream.empty().max());
// => 空流: OptionalLong.empty
System.out.println("只有负数: " + LongStream.of(-5, -2, -9).max().getAsLong());
// => 只有负数: -2
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.stream.LongStream#max}}

## 参见

- {{Jref java.util.stream.LongStream#min}}：求最小元素
- {{Jref java.util.stream.LongStream#reduce}}：自定义归约
- {{Jref java.util.stream.LongStream#summaryStatistics}}：一次求出个数、总和、最小值、最大值和平均值
- [`LongStream`](../index.md) —— 这个类型的全部成员
