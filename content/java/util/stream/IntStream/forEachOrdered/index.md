---
title: forEachOrdered()
compat: java.util.stream.IntStream#forEachOrdered
---

# forEachOrdered()

```java
public abstract void forEachOrdered(java.util.function.IntConsumer action)
```

## 描述

`IntStream` 的 **`forEachOrdered`** 对流中的每个元素执行给定动作，并且**保证**对有明确遇到顺序的流按遇到顺序逐个处理元素。这是终端操作。

它与 `forEach` 的区别只在顺序保证上：并行流上 `forEach` 可能以任意顺序、在任意线程执行动作，而 `forEachOrdered` 即使在并行流上也会按原流的遇到顺序处理（必要时会牺牲一部分并行收益）。

## 参数

<dl class="api-list">
<dt><code>action</code></dt>
<dd>要应用到每个元素上的非干扰 <code>IntConsumer</code>。</dd>
</dl>

## 返回值

没有返回值。

## 示例

**顺序流上按顺序执行**

<!-- doctest java/util/stream/IntStream/IntStreamJob023.java#forEachOrdered-basic -->
```java
IntStream.of(3, 1, 2).forEachOrdered(value -> System.out.println("forEachOrdered: " + value));
// => forEachOrdered: 3
// => forEachOrdered: 1
// => forEachOrdered: 2
```
<!-- /doctest -->

**并行流上也保证顺序**

<!-- doctest java/util/stream/IntStream/IntStreamJob023.java#forEachOrdered-parallel -->
```java
IntStream.range(1, 6).parallel().forEachOrdered(value -> System.out.println("parallel forEachOrdered: " + value));
// => parallel forEachOrdered: 1
// => parallel forEachOrdered: 2
// => parallel forEachOrdered: 3
// => parallel forEachOrdered: 4
// => parallel forEachOrdered: 5
```
<!-- /doctest -->

`parallel()` 之后的流通常是分段并行处理的，但 `forEachOrdered` 输出的仍然是 `1` 到 `5` 的原始顺序。

**空流不执行动作**

<!-- doctest java/util/stream/IntStream/IntStreamJob023.java#forEachOrdered-empty -->
```java
final int[] orderedEmptyCalls = {0};
IntStream.empty().forEachOrdered(value -> orderedEmptyCalls[0]++);
System.out.println("empty forEachOrdered 调用次数: " + orderedEmptyCalls[0]);
// => empty forEachOrdered 调用次数: 0
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.stream.IntStream#forEachOrdered}}

## 参见

- {{Jref java.util.stream.IntStream#forEach}}：不保证顺序的遍历
- {{Jref java.util.stream.IntStream#peek}}：在流的中间阶段顺带执行动作
- {{Jref java.util.stream.IntStream#sequential}}：转为顺序流
- [`IntStream`](../index.md)：这个类型的全部成员
