---
title: iterator()
compat: java.util.stream.IntStream#iterator
---

# iterator()

```java
public abstract PrimitiveIterator.OfInt iterator()
```

## 描述

`IntStream` 的 **`iterator`** 返回遍历当前流元素的原始 `int` 迭代器 `PrimitiveIterator.OfInt`。这是终端操作。

`PrimitiveIterator.OfInt` 的 `nextInt()` 返回原始 `int`，避免逐个装箱；它也继承了 `Iterator` 接口，`next()` 返回装箱后的 `Integer`，`forEachRemaining` 可以接受 `IntConsumer` 一次性遍历剩余元素。拿到迭代器后，流由这个迭代器消费，不能再对原流执行其他终端操作。

## 返回值

返回当前流元素的 `PrimitiveIterator.OfInt`。流为空时返回的迭代器 `hasNext()` 为 `false`；迭代器耗尽后再调用 `nextInt()` 或 `next()` 会抛 `NoSuchElementException`。迭代器的实现是延迟的，只在调用消费方法时从流的源中拉取元素。

## 示例

**用 hasNext 和 nextInt 遍历**

<!-- doctest java/util/stream/IntStream/IntStreamJob023.java#iterator-next -->
```java
PrimitiveIterator.OfInt iterator = IntStream.of(4, 5, 6).iterator();
System.out.println("nextInt: " + iterator.nextInt());
// => nextInt: 4
System.out.println("nextInt: " + iterator.nextInt());
// => nextInt: 5
```
<!-- /doctest -->

**next() 返回装箱的 Integer**

<!-- doctest java/util/stream/IntStream/IntStreamJob023.java#iterator-boxed-next -->
```java
PrimitiveIterator.OfInt boxedIterator = IntStream.of(10, 20).iterator();
Integer boxedNext = boxedIterator.next();
System.out.println("next() -> " + boxedNext + "，类型: " + boxedNext.getClass().getSimpleName());
// => next() -> 10，类型: Integer
```
<!-- /doctest -->

**用 forEachRemaining 一次遍历剩余元素**

<!-- doctest java/util/stream/IntStream/IntStreamJob023.java#iterator-forEachRemaining -->
```java
PrimitiveIterator.OfInt remainingIterator = IntStream.of(1, 2, 3).iterator();
remainingIterator.forEachRemaining((IntConsumer) value -> System.out.println("forEachRemaining: " + value));
// => forEachRemaining: 1
// => forEachRemaining: 2
// => forEachRemaining: 3
```
<!-- /doctest -->

`OfInt` 同时有 `forEachRemaining(IntConsumer)` 和继承来的 `forEachRemaining(Consumer<? super Integer>)`，lambda 写法会有重载歧义，显式标注为 `IntConsumer` 即可选中原始版本。

**耗尽后继续取元素**

<!-- doctest java/util/stream/IntStream/IntStreamJob023.java#iterator-exhausted -->
```java
PrimitiveIterator.OfInt exhausted = IntStream.of(7).iterator();
System.out.println("nextInt: " + exhausted.nextInt());
// => nextInt: 7
System.out.println("hasNext: " + exhausted.hasNext());
// => hasNext: false
try {
    exhausted.nextInt();
} catch (NoSuchElementException e) {
    System.out.println("耗尽后 nextInt: " + e.getClass().getSimpleName());
// => 耗尽后 nextInt: NoSuchElementException
}
```
<!-- /doctest -->

**空流的迭代器**

<!-- doctest java/util/stream/IntStream/IntStreamJob023.java#iterator-empty -->
```java
PrimitiveIterator.OfInt emptyIterator = IntStream.empty().iterator();
System.out.println("empty hasNext: " + emptyIterator.hasNext() + "，isPresent: "
        + IntStream.empty().findAny().isPresent());
// => empty hasNext: false，isPresent: false
```
<!-- /doctest -->

`hasNext()` 立即返回 `false`，不会取出任何元素。

## 版本兼容性

{{Compat java.util.stream.IntStream#iterator}}

## 参见

- {{Jref java.util.stream.IntStream#spliterator}}：可拆分的元素分隔器，用于并行遍历
- {{Jref java.util.stream.IntStream#forEach}}：对流执行终端遍历
- {{Jref java.util.stream.IntStream#toArray}}：把元素收集到数组
- [`IntStream`](../index.md)：这个类型的全部成员
