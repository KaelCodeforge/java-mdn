---
title: peek()
compat: java.util.stream.DoubleStream#peek
---

# peek()

```java
public abstract DoubleStream peek(java.util.function.DoubleConsumer action)
```

## 描述

`DoubleStream` 的 **`peek`** 返回一个与原流元素相同的新流；当元素从结果流中被消费时，会对每个元素额外执行给定的动作。

这是**中间操作**（intermediate operation）。它的主要用途是调试：观察元素在流水线某个节点上流过的值。动作只会在终止操作消费元素时执行，没有终止操作就什么也不会发生；短路终止操作可能只让动作看到部分元素。对并行流，动作可能在任意时间、任意线程中被调用，如果动作修改共享状态，调用方必须提供必要的同步。

## 参数

<dl class="api-list">
<dt><code>action</code></dt>
<dd>无干扰的动作，在元素被从流中消费时对每个元素执行。</dd>
</dl>

## 返回值

返回一个元素与原流相同的新 `DoubleStream`；动作不会改变元素本身。原流被消费后，新流不能再重复使用。返回的流不是原流本身（每个中间操作产生新的流水线阶段）。

## 示例

**调试时观察流水线中的元素**

<!-- doctest java/util/stream/DoubleStream/DoubleStreamJob027.java#peek-basic -->
```java
StringBuilder seen = new StringBuilder();
double total = DoubleStream.of(1.0, 2.0, 3.0).peek(d -> seen.append(d).append(' ')).sum();
System.out.println("peek 记录: " + seen.toString().trim());
// => peek 记录: 1.0 2.0 3.0
System.out.println("sum: " + total);
// => sum: 6.0
```
<!-- /doctest -->

**没有终止操作时不执行**

<!-- doctest java/util/stream/DoubleStream/DoubleStreamJob027.java#peek-lazy -->
```java
StringBuilder lazy = new StringBuilder();
DoubleStream.of(1.0, 2.0).peek(d -> lazy.append(d).append('-'));
System.out.println("没有终止操作时 peek 不执行: [" + lazy + "]");
// => 没有终止操作时 peek 不执行: []
DoubleStream.of(1.0, 2.0).peek(d -> lazy.append(d).append('-')).toArray();
System.out.println("执行终止操作后: " + lazy);
// => 执行终止操作后: 1.0-2.0-
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.stream.DoubleStream#peek}}

## 参见

- {{Jref java.util.stream.DoubleStream#map}} —— 映射每个元素
- {{Jref java.util.stream.DoubleStream#forEach}} —— 终止操作，逐个消费元素
- {{Jref java.util.stream.DoubleStream#forEachOrdered}} —— 按遇到顺序消费元素
- [`DoubleStream`](../index.md) —— 这个类型的全部成员
