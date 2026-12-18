---
title: asLongStream()
compat: java.util.stream.IntStream#asLongStream
---

# asLongStream()

```java
public abstract LongStream asLongStream()
```

## 描述

`IntStream` 的 **`asLongStream`** 返回一个 `LongStream`，其元素是当前流中的每个 `int` 转换为 `long` 后的结果。这是中间操作，延迟执行。

转换后的 `LongStream` 可以用 `long` 运算，例如把多个 `Integer.MAX_VALUE` 相加时不会再像 `int` 那样溢出。

## 返回值

返回一个**新的** `LongStream`，每个元素按拓宽原始类型转换由 `int` 变为 `long`。原流不会被修改，调用本方法不会开始消费元素；空流得到空的 `LongStream`。

## 示例

**转换元素类型**

<!-- doctest java/util/stream/IntStream/IntStreamJob023.java#asLongStream-basic -->
```java
long[] longs = IntStream.of(-1, 0, 3).asLongStream().toArray();
System.out.println("asLongStream: " + Arrays.toString(longs));
// => asLongStream: [-1, 0, 3]
```
<!-- /doctest -->

**转换为 long 后求和**

<!-- doctest java/util/stream/IntStream/IntStreamJob023.java#asLongStream-sum -->
```java
long longSum = IntStream.rangeClosed(1, 4).asLongStream().sum();
System.out.println("asLongStream().sum(): " + longSum);
// => asLongStream().sum(): 10
```
<!-- /doctest -->

`LongStream.sum()` 返回 `long`。

**避免 int 求和溢出**

<!-- doctest java/util/stream/IntStream/IntStreamJob023.java#asLongStream-large -->
```java
int intSum = IntStream.of(Integer.MAX_VALUE, Integer.MAX_VALUE).sum();
long exactSum = IntStream.of(Integer.MAX_VALUE, Integer.MAX_VALUE).asLongStream().sum();
System.out.println("int sum 溢出: " + intSum + "，long sum: " + exactSum);
// => int sum 溢出: -2，long sum: 4294967294
```
<!-- /doctest -->

两个 `Integer.MAX_VALUE` 在 `int` 中相加溢出为 `-2`；先转为 `long` 再求和得到正确结果 `4294967294`。

## 版本兼容性

{{Compat java.util.stream.IntStream#asLongStream}}

## 参见

- {{Jref java.util.stream.IntStream#asDoubleStream}}：转换为 `DoubleStream`
- {{Jref java.util.stream.IntStream#boxed}}：装箱为 `Stream<Integer>`
- {{Jref java.util.stream.IntStream#mapToLong}}：把每个元素映射为新的 `long`
- [`IntStream`](../index.md)：这个类型的全部成员
