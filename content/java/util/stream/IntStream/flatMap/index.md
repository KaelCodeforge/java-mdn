---
title: flatMap()
compat: java.util.stream.IntStream#flatMap
---

# flatMap()

```java
public abstract IntStream flatMap(java.util.function.IntFunction<? extends java.util.stream.IntStream> mapper)
```

## 描述

`IntStream` 的 **`flatMap`** 返回一个流，其内容是用给定的映射函数把当前流的**每个元素**替换成一个映射流之后，所有映射流的元素拼接起来的结果。

每个映射流在它的内容被放入结果流之后都会被**关闭**；如果映射函数返回 `null`，就用空流代替它。这是中间操作，延迟执行。

与 `map` 的区别：`map` 一个元素只对应一个新元素，`flatMap` 一个元素可以展开成零个、一个或多个元素。

## 参数

<dl class="api-list">
<dt><code>mapper</code></dt>
<dd>非干扰、无状态的 <code>IntFunction</code>，对每个元素应用一次，产出一个包含新值的 <code>IntStream</code>；返回 <code>null</code> 视为返回空流。</dd>
</dl>

## 返回值

返回一个**新的** `IntStream`，内容按原流的元素顺序依次展开各个映射流中的元素（一对多映射后再摊平）。原流不会被修改；延迟执行。

## 示例

**一对多展开**

<!-- doctest java/util/stream/IntStream/IntStreamJob023.java#flatMap-basic -->
```java
int[] flattened = IntStream.of(1, 2, 3).flatMap(value -> IntStream.of(value, value * 10)).toArray();
System.out.println("flatMap: " + Arrays.toString(flattened));
// => flatMap: [1, 10, 2, 20, 3, 30]
```
<!-- /doctest -->

每个元素展开为自身和它的 10 倍，结果按原顺序依次铺开。

**每个元素都映射为空流**

<!-- doctest java/util/stream/IntStream/IntStreamJob023.java#flatMap-empty -->
```java
int[] flatEmpty = IntStream.of(1, 2, 3).flatMap(value -> IntStream.empty()).toArray();
System.out.println("每个元素映射为空流: " + Arrays.toString(flatEmpty));
// => 每个元素映射为空流: []
```
<!-- /doctest -->

**映射函数返回 null 视为空流**

<!-- doctest java/util/stream/IntStream/IntStreamJob023.java#flatMap-null -->
```java
int[] flatNull = IntStream.of(1, 2, 3)
        .flatMap(value -> value == 2 ? null : IntStream.of(value * 100))
        .toArray();
System.out.println("映射返回 null 视为空流: " + Arrays.toString(flatNull));
// => 映射返回 null 视为空流: [100, 300]
```
<!-- /doctest -->

元素 `2` 对应的映射返回 `null`，被当作空流跳过，其余元素照常展开。

**映射流会被自动关闭**

<!-- doctest java/util/stream/IntStream/IntStreamJob023.java#flatMap-close -->
```java
final int[] flatCloseCalls = {0};
int[] flatClosed = IntStream.of(1, 2, 3)
        .flatMap(value -> IntStream.of(value, value * 10).onClose(() -> flatCloseCalls[0]++))
        .toArray();
System.out.println("结果: " + Arrays.toString(flatClosed) + "，映射流的 close handler 调用次数: " + flatCloseCalls[0]);
// => 结果: [1, 10, 2, 20, 3, 30]，映射流的 close handler 调用次数: 3
```
<!-- /doctest -->

三个元素的映射流各注册了一个 `onClose` 处理器，并且都在内容放入结果流之后被关闭。

## 版本兼容性

{{Compat java.util.stream.IntStream#flatMap}}

## 参见

- {{Jref java.util.stream.IntStream#map}}：一对一映射
- {{Jref java.util.stream.IntStream#mapToObj}}：映射为对象流
- {{Jref java.util.stream.IntStream#filter}}：只保留部分元素
- [`IntStream`](../index.md)：这个类型的全部成员
