---
title: mapToInt()
compat: java.util.stream.DoubleStream#mapToInt
---

# mapToInt()

```java
public abstract IntStream mapToInt(java.util.function.DoubleToIntFunction mapper)
```

## 描述

`DoubleStream` 的 **`mapToInt`** 把流里的每个 `double` 通过给定的 `DoubleToIntFunction` 转成 `int`，返回一个新的 `IntStream`。

这是一个**中间操作**（intermediate operation）：调用时不会立即计算，直到执行终止操作时，映射函数才会依次作用在流过的元素上。传入的 `mapper` 必须是无干扰、无状态的函数。

## 参数

<dl class="api-list">
<dt><code>mapper</code></dt>
<dd>无干扰、无状态的函数，对流的每个元素求值，决定映射后的 <code>int</code> 值。</dd>
</dl>

## 返回值

返回一个由映射结果组成的新的 `IntStream`（类型为 `IntStream`，不是 `DoubleStream` 本身）。新流是惰性的，映射何时执行由后续的终止操作决定；对空流调用映射后得到的仍是空流。映射函数里从 `double` 转 `int` 的取整方式由 `mapper` 自己决定（例如直接强转会向零截断）。

## 示例

**转换与空流**

<!-- doctest java/util/stream/DoubleStream/DoubleStreamJob027.java#mapToInt-basic -->
```java
System.out.println("截断取整: " + Arrays.toString(DoubleStream.of(1.9, -1.9, 2.1).mapToInt(d -> (int) d).toArray()));
// => 截断取整: [1, -1, 2]
System.out.println("四舍五入: " + Arrays.toString(DoubleStream.of(1.4, 1.5, 2.6).mapToInt(d -> (int) Math.round(d)).toArray()));
// => 四舍五入: [1, 2, 3]
System.out.println("空流: " + Arrays.toString(DoubleStream.empty().mapToInt(d -> (int) d).toArray()));
// => 空流: []
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.stream.DoubleStream#mapToInt}}

## 参见

- {{Jref java.util.stream.DoubleStream#map}} —— 映射成 `double`，留在 `DoubleStream`
- {{Jref java.util.stream.DoubleStream#mapToLong}} —— 映射成 `long`
- {{Jref java.util.stream.DoubleStream#mapToObj}} —— 映射成对象，得到 `Stream<U>`
- [`DoubleStream`](../index.md) —— 这个类型的全部成员
