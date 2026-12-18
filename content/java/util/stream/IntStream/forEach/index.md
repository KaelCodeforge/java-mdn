---
title: forEach()
compat: java.util.stream.IntStream#forEach
---

# forEach()

```java
public abstract void forEach(java.util.function.IntConsumer action)
```

## 描述

`IntStream` 的 **`forEach`** 对流中的每个元素执行给定动作。这是终端操作。

对**并行流**，本操作**不保证**遵守流的遇到顺序（遵守顺序会牺牲并行带来的收益）。对任意一个元素，动作在什么时间、由哪个线程执行都由库决定。如果动作访问共享状态，调用方要自己负责提供所需的同步。需要按遇到顺序处理时，用 `forEachOrdered`。

对顺序流（绝大多数串行场景），`forEach` 会按流的顺序依次处理元素。

## 参数

<dl class="api-list">
<dt><code>action</code></dt>
<dd>要应用到每个元素上的非干扰 <code>IntConsumer</code>，例如打印、累加到外部容器等。</dd>
</dl>

## 返回值

没有返回值。

## 示例

**逐个打印元素**

<!-- doctest java/util/stream/IntStream/IntStreamJob023.java#forEach-basic -->
```java
IntStream.of(3, 1, 2).forEach(value -> System.out.println("forEach: " + value));
// => forEach: 3
// => forEach: 1
// => forEach: 2
```
<!-- /doctest -->

顺序流上按元素顺序打印；换成并行流时顺序就不再有保证。

**累加到外部数组**

<!-- doctest java/util/stream/IntStream/IntStreamJob023.java#forEach-accumulate -->
```java
final int[] forEachSum = {0};
IntStream.of(1, 2, 3, 4).forEach(value -> forEachSum[0] += value);
System.out.println("forEach 累加结果: " + forEachSum[0]);
// => forEach 累加结果: 10
```
<!-- /doctest -->

lambda 里给数组元素赋值是在访问外部共享状态，串行执行时不需要额外同步；并行流上则必须自行同步，否则会丢更新。

**空流不执行动作**

<!-- doctest java/util/stream/IntStream/IntStreamJob023.java#forEach-empty -->
```java
final int[] forEachEmptyCalls = {0};
IntStream.empty().forEach(value -> forEachEmptyCalls[0]++);
System.out.println("empty forEach 调用次数: " + forEachEmptyCalls[0]);
// => empty forEach 调用次数: 0
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.stream.IntStream#forEach}}

## 参见

- {{Jref java.util.stream.IntStream#forEachOrdered}}：保证按遇到顺序执行动作
- {{Jref java.util.stream.IntStream#peek}}：中间操作，在元素经过时顺带执行动作
- {{Jref java.util.stream.IntStream#iterator}}：拿到迭代器后自己遍历
- [`IntStream`](../index.md)：这个类型的全部成员
