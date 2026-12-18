---
title: min()
compat: java.util.stream.LongStream#min
---

# min()

```java
public abstract OptionalLong min()
```

## 描述

`min` 返回描述本流最小元素的 `OptionalLong`；如果流为空则返回空的 `OptionalLong`。它是终结操作，也是归约的特例，等价于 `reduce(Long::min)`。

## 返回值

返回 `OptionalLong`：流非空时包含按 `long` 数值大小比较得到的最小元素；流为空时返回 `OptionalLong.empty()`。

## 示例

<!-- doctest java/util/stream/LongStream/LongStreamJob026.java#min-basic -->
```java
System.out.println("min: " + LongStream.of(3, 1, 4, 1, 5).min());
// => min: OptionalLong[1]
System.out.println("getAsLong: " + LongStream.of(3, 1, 4, 1, 5).min().getAsLong());
// => getAsLong: 1
System.out.println("空流: " + LongStream.empty().min());
// => 空流: OptionalLong.empty
System.out.println("只有负数: " + LongStream.of(-5, -2, -9).min().getAsLong());
// => 只有负数: -9
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.stream.LongStream#min}}

## 参见

- {{Jref java.util.stream.LongStream#max}}：求最大元素
- {{Jref java.util.stream.LongStream#reduce}}：自定义归约
- {{Jref java.util.stream.LongStream#summaryStatistics}}：一次求出多个统计值
- [`LongStream`](../index.md) —— 这个类型的全部成员
