---
title: forEachOrdered()
compat: java.util.stream.DoubleStream#forEachOrdered
---

# forEachOrdered()

```java
public abstract void forEachOrdered(java.util.function.DoubleConsumer action)
```

## 描述

`forEachOrdered` 对本流的每个元素执行给定的动作 `action`，并保证：对于定义了遇到顺序的流，每个元素按遇到顺序被处理。它是终结操作。

## 参数

<dl class="api-list">
<dt><code>action</code></dt>
<dd>无干扰的动作（<code>DoubleConsumer</code>），对每个元素执行；若访问共享状态需自行同步。</dd>
</dl>

与 `forEach` 的区别在于：并行流上 `forEachOrdered` 会按遇到顺序逐个执行动作，因此可以安全地向 `ArrayList`、`StringBuffer` 这类非线程安全的容器追加结果（动作本身按顺序执行）；代价是会损失一部分并行性。

## 返回值

没有返回值。

## 示例

<!-- doctest java/util/stream/DoubleStream/DoubleStreamJob026.java#forEachOrdered-basic -->
```java
StringBuffer order = new StringBuffer();
DoubleStream.of(1.0, 2.0, 3.0, 4.0).parallel().forEachOrdered(x -> order.append(x).append(" "));
System.out.println("并行 forEachOrdered: " + order.toString().trim());
// => 并行 forEachOrdered: 1.0 2.0 3.0 4.0
List<Double> ordered = new ArrayList<Double>();
DoubleStream.of(1.5, 2.5).forEachOrdered(ordered::add);
System.out.println("顺序流: " + ordered);
// => 顺序流: [1.5, 2.5]
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.stream.DoubleStream#forEachOrdered}}

## 参见

- {{Jref java.util.stream.DoubleStream#forEach}}：不保证顺序的遍历
- {{Jref java.util.stream.DoubleStream#sequential}}：转为顺序流后再用 <code>forEach</code>
- {{Jref java.util.stream.DoubleStream#collect}}：收集结果
- [`DoubleStream`](../index.md) —— 这个类型的全部成员
