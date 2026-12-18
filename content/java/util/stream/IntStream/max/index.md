---
title: max()
compat: java.util.stream.IntStream#max
---

# max()

```java
public abstract OptionalInt max()
```

## 描述

`IntStream` 的 **`max()`** 返回流中最大的元素，用 `OptionalInt` 包装：流为空时得到空 `OptionalInt`，而不是抛异常或返回约定哨兵值。它是**终端操作**，调用后流被消费，不能再用。

这个方法是规约的特例，等价于 `reduce(Integer::max)`。它会遍历全部元素（无法像 `findFirst` 那样短路），比较的是 `int` 的有符号值，`Integer.MIN_VALUE` 参与比较也不会被误当成「空」。

## 返回值

返回一个 `OptionalInt`：

- 流非空时包含按自然顺序（有符号比较）最大的元素，可用 `getAsInt()`、`orElse` 等取值；
- 流为空时返回 `OptionalInt.empty()`。

## 示例

<!-- doctest java/util/stream/IntStream/IntStreamJob24.java#max-basic -->
```java
System.out.println("max(3, 1, 4, 1, 5): " + IntStream.of(3, 1, 4, 1, 5).max());
// => max(3, 1, 4, 1, 5): OptionalInt[5]
System.out.println("getAsInt(): " + IntStream.of(3, 1, 4, 1, 5).max().getAsInt());
// => getAsInt(): 5
System.out.println("空流 max(): " + IntStream.empty().max());
// => 空流 max(): OptionalInt.empty
System.out.println("只有负数: " + IntStream.of(-5, -2, -9).max().getAsInt());
// => 只有负数: -2
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.stream.IntStream#max}}

## 参见

- {{Jref java.util.stream.IntStream#min}}：取最小元素
- {{Jref java.util.stream.IntStream#reduce}}：一般化的规约
- {{Jref java.util.stream.IntStream#summaryStatistics}}：一次求出最大、最小、和、平均
- [`IntStream`](../index.md)：这个类型的全部成员
