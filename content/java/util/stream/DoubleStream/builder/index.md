---
title: builder()
compat: java.util.stream.DoubleStream#builder
---

# builder()

```java
public static DoubleStream.Builder builder()
```

## 描述

`DoubleStream` 的静态方法 **`builder()`** 创建一个新的 `DoubleStream.Builder`，用于逐个添加 `double` 元素，最后一次性构建有序的 `DoubleStream`。适合元素需要边计算边添加、或需要按分支条件决定是否追加的场景，避免额外的装箱或集合中转。

构建器上的 `add(double)` 和 `accept(double)` 都能追加元素，`add` 还返回构建器自身以便链式调用；调用 `build()` 后得到按添加顺序排列的 `DoubleStream`，此后该构建器不能再添加元素，否则抛 `IllegalStateException`。每次调用 `builder()` 都返回相互独立的构建器。

## 返回值

返回一个新的、处于构建阶段的 `DoubleStream.Builder`，初始不含元素。

## 示例

**逐个添加元素后构建流**

<!-- doctest java/util/stream/DoubleStream/DoubleStreamBuilderExtra.java#builder-basic -->
```java
DoubleStream.Builder builder = DoubleStream.builder();
builder.add(1.5);
builder.accept(2.5);
builder.add(3.5);
DoubleStream built = builder.build();
System.out.println("build 后转数组 -> " + Arrays.toString(built.toArray()));
// => build 后转数组 -> [1.5, 2.5, 3.5]
```
<!-- /doctest -->

**链式调用与空构建器**

<!-- doctest java/util/stream/DoubleStream/DoubleStreamBuilderExtra.java#builder-chain -->
```java
DoubleStream.Builder chained = DoubleStream.builder();
System.out.println("add 返回自身 -> " + (chained.add(1.5) == chained));
// => add 返回自身 -> true
DoubleStream chainedStream = chained.add(2.5).add(3.5).build();
System.out.println("链式添加后求和 -> " + chainedStream.sum());
// => 链式添加后求和 -> 7.5
```
<!-- /doctest -->

<!-- doctest java/util/stream/DoubleStream/DoubleStreamBuilderExtra.java#builder-empty -->
```java
DoubleStream emptyBuilt = DoubleStream.builder().build();
System.out.println("空构建器的元素个数 -> " + emptyBuilt.count());
// => 空构建器的元素个数 -> 0
```
<!-- /doctest -->

**build 之后不能再添加**

<!-- doctest java/util/stream/DoubleStream/DoubleStreamBuilderExtra.java#builder-after-build -->
```java
DoubleStream.Builder once = DoubleStream.builder();
once.add(1.5);
DoubleStream onceStream = once.build();
try {
    once.add(2.5);
} catch (IllegalStateException e) {
    System.out.println("build 后再 add -> " + e.getClass().getSimpleName());
// => build 后再 add -> IllegalStateException
}
System.out.println("已构建的流不受影响 -> " + onceStream.count());
// => 已构建的流不受影响 -> 1
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.stream.DoubleStream#builder}}

## 参见

- {{Jref java.util.stream.DoubleStream#Builder}}：构建器接口及 `add`、`accept`、`build`
- {{Jref java.util.stream.DoubleStream#of}}：元素已知时直接创建流
- {{Jref java.util.stream.DoubleStream#empty}}：空流
- [`DoubleStream`](../index.md) —— 这个类型的全部成员
