---
title: Builder
compat: java.util.stream.IntStream#Builder-nested
---

# Builder

`IntStream.Builder` 是 `IntStream` 的可变构建器：先往里面逐个添加 `int` 元素，最后调用 `build()` 得到一个按添加顺序排列的 `IntStream`。

## 语法

```java
public static interface Builder extends java.util.function.IntConsumer
```

## 描述

构建器有一个生命周期，分为两个阶段：

| 阶段 | 能做什么 | 方法 |
|---|---|---|
| 构建阶段 | 添加元素 | `accept(int)`、`add(int)` |
| 已构建阶段 | 读取已经建好的流 | `build()` 之后只能使用返回的流 |

在构建阶段调用 `add` 或 `accept` 往构建器里追加元素；调用 `build()` 时创建一个**有序**流，元素就是此前按添加顺序放进去的那些。`build()` 一旦被调用，构建器就进入已构建状态，之后再调用 `accept`、`add` 或 `build` 都会抛 `IllegalStateException`。

因为 `Builder` 继承了 `IntConsumer`，它可以直接当作消费 `int` 的函数式接口使用，例如把 `IntStream` 的元素喂给一个构建器；`accept(int)` 就是 `IntConsumer` 的方法，负责添加元素；`add(int)` 是默认方法，先调用 `accept` 再返回 `this`，所以可以链式调用。

通常不直接 `new` 一个构建器，而是通过静态方法 {{Jref java.util.stream.IntStream#builder}} 获取。

## 示例

**添加元素并 build**

<!-- doctest java/util/stream/IntStream/IntStreamJob023.java#Builder-build -->
```java
IntStream.Builder streamBuilder = IntStream.builder();
streamBuilder.add(3);
streamBuilder.accept(1);
streamBuilder.add(2);
System.out.println("build 后的元素: " + Arrays.toString(streamBuilder.build().toArray()));
// => build 后的元素: [3, 1, 2]
```
<!-- /doctest -->

`add` 与 `accept` 效果相同，流的顺序就是添加顺序。

**add 返回自身，可链式调用**

<!-- doctest java/util/stream/IntStream/IntStreamJob023.java#Builder-add-chain -->
```java
IntStream.Builder chainBuilder = IntStream.builder();
IntStream.Builder returned = chainBuilder.add(10).add(20);
System.out.println("add 返回同一个 builder: " + (returned == chainBuilder));
// => add 返回同一个 builder: true
System.out.println("链式添加后 build: " + Arrays.toString(chainBuilder.build().toArray()));
// => 链式添加后 build: [10, 20]
```
<!-- /doctest -->

`add` 返回的就是同一个构建器实例，因此可以 `add(...).add(...)` 连写。

**进入已构建状态后再操作会抛异常**

<!-- doctest java/util/stream/IntStream/IntStreamJob023.java#Builder-after-build -->
```java
IntStream.Builder builtBuilder = IntStream.builder();
builtBuilder.add(1);
IntStream built = builtBuilder.build();
System.out.println("build 结果: " + Arrays.toString(built.toArray()));
// => build 结果: [1]
try {
    builtBuilder.add(2);
} catch (IllegalStateException e) {
    System.out.println("build 后再 add: " + e.getClass().getSimpleName());
// => build 后再 add: IllegalStateException
}
try {
    builtBuilder.build();
} catch (IllegalStateException e) {
    System.out.println("第二次 build: " + e.getClass().getSimpleName());
// => 第二次 build: IllegalStateException
}
```
<!-- /doctest -->

调用过 `build()` 之后，再 `add` 或再次 `build` 都会抛 `IllegalStateException`；已经构建好的流不受影响。

## 版本兼容性

{{Compat java.util.stream.IntStream#Builder-nested}}

## 参见

- {{Jref java.util.stream.IntStream#builder}}：获取一个 `IntStream.Builder` 的静态方法
- {{Jref java.util.stream.IntStream#of}}：元素已经确定时直接用它，不必经过构建器
- {{Jref java.util.stream.IntStream#concat}}：把两个已有的流接起来
- [`IntStream`](../index.md)：这个类型的全部成员
