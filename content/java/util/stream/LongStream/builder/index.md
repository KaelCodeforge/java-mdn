---
title: builder()
compat: java.util.stream.LongStream#builder
---

# builder()

```java
public static LongStream.Builder builder()
```

## 描述

`LongStream` 的静态方法 **`builder()`** 创建一个新的 `LongStream.Builder`，用于逐个添加 `long` 元素，最后一次性构建有序的 `LongStream`。适合元素需要边计算边添加、或需要按分支条件决定是否追加的场景，避免额外的装箱或集合中转。

`add(long)` 和 `accept(long)` 都能追加元素，`add` 还返回构建器自身以便链式调用；调用 `build()` 后得到按添加顺序排列的 `LongStream`，此后该构建器不能再添加元素，否则抛 `IllegalStateException`。

## 返回值

返回一个新的、处于构建阶段的 `LongStream.Builder`，初始不含元素；每次调用 `builder()` 都返回相互独立的构建器。

## 示例

**逐个添加元素后构建流**

<!-- doctest java/util/stream/LongStream/LongStreamBuilderExtra.java#builder-basic -->
```java
LongStream.Builder builder = LongStream.builder();
builder.add(1L);
builder.accept(2L);
builder.add(3L);
LongStream built = builder.build();
System.out.println("build 后转数组 -> " + Arrays.toString(built.toArray()));
// => build 后转数组 -> [1, 2, 3]
```
<!-- /doctest -->

**链式调用与空构建器**

<!-- doctest java/util/stream/LongStream/LongStreamBuilderExtra.java#builder-chain -->
```java
LongStream.Builder chained = LongStream.builder();
System.out.println("add 返回自身 -> " + (chained.add(1L) == chained));
// => add 返回自身 -> true
LongStream chainedStream = chained.add(2L).add(3L).build();
System.out.println("链式添加后求和 -> " + chainedStream.sum());
// => 链式添加后求和 -> 6
```
<!-- /doctest -->

<!-- doctest java/util/stream/LongStream/LongStreamBuilderExtra.java#builder-empty -->
```java
LongStream emptyBuilt = LongStream.builder().build();
System.out.println("空构建器的元素个数 -> " + emptyBuilt.count());
// => 空构建器的元素个数 -> 0
```
<!-- /doctest -->

**build 之后不能再添加**

<!-- doctest java/util/stream/LongStream/LongStreamBuilderExtra.java#builder-after-build -->
```java
LongStream.Builder once = LongStream.builder();
once.add(1L);
LongStream onceStream = once.build();
try {
    once.add(2L);
} catch (IllegalStateException e) {
    System.out.println("build 后再 add -> " + e.getClass().getSimpleName());
// => build 后再 add -> IllegalStateException
}
System.out.println("已构建的流不受影响 -> " + onceStream.count());
// => 已构建的流不受影响 -> 1
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.stream.LongStream#builder}}

## 参见

- {{Jref java.util.stream.LongStream#Builder}}：构建器接口及 `add`、`accept`、`build`
- {{Jref java.util.stream.LongStream#of}}：元素已知时直接创建流
- {{Jref java.util.stream.LongStream#empty}}：空流
- [`LongStream`](../index.md) —— 这个类型的全部成员
