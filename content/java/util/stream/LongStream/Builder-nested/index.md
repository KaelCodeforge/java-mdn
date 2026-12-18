---
title: Builder
compat: java.util.stream.LongStream#Builder-nested
---

# Builder

`LongStream` 的可变构建器（嵌套接口）：先逐个添加元素，再调用 `build()` 一次性生成有序的 `LongStream`。通过静态方法 `LongStream.builder()` 获取实例。

## 语法

```java
public static interface Builder extends java.util.function.LongConsumer
```

## 描述

`LongStream.Builder` 继承自 `LongConsumer`，所以可以直接当作消费 `long` 的回调使用。它有明确的生命周期：

- **构建阶段**：可以用 `add(long)` 或 `accept(long)` 往构建器里追加元素，添加的顺序就是之后流里的遇到顺序。`add(long)` 是默认方法，行为等价于先 `accept(t)` 再返回 `this`，因此可以链式调用；`accept(long)` 是 `LongConsumer` 的抽象方法，也可以作为方法引用传给 `forEach` 之类接受 `LongConsumer` 的方法。
- **已构建阶段**：调用 `build()` 会返回包含已添加元素的有序 `LongStream`，同时把构建器切换到已构建状态。此后再次调用 `add`、`accept` 或 `build` 都会抛 `IllegalStateException`。

构建器不是线程安全的，一般在单线程里组装完就立刻 `build()`。只需要几个固定元素时直接 `LongStream.of(...)` 更省事；需要根据循环或条件逐步收集元素时再用 Builder。

## 示例

<!-- doctest java/util/stream/LongStream/LongStreamExtrasCore.java#Builder-basic -->
```java
LongStream.Builder builder = LongStream.builder();
builder.add(1L).add(2L);
builder.accept(3L);
LongStream built = builder.build();
System.out.println("build() 得到的流：" + built.boxed().collect(Collectors.toList()));
// => build() 得到的流：[1, 2, 3]
try {
    builder.add(4L);
} catch (IllegalStateException e) {
    System.out.println("build() 之后再 add 抛：" + e.getClass().getSimpleName());
// => build() 之后再 add 抛：IllegalStateException
}
try {
    builder.build();
} catch (IllegalStateException e) {
    System.out.println("build() 之后再 build 抛：" + e.getClass().getSimpleName());
// => build() 之后再 build 抛：IllegalStateException
}
```
<!-- /doctest -->

`builder.add(1L).add(2L)` 链式追加，`builder.accept(3L)` 作为 `LongConsumer` 追加第三个元素，`build()` 后得到 `[1, 2, 3]`；进入已构建状态后继续 `add` 或 `build` 都会抛 `IllegalStateException`。

## 版本兼容性

{{Compat java.util.stream.LongStream#Builder-nested}}

## 参见

- {{Jref java.util.stream.LongStream#builder}}：获取 Builder 实例的静态方法
- {{Jref java.util.function.LongConsumer#accept}}：Builder 实现的接口方法
- {{Jref java.util.stream.LongStream#of}}：元素已经确定时直接用它
- [`LongStream`](../index.md) —— 这个类型的全部成员
