---
title: mapToObj()
compat: java.util.stream.DoubleStream#mapToObj
---

# mapToObj()

```java
public abstract Stream<U> mapToObj(java.util.function.DoubleFunction<? extends U> mapper)
```

## 描述

`DoubleStream` 的 **`mapToObj`** 把流里的每个 `double` 通过给定的 `DoubleFunction` 转换成一个对象，返回一个对象类型的 `Stream<U>`。

这是一个**中间操作**（intermediate operation）：调用时不计算，终止操作执行时才逐个元素应用 `mapper`。`mapper` 必须是无干扰、无状态的函数。

## 参数

<dl class="api-list">
<dt><code>mapper</code></dt>
<dd>无干扰、无状态的函数，对流的每个元素求值，产生新流中的对象元素。返回类型可以实例化为结果流的目标类型 <code>U</code> 或其子类型。</dd>
</dl>

## 返回值

返回一个对象类型的新的 `Stream<U>`，元素是各 `double` 经 `mapper` 转换后的结果。新流是惰性的；空流映射后仍为空流。类型参数 `U` 由调用处根据目标类型推断。

## 示例

**映射成字符串与装箱**

<!-- doctest java/util/stream/DoubleStream/DoubleStreamJob027.java#mapToObj-basic -->
```java
System.out.println("拼字符串: " + Arrays.toString(DoubleStream.of(1.5, 2.5).mapToObj(d -> "v=" + d).toArray()));
// => 拼字符串: [v=1.5, v=2.5]
System.out.println("装箱: " + Arrays.toString(DoubleStream.of(1.5, 2.5).mapToObj(Double::valueOf).toArray()));
// => 装箱: [1.5, 2.5]
System.out.println("空流: " + Arrays.toString(DoubleStream.empty().mapToObj(d -> "x").toArray()));
// => 空流: []
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.stream.DoubleStream#mapToObj}}

## 参见

- {{Jref java.util.stream.DoubleStream#boxed}} —— 直接装箱成 `Stream<Double>`
- {{Jref java.util.stream.DoubleStream#map}} —— 映射成 `double`，仍是数值流
- {{Jref java.util.stream.DoubleStream#mapToInt}} —— 映射成 `int`
- [`DoubleStream`](../index.md) —— 这个类型的全部成员
