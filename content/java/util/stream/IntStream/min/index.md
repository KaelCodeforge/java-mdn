---
title: min()
compat: java.util.stream.IntStream#min
---

# min()

```java
public abstract OptionalInt min()
```

## 描述

`IntStream` 的 **`min()`** 返回流中最小的元素，包装在 `OptionalInt` 里；流为空时返回空 `OptionalInt`。它是**终端操作**，调用后流被消费。

它是规约的特例，等价于 `reduce(Integer::min)`。比较按有符号数进行，并且必须看完所有元素才能确定最小值。

## 返回值

返回一个 `OptionalInt`：

- 流非空时包含按自然顺序（有符号比较）最小的元素；
- 流为空时返回 `OptionalInt.empty()`。

## 示例

<!-- doctest java/util/stream/IntStream/IntStreamJob24.java#min-basic -->
```java
System.out.println("min(3, 1, 4, 1, 5): " + IntStream.of(3, 1, 4, 1, 5).min());
// => min(3, 1, 4, 1, 5): OptionalInt[1]
System.out.println("getAsInt(): " + IntStream.of(3, 1, 4, 1, 5).min().getAsInt());
// => getAsInt(): 1
System.out.println("空流 min(): " + IntStream.empty().min());
// => 空流 min(): OptionalInt.empty
System.out.println("只有负数: " + IntStream.of(-5, -2, -9).min().getAsInt());
// => 只有负数: -9
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.stream.IntStream#min}}

## 参见

- {{Jref java.util.stream.IntStream#max}}：取最大元素
- {{Jref java.util.stream.IntStream#reduce}}：一般化的规约
- {{Jref java.util.stream.IntStream#summaryStatistics}}：一次求出最大、最小、和、平均
- [`IntStream`](../index.md)：这个类型的全部成员
