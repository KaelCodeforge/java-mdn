---
title: forEachOrdered()
compat: java.util.stream.LongStream#forEachOrdered
---

# forEachOrdered()

```java
public abstract void forEachOrdered(java.util.function.LongConsumer action)
```

## 描述

对流中的每个元素执行给定动作，并保证对有定义遇到顺序的流按遇到顺序逐个处理。

这是终结操作。与 `forEach` 不同，即使流是并行的，它也保证每个元素按遇到顺序被处理；代价是并行时可能需要缓冲等待前面的元素，但顺序流上开销很小。

## 参数

<dl class="api-list">
<dt><code>action</code></dt>
<dd>要对每个元素执行的非干扰（non-interfering）动作。</dd>
</dl>

## 返回值

没有返回值。

## 示例

<!-- doctest java/util/stream/LongStream/LongStreamExtrasTerminal.java#forEachOrdered-basic -->
```java
List<Long> ordered = new ArrayList<>();
LongStream.of(4L, 2L, 3L, 1L).forEachOrdered(v -> ordered.add(v));
System.out.println("forEachOrdered 按源顺序：" + ordered);
// => forEachOrdered 按源顺序：[4, 2, 3, 1]
List<Long> parallelOrdered = new ArrayList<>();
LongStream.of(4L, 2L, 3L, 1L).parallel().forEachOrdered(v -> parallelOrdered.add(v));
System.out.println("parallel 下 forEachOrdered 仍按遇到顺序：" + parallelOrdered);
// => parallel 下 forEachOrdered 仍按遇到顺序：[4, 2, 3, 1]
```
<!-- /doctest -->

无论是顺序流还是 `parallel()` 后的并行流，`forEachOrdered` 打印和收集到的顺序都与源顺序 `[4, 2, 3, 1]` 一致。

## 版本兼容性

{{Compat java.util.stream.LongStream#forEachOrdered}}

## 参见

- {{Jref java.util.stream.LongStream#forEach}}：不保证顺序、并行更直接
- {{Jref java.util.stream.LongStream#iterator}}：顺序遍历的另一种方式
- {{Jref java.util.stream.LongStream#sorted}}：需要按大小排序时先排序
- [`LongStream`](../index.md) —— 这个类型的全部成员
