---
title: Builder
compat: java.util.stream.Stream#Builder-nested
---

# Builder

`Stream.Builder` 是 `Stream` 的可变构建器（嵌套接口）：逐个生成元素并添加到构建器里，最后调用 `build()` 一次性生成一条按添加顺序排列的有序 `Stream`。它避免了先用 `ArrayList` 当临时缓冲再转换带来的复制开销。

## 语法

```java
public static interface Builder<T> extends java.util.function.Consumer<T>
```

## 描述

构建器有一个生命周期，分为两个阶段：

| 阶段 | 能做什么 | 方法 |
|---|---|---|
| 构建阶段 | 添加元素 | `accept(T)`、`add(T)` |
| 已构建阶段 | 使用已经建好的流 | `build()` 之后只能使用返回的流 |

在构建阶段，`accept(T)`（来自 `Consumer<T>`）把元素追加到流中；`add(T)` 是默认方法，行为等价于先调用 `accept(t)` 再返回 `this`，因此可以链式调用。调用 `build()` 时创建一个**有序**流，元素就是此前按添加顺序放进去的那些，同时构建器进入已构建状态。

一旦进入已构建状态，再调用 `accept`、`add` 或 `build` 都会抛 `IllegalStateException`；已经构建好的流不受影响。通常不直接创建实现类，而是通过静态方法 `Stream.builder()` 获取构建器实例。

## 示例

**添加元素并 build**

<!-- doctest java/util/stream/Stream/StreamJob033.java#Builder-basic -->
```java
Stream.Builder<String> streamBuilder = Stream.builder();
streamBuilder.add("c");
streamBuilder.accept("a");
streamBuilder.add("b");
System.out.println("build 后的元素: " + streamBuilder.build().collect(Collectors.toList()));
// => build 后的元素: [c, a, b]
```
<!-- /doctest -->

`add`、`accept` 效果相同，接受或添加元素的顺序就是之后流里的遇到顺序。

**add 返回自身，可链式调用**

<!-- doctest java/util/stream/Stream/StreamJob033.java#Builder-add-chain -->
```java
Stream.Builder<String> chainBuilder = Stream.builder();
Stream.Builder<String> returned = chainBuilder.add("x").add("y");
System.out.println("add 返回同一个 builder: " + (returned == chainBuilder));
// => add 返回同一个 builder: true
System.out.println("链式添加后 build: " + chainBuilder.build().collect(Collectors.toList()));
// => 链式添加后 build: [x, y]
```
<!-- /doctest -->

`add` 返回同一个构建器实例，因此可以 `add(...).add(...)` 连写。

**进入已构建状态后再操作会抛异常**

<!-- doctest java/util/stream/Stream/StreamJob033.java#Builder-after-build -->
```java
Stream.Builder<Integer> builtBuilder = Stream.builder();
builtBuilder.add(1);
Stream<Integer> built = builtBuilder.build();
System.out.println("build 结果: " + built.collect(Collectors.toList()));
// => build 结果: [1]
try {
    builtBuilder.add(2);
} catch (IllegalStateException e) {
    System.out.println("build 后再 add: " + e.getClass().getSimpleName());
// => build 后再 add: IllegalStateException
}
try {
    builtBuilder.accept(2);
} catch (IllegalStateException e) {
    System.out.println("build 后再 accept: " + e.getClass().getSimpleName());
// => build 后再 accept: IllegalStateException
}
try {
    builtBuilder.build();
} catch (IllegalStateException e) {
    System.out.println("第二次 build: " + e.getClass().getSimpleName());
// => 第二次 build: IllegalStateException
}
```
<!-- /doctest -->

调用过 `build()` 之后，再 `add`、`accept` 或再次 `build` 都会抛 `IllegalStateException`；已经构建好的流可以正常消费。

**通过 Stream.builder() 获取构建器**

<!-- doctest java/util/stream/Stream/StreamJob033.java#builder-static -->
```java
Stream<String> builtStream = Stream.<String>builder().add("one").add("two").build();
System.out.println("Stream.builder() 构造的流: " + builtStream.collect(Collectors.toList()));
// => Stream.builder() 构造的流: [one, two]
Stream<String> emptyBuilt = Stream.<String>builder().build();
System.out.println("空 builder 构建的流元素个数: " + emptyBuilt.count());
// => 空 builder 构建的流元素个数: 0
```
<!-- /doctest -->

`Stream.builder()` 返回一个新的 `Builder<T>`；空构建器直接 `build()` 得到空流。

## 版本兼容性

{{Compat java.util.stream.Stream#Builder-nested}}

## 参见

- {{Jref java.util.stream.Stream#builder}}：获取一个 `Stream.Builder` 的静态方法
- {{Jref java.util.stream.Stream#of}}：元素已经确定时直接用它，不必经过构建器
- {{Jref java.util.stream.Stream#concat}}：把两个已有的流接起来
- [`Stream`](../index.md)：这个类型的全部成员
