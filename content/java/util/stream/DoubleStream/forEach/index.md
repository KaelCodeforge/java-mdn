---
title: forEach()
compat: java.util.stream.DoubleStream#forEach
---

# forEach()

```java
public abstract void forEach(java.util.function.DoubleConsumer action)
```

## 描述

`forEach` 对本流的每个元素执行给定的动作 `action`。它是终结操作。对于并行流，这个操作**不**保证遵守流的遇到顺序，因为遵守顺序会牺牲并行带来的好处；对任意给定元素，动作可以在库选择的任意时间、任意线程上执行。如果动作访问共享状态，需要由调用方负责提供所需的同步。

## 参数

<dl class="api-list">
<dt><code>action</code></dt>
<dd>无干扰的动作（<code>DoubleConsumer</code>），对每个元素执行；若访问共享状态需自行同步。</dd>
</dl>

需要按遇到顺序执行时用 `forEachOrdered`；需要收集结果时通常更适合用 `collect` 或 `reduce`，避免通过副作用修改外部集合。

## 返回值

没有返回值。

## 示例

<!-- doctest java/util/stream/DoubleStream/DoubleStreamJob026.java#forEach-basic -->
```java
List<Double> visited = new ArrayList<Double>();
DoubleStream.of(1.5, 2.5, 3.5).forEach(visited::add);
System.out.println("顺序流: " + visited);
// => 顺序流: [1.5, 2.5, 3.5]
StringJoiner joiner = new StringJoiner(", ");
DoubleStream.of(1.0, 2.0).forEach(x -> joiner.add(String.valueOf(x)));
System.out.println("拼接: " + joiner);
// => 拼接: 1.0, 2.0
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.stream.DoubleStream#forEach}}

## 参见

- {{Jref java.util.stream.DoubleStream#forEachOrdered}}：保证按遇到顺序执行动作
- {{Jref java.util.stream.DoubleStream#peek}}：中间操作中的调试动作
- {{Jref java.util.stream.DoubleStream#collect}}：把元素收集到容器
- [`DoubleStream`](../index.md) —— 这个类型的全部成员
