---
title: boxed()
compat: java.util.stream.IntStream#boxed
---

# boxed()

```java
public abstract Stream<Integer> boxed()
```

## 描述

`IntStream` 的 **`boxed`** 返回一个 `Stream<Integer>`，当前流的每个元素都装箱为 `Integer`。这是中间操作，延迟执行。

`int` 自动装箱，`-128` 到 `127` 之间的值会复用 `Integer` 缓存。需要把原始 `int` 流当作对象流使用（例如配合 `Collectors.toList()` 收集成 `List<Integer>`，或调用只有 `Stream` 才有的泛型操作）时用它；反过来从对象流到 `int` 流用 `mapToInt`。

## 返回值

返回一个**新的** `Stream<Integer>`，元素是对应的 `Integer` 对象。原流不会被修改；空流得到空的 `Stream`。

## 示例

**收集成 List**

<!-- doctest java/util/stream/IntStream/IntStreamJob023.java#boxed-basic -->
```java
List<Integer> boxedList = IntStream.of(1, 2, 3).boxed().collect(Collectors.toList());
System.out.println("boxed: " + boxedList);
// => boxed: [1, 2, 3]
```
<!-- /doctest -->

**元素确实是 Integer**

<!-- doctest java/util/stream/IntStream/IntStreamJob023.java#boxed-type -->
```java
Object boxedFirst = IntStream.of(1).boxed().findFirst().get();
System.out.println("元素类型: " + boxedFirst.getClass().getName());
// => 元素类型: java.lang.Integer
```
<!-- /doctest -->

**空流**

<!-- doctest java/util/stream/IntStream/IntStreamJob023.java#boxed-empty -->
```java
System.out.println("empty: " + IntStream.empty().boxed().collect(Collectors.toList()));
// => empty: []
```
<!-- /doctest -->

**装箱后使用泛型操作**

<!-- doctest java/util/stream/IntStream/IntStreamJob023.java#boxed-operation -->
```java
int boxedReduce = IntStream.of(1, 2, 3, 4).boxed().reduce(0, Integer::sum);
System.out.println("boxed 后 reduce 求和: " + boxedReduce);
// => boxed 后 reduce 求和: 10
```
<!-- /doctest -->

装箱后就能用 `Stream<Integer>` 的 `reduce` 等方法；不需要对象语义时直接在 `IntStream` 上算，避免装箱开销。

## 版本兼容性

{{Compat java.util.stream.IntStream#boxed}}

## 参见

- {{Jref java.util.stream.IntStream#mapToObj}}：按任意映射函数转为对象流
- {{Jref java.util.stream.IntStream#asLongStream}}：转为 `LongStream`
- {{Jref java.util.stream.IntStream#asDoubleStream}}：转为 `DoubleStream`
- [`IntStream`](../index.md)：这个类型的全部成员
