---
title: boxed()
compat: java.util.stream.LongStream#boxed
---

# boxed()

```java
public abstract Stream<Long> boxed()
```

## 描述

返回一个由当前流元素逐个装箱为 `Long` 后组成的 `Stream<Long>`。

## 返回值

返回新的 `Stream<Long>`，元素与当前流一一对应，每个 `long` 装箱成 `Long` 对象，顺序与原流一致。这是中间操作（惰性），不消耗原流。它适合把原始类型流交给只接受对象流的方法，例如用 `Collectors.toList()` 收集到 `List<Long>`。装箱由 `Long.valueOf` 完成，常用小值可能复用缓存对象。

## 示例

<!-- doctest java/util/stream/LongStream/LongStreamExtrasTerminal.java#boxed-basic -->
```java
List<Long> boxedList = LongStream.of(1L, 2L, 3L).boxed().collect(Collectors.toList());
System.out.println("boxed 后收集成 List<Long>：" + boxedList);
// => boxed 后收集成 List<Long>：[1, 2, 3]
Stream<Long> boxedStream = LongStream.of(10L, 20L).boxed();
System.out.println("元素类型：" + boxedStream.findFirst().get().getClass().getSimpleName());
// => 元素类型：Long
System.out.println("boxed 后求和：" + LongStream.of(5L, 6L, 7L).boxed().mapToLong(Long::longValue).sum());
// => boxed 后求和：18
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.stream.LongStream#boxed}}

## 参见

- {{Jref java.util.stream.LongStream#mapToObj}}：把元素映射成任意对象类型的流
- {{Jref java.util.stream.LongStream#asDoubleStream}}：转成 `DoubleStream`
- {{Jref java.util.stream.LongStream#collect}}：在原始类型流上直接收集，免去装箱
- [`LongStream`](../index.md) —— 这个类型的全部成员
