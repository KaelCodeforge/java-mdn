---
title: peek()
compat: java.util.stream.IntStream#peek
---

# peek()

```java
public abstract IntStream peek(java.util.function.IntConsumer action)
```

## 描述

`IntStream` 的 **`peek(IntConsumer)`** 返回一个与原流元素相同的流，并在元素从结果流被消费时附带执行给定的动作。它是**中间操作**，主要用途是调试：在管道中间观察流过的元素。

`peek` 是惰性的：没有终端操作时 `action` 一次也不会执行；只有当终端操作真正拉取元素时才逐个触发，短路操作（如 `anyMatch`、`limit`）可能只触发前面几个元素的 `action`。在顺序管道里，`action` 按遇到顺序对每个被消费的元素恰好调用一次。在并行管道里，元素可能在任意时间、任意线程被处理，动作的执行顺序不确定，修改共享状态前必须同步。

## 参数

<dl class="api-list">
<dt><code>action</code></dt>
<dd>元素被消费时执行的动作（<code>IntConsumer</code>），应当不干扰流的数据源；如果它修改共享状态，调用方要自行同步。</dd>
</dl>

## 返回值

返回一个包含原流全部元素的新 `IntStream`，元素本身不变。

## 示例

**调试管道：观察过滤与映射前后的元素**

<!-- doctest java/util/stream/IntStream/IntStreamJob24.java#peek-basic -->
```java
StringBuilder seen = new StringBuilder();
int peekSum = IntStream.of(1, 2, 3, 4)
        .filter(e -> e > 2)
        .peek(e -> seen.append("filtered=").append(e).append(' '))
        .map(e -> e * e)
        .peek(e -> seen.append("mapped=").append(e).append(' '))
        .sum();
System.out.println("peek 依次看到: " + seen.toString().trim());
// => peek 依次看到: filtered=3 mapped=9 filtered=4 mapped=16
System.out.println("sum: " + peekSum);
// => sum: 25
```
<!-- /doctest -->

**惰性：没有终端操作就不执行**

<!-- doctest java/util/stream/IntStream/IntStreamJob24.java#peek-lazy -->
```java
int[] peekCalls = {0};
IntStream lazy = IntStream.of(1, 2, 3).peek(x -> peekCalls[0]++);
System.out.println("还没有终端操作，peek 调用次数: " + peekCalls[0]);
// => 还没有终端操作，peek 调用次数: 0
int total = lazy.sum();
System.out.println("sum() 之后 peek 调用次数: " + peekCalls[0]);
// => sum() 之后 peek 调用次数: 3
System.out.println("sum: " + total);
// => sum: 6
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.stream.IntStream#peek}}

## 参见

- {{Jref java.util.stream.IntStream#map}}：真正的元素变换
- {{Jref java.util.stream.IntStream#filter}}：筛选元素
- {{Jref java.util.stream.IntStream#forEach}}：终端操作，消费全部元素
- [`IntStream`](../index.md)：这个类型的全部成员
