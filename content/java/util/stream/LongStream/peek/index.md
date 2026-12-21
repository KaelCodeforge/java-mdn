---
title: peek()
compat: java.util.stream.LongStream#peek
---

# peek()

```java
public abstract LongStream peek(java.util.function.LongConsumer action)
```

## 描述

`peek` 返回一个流，在从结果流消费元素时，对每个元素额外执行给定的动作 `action`。这是一个中间操作，它是惰性的：没有终结操作时 `action` 一次也不会执行。它主要用来支持调试，观察元素流经流水线某个位置时的值。

在并行流水线中，`action` 可以在上游元素变得可用的任意时间、任意线程上被调用；如果动作修改共享状态，调用方必须自行提供所需的同步。除调试外，常见合法用途是在终结操作触发时顺便记录日志。

## 参数

<dl class="api-list">
<dt><code>action</code></dt>
<dd>无干扰的动作（<code>LongConsumer</code>），在元素被消费时执行；不要在并行流里借它修改共享状态。</dd>
</dl>

## 返回值

返回一个新的 `LongStream`，元素与原流完全相同，只是在消费过程中顺带执行 `action`。

## 示例

<!-- doctest java/util/stream/LongStream/LongStreamJob026.java#peek-basic -->
```java
List<Long> peeked = new ArrayList<Long>();
long total = LongStream.of(1, 2, 3, 4)
        .filter(e -> e > 2)
        .peek(e -> peeked.add(e))
        .map(e -> e * e)
        .sum();
System.out.println("sum: " + total);
// => sum: 25
System.out.println("peek 看到: " + peeked);
// => peek 看到: [3, 4]
List<Long> lazy = new ArrayList<Long>();
LongStream.of(1, 2, 3).peek(e -> lazy.add(e));
System.out.println("没有终结操作时 peek 执行次数: " + lazy.size());
// => 没有终结操作时 peek 执行次数: 0
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.stream.LongStream#peek}}

## 参见

- {{Jref java.util.stream.LongStream#forEach}}：终结操作，对每个元素执行动作
- {{Jref java.util.stream.LongStream#filter}}：只保留满足条件的元素
- {{Jref java.util.stream.LongStream#map}}：对每个元素做变换
- [`LongStream`](../index.md) —— 这个类型的全部成员
