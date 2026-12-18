---
title: forEach()
compat: java.util.stream.LongStream#forEach
---

# forEach()

```java
public abstract void forEach(java.util.function.LongConsumer action)
```

## 描述

对流中的每个元素执行给定动作。

这是终结操作。在并行流管道中，此操作**不保证**遵守流的遇到顺序（要保证顺序会牺牲并行的收益）：对任意元素，动作在什么时间、由哪个线程执行都由库决定。如果动作访问共享状态，调用方需要自行提供所需的同步。顺序流通常按遇到顺序执行，但需要明确保证顺序时应使用 `forEachOrdered`。另外不要用它去修改产生该流的数据源（非干扰要求）。

## 参数

<dl class="api-list">
<dt><code>action</code></dt>
<dd>要对每个元素执行的非干扰（non-interfering）动作。</dd>
</dl>

## 返回值

没有返回值。

## 示例

<!-- doctest java/util/stream/LongStream/LongStreamExtrasTerminal.java#forEach-basic -->
```java
List<Long> visited = new ArrayList<>();
LongStream.of(1L, 2L, 3L).forEach(v -> visited.add(v));
System.out.println("forEach 访问到的元素：" + visited);
// => forEach 访问到的元素：[1, 2, 3]
long[] total = {0L};
LongStream.rangeClosed(1L, 4L).forEach(v -> total[0] += v);
System.out.println("forEach 累加 1..4 = " + total[0]);
// => forEach 累加 1..4 = 10
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.stream.LongStream#forEach}}

## 参见

- {{Jref java.util.stream.LongStream#forEachOrdered}}：保证按遇到顺序执行
- {{Jref java.util.stream.LongStream#peek}}：中间操作版的“顺带看一眼”
- {{Jref java.util.stream.LongStream#iterator}}：手动逐个取元素的另一种方式
- [`LongStream`](../index.md) —— 这个类型的全部成员
