---
title: builder()
compat: java.util.stream.IntStream#builder
---

# builder()

```java
public static IntStream.Builder builder()
```

## 描述

`IntStream` 的静态方法 **`builder()`** 创建一个新的 `IntStream.Builder`，用于逐个添加 `int` 元素，最后一次性构建有序的 `IntStream`。适合元素需要边计算边添加、或需要按分支条件决定是否追加的场景，避免额外的装箱或集合中转。

构建器上的 `add(int)` 和 `accept(int)` 都能追加元素，`add` 还返回构建器自身以便链式调用；调用 `build()` 后得到按添加顺序排列的 `IntStream`，此后该构建器不能再添加元素，否则抛 `IllegalStateException`。每次调用 `builder()` 都返回相互独立的构建器。

## 返回值

返回一个新的、处于构建阶段的 `IntStream.Builder`，初始不含元素。

## 示例

**逐个添加元素后构建流**

<!-- doctest java/util/stream/IntStream/IntStreamBuilderExtra.java#builder-basic -->
```java
IntStream.Builder builder = IntStream.builder();
builder.add(1);
builder.accept(2);
builder.add(3);
IntStream built = builder.build();
System.out.println("build 后转数组 -> " + Arrays.toString(built.toArray()));
// => build 后转数组 -> [1, 2, 3]
```
<!-- /doctest -->

**链式调用与空构建器**

<!-- doctest java/util/stream/IntStream/IntStreamBuilderExtra.java#builder-chain -->
```java
IntStream.Builder chained = IntStream.builder();
System.out.println("add 返回自身 -> " + (chained.add(1) == chained));
// => add 返回自身 -> true
IntStream chainedStream = chained.add(2).add(3).build();
System.out.println("链式添加后求和 -> " + chainedStream.sum());
// => 链式添加后求和 -> 6
```
<!-- /doctest -->

<!-- doctest java/util/stream/IntStream/IntStreamBuilderExtra.java#builder-empty -->
```java
IntStream emptyBuilt = IntStream.builder().build();
System.out.println("空构建器的元素个数 -> " + emptyBuilt.count());
// => 空构建器的元素个数 -> 0
```
<!-- /doctest -->

**build 之后不能再添加**

<!-- doctest java/util/stream/IntStream/IntStreamBuilderExtra.java#builder-after-build -->
```java
IntStream.Builder once = IntStream.builder();
once.add(1);
IntStream onceStream = once.build();
try {
    once.add(2);
} catch (IllegalStateException e) {
    System.out.println("build 后再 add -> " + e.getClass().getSimpleName());
// => build 后再 add -> IllegalStateException
}
System.out.println("已构建的流不受影响 -> " + onceStream.count());
// => 已构建的流不受影响 -> 1
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.stream.IntStream#builder}}

## 参见

- {{Jref java.util.stream.IntStream#Builder}}：构建器接口及 `add`、`accept`、`build`
- {{Jref java.util.stream.IntStream#of}}：元素已知时直接创建流
- {{Jref java.util.stream.IntStream#empty}}：空流
- [`IntStream`](../index.md) —— 这个类型的全部成员
