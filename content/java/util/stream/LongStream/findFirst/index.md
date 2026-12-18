---
title: findFirst()
compat: java.util.stream.LongStream#findFirst
---

# findFirst()

```java
public abstract OptionalLong findFirst()
```

## 描述

返回描述流中第一个元素的 `OptionalLong`；流为空时返回空的可选值。

这是短路终结操作：拿到第一个元素后就不再继续消费后面的元素，配合 `filter` 时一旦找到匹配项就提前结束。

## 返回值

返回 `OptionalLong`：流非空时包含遇到顺序中的第一个元素；流为空时为空可选值。如果流没有定义遇到顺序，则可能返回任意一个元素。

## 示例

<!-- doctest java/util/stream/LongStream/LongStreamExtrasTerminal.java#findFirst-basic -->
```java
System.out.println("首个元素：" + LongStream.of(10L, 20L, 30L).findFirst().getAsLong());
// => 首个元素：10
OptionalLong first = LongStream.rangeClosed(1L, 100L).filter(n -> n % 17L == 0L).findFirst();
System.out.println("首个 17 的倍数：" + first.getAsLong());
// => 首个 17 的倍数：17
System.out.println("空流 findFirst：isPresent = " + LongStream.empty().findFirst().isPresent());
// => 空流 findFirst：isPresent = false
System.out.println("parallel 仍返回首个：" + LongStream.of(4L, 2L, 3L).parallel().findFirst().getAsLong());
// => parallel 仍返回首个：4
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.stream.LongStream#findFirst}}

## 参见

- {{Jref java.util.stream.LongStream#findAny}}：并行时允许取任意一个，更灵活
- {{Jref java.util.stream.LongStream#filter}}：先筛选再查找
- {{Jref java.util.stream.LongStream#limit}}：取前 n 个元素
- [`LongStream`](../index.md) —— 这个类型的全部成员
