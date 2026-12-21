---
title: findAny()
compat: java.util.stream.LongStream#findAny
---

# findAny()

```java
public abstract OptionalLong findAny()
```

## 描述

返回描述流中某个元素的 `OptionalLong`；流为空时返回空的可选值。

这是短路终结操作。它的行为**明确是不确定的**：实现可以自由选择流中的任意元素，目的是在并行操作中获得最大性能；代价是对同一数据源的多次调用可能返回不同的结果。在顺序流上通常返回第一个元素，但规范并不保证。需要稳定结果时请用 `findFirst()`。

## 返回值

返回 `OptionalLong`：流非空时包含流中的某一个元素，流为空时为空可选值（`isPresent()` 为 `false`）。

## 示例

<!-- doctest java/util/stream/LongStream/LongStreamExtrasTerminal.java#findAny-basic -->
```java
System.out.println("有元素时 isPresent：" + LongStream.of(5L, 6L, 7L).findAny().isPresent());
// => 有元素时 isPresent：true
OptionalLong any = LongStream.rangeClosed(1L, 100L).filter(n -> n * n == 49L).findAny();
System.out.println("唯一命中时结果确定：" + any.getAsLong());
// => 唯一命中时结果确定：7
System.out.println("空流 findAny：isPresent = " + LongStream.empty().findAny().isPresent());
// => 空流 findAny：isPresent = false
System.out.println("parallel 下同样命中 7：" + LongStream.rangeClosed(1L, 100L).parallel().filter(n -> n * n == 49L).findAny().getAsLong());
// => parallel 下同样命中 7：7
```
<!-- /doctest -->

示例里先用 `filter` 缩小到唯一满足条件的元素，这样无论实现选哪个元素，结果都是确定的 `7`。

## 版本兼容性

{{Compat java.util.stream.LongStream#findAny}}

## 参见

- {{Jref java.util.stream.LongStream#findFirst}}：需要确定结果时用它
- {{Jref java.util.stream.LongStream#anyMatch}}：只判断是否存在匹配，不取元素
- {{Jref java.util.stream.LongStream#filter}}：通常先筛选再查找
- [`LongStream`](../index.md) —— 这个类型的全部成员
