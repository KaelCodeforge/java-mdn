---
title: Builder
compat: java.util.stream.DoubleStream#Builder-nested
---

# Builder

`DoubleStream.Builder` 是 `DoubleStream` 的可变构建器接口：在构建阶段逐个添加 `double` 元素，最后调用 `build()` 生成一个有序的 `DoubleStream`，流中的元素顺序就是添加顺序。

## 语法

```java
public static interface Builder extends java.util.function.DoubleConsumer
```

## 描述

`Builder` 继承自 `DoubleConsumer`，可以直接当作消费 `double` 元素的动作使用。它有一个生命周期：调用 `build()` 之前处于构建阶段，可以继续添加元素；调用 `build()` 之后进入已构建阶段，此后任何添加元素的操作都会抛出 `IllegalStateException`（没有具体消息）。

接口上的方法：

- `accept(double t)`：继承自 `DoubleConsumer`，把一个元素添加到正在构建的流中；若构建器已进入已构建阶段则抛出 `IllegalStateException`。
- `add(double t)`：默认方法，行为等价于 `accept(t)` 后返回 `this`，便于链式调用；若已进入已构建阶段同样抛出 `IllegalStateException`。
- `build()`：生成流并让构建器进入已构建阶段；返回的流按添加顺序包含此前加入的全部元素。对已构建的构建器再次调用 `build()` 也会抛出 `IllegalStateException`。

通常不需要自己实现该接口，通过静态工厂方法 `DoubleStream.builder()` 获取实例即可；只需要几个已知元素时，`DoubleStream.of(...)` 更直接。`DoubleStream` 中对应的工厂方法是 `builder()`。

## 示例

<!-- doctest java/util/stream/DoubleStream/DoubleStreamJob026.java#builder-basic -->
```java
DoubleStream.Builder builder = DoubleStream.builder();
builder.add(1.5).add(2.5);
builder.accept(3.5);
DoubleStream built = builder.build();
System.out.println("build 结果: " + Arrays.toString(built.toArray()));
// => build 结果: [1.5, 2.5, 3.5]
System.out.println("builder 是接口实例: " + (builder instanceof DoubleStream.Builder));
// => builder 是接口实例: true
```
<!-- /doctest -->

**已构建状态下再添加元素**

<!-- doctest java/util/stream/DoubleStream/DoubleStreamJob026.java#builder-built-state -->
```java
DoubleStream.Builder used = DoubleStream.builder();
used.add(1.0);
used.build();
try {
    used.add(2.0);
} catch (IllegalStateException ex) {
    System.out.println("build 后再 add -> " + ex.getClass().getSimpleName());
// => build 后再 add -> IllegalStateException
    System.out.println("message: " + ex.getMessage());
// => message: null
}
try {
    used.accept(3.0);
} catch (IllegalStateException ex) {
    System.out.println("build 后再 accept -> " + ex.getClass().getSimpleName());
// => build 后再 accept -> IllegalStateException
}
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.stream.DoubleStream#Builder-nested}}

## 参见

- `DoubleStream.builder()`：获取一个新的构建器实例
- `accept(double t)`：从 `DoubleConsumer` 继承的添加方法
- `build()`：构建流并结束构建阶段
- [`DoubleStream`](../index.md) —— 这个类型的全部成员
