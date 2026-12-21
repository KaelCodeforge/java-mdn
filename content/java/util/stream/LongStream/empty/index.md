---
title: empty()
compat: java.util.stream.LongStream#empty
---

# empty()

```java
public static LongStream empty()
```

## 描述

返回一个空的顺序 `LongStream`。

没有参数，也不会抛异常。对空流做终结操作得到的都是中性结果：`count()` 为 `0`、`sum()` 为 `0`、`toArray()` 长度为 `0`、`average()` / `min()` / `max()` 返回空的可选值；`allMatch` 和 `noneMatch` 返回 `true`，`anyMatch` 返回 `false`。

## 返回值

返回不含任何元素的顺序 `LongStream`。

## 示例

<!-- doctest java/util/stream/LongStream/LongStreamExtrasCore.java#empty-basic -->
```java
System.out.println("count = " + LongStream.empty().count());
// => count = 0
System.out.println("toArray 长度 = " + LongStream.empty().toArray().length);
// => toArray 长度 = 0
System.out.println("sum = " + LongStream.empty().sum());
// => sum = 0
System.out.println("average().isPresent() = " + LongStream.empty().average().isPresent());
// => average().isPresent() = false
System.out.println("min().isPresent() = " + LongStream.empty().min().isPresent());
// => min().isPresent() = false
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.stream.LongStream#empty}}

## 参见

- {{Jref java.util.stream.LongStream#of}}：由给定元素创建流
- {{Jref java.util.stream.LongStream#builder}}：空构建器 `build()` 后同样得到空流
- {{Jref java.util.stream.LongStream#concat}}：与空流拼接不改变内容
- [`LongStream`](../index.md) —— 这个类型的全部成员
