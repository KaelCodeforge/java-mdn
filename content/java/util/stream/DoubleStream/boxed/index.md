---
title: boxed()
compat: java.util.stream.DoubleStream#boxed
---

# boxed()

```java
public abstract Stream<Double> boxed()
```

## 描述

`boxed` 返回一个引用类型的 `Stream<Double>`，本流中的每个 `double` 元素都被装箱成 `Double`。这是一个中间操作。

需要装箱后的流参与基于 `Collectors` 或泛型 `Stream` 操作时使用，例如收集到 `List<Double>`。反向拆箱可用 `Stream.mapToDouble`。

## 返回值

返回一个新的 `Stream<Double>`，元素个数和顺序与原流一致，每个元素都是对应的 `Double` 对象。原流不会被修改。

## 示例

<!-- doctest java/util/stream/DoubleStream/DoubleStreamJob026.java#boxed-basic -->
```java
List<Double> boxed = DoubleStream.of(1.5, 2.5, 3.5).boxed().collect(Collectors.toList());
System.out.println("boxed: " + boxed);
// => boxed: [1.5, 2.5, 3.5]
System.out.println("元素类型: " + boxed.get(0).getClass().getSimpleName());
// => 元素类型: Double
System.out.println("空流: " + DoubleStream.empty().boxed().collect(Collectors.toList()));
// => 空流: []
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.stream.DoubleStream#boxed}}

## 参见

- {{Jref java.util.stream.DoubleStream#mapToObj}}：把元素映射成任意对象类型的流
- {{Jref java.util.stream.DoubleStream#iterator}}：返回基础类型迭代器，不装箱
- {{Jref java.util.stream.DoubleStream#collect}}：直接收集到自定义容器
- [`DoubleStream`](../index.md) —— 这个类型的全部成员
