---
title: count()
compat: java.util.stream.Stream#count
---

# count()

```java
public abstract long count()
```

## 描述

`Stream` 的 **`count`** 返回流中元素的个数，是终端操作。它是归约的特例，等价于 `mapToLong(e -> 1L).sum()`。

中间操作会先影响元素个数再计数，例如 `filter` 之后计的是过滤后剩余的元素。`count` 会消费整条流，执行后同一个流实例不能再进行另一次终端操作。

## 返回值

返回流中元素的个数，类型为 `long`；空流返回 `0`。

## 示例

**基本计数**

<!-- doctest java/util/stream/Stream/StreamJob033.java#count-basic -->
```java
System.out.println("Stream.of(1, 2, 3, 4).count() = " + Stream.of(1, 2, 3, 4).count());
// => Stream.of(1, 2, 3, 4).count() = 4
```
<!-- /doctest -->

**空流**

<!-- doctest java/util/stream/Stream/StreamJob033.java#count-empty -->
```java
System.out.println("empty.count() = " + Stream.empty().count());
// => empty.count() = 0
```
<!-- /doctest -->

**过滤、去重后的计数**

<!-- doctest java/util/stream/Stream/StreamJob033.java#count-filter -->
```java
long evenCount = Stream.of(1, 2, 3, 4, 5, 6)
        .filter(n -> n % 2 == 0)
        .count();
System.out.println("偶数个数 = " + evenCount);
// => 偶数个数 = 3
System.out.println("去重后个数 = " + Stream.of("a", "b", "a").distinct().count());
// => 去重后个数 = 2
```
<!-- /doctest -->

**终结操作会消费流**

<!-- doctest java/util/stream/Stream/StreamJob033.java#count-terminal -->
```java
Stream<String> counted = Stream.of("a", "b").filter(s -> true);
System.out.println("第一次 count: " + counted.count());
// => 第一次 count: 2
try {
    counted.count();
} catch (IllegalStateException e) {
    System.out.println("流再次被消费: " + e.getClass().getSimpleName());
// => 流再次被消费: IllegalStateException
}
```
<!-- /doctest -->

流被终结操作消费后再次调用 `count`，实现检测到重用会抛 `IllegalStateException`；需要重新统计时从数据源重新创建流。

## 版本兼容性

{{Compat java.util.stream.Stream#count}}

## 参见

- {{Jref java.util.stream.Stream#filter}}：过滤后再计数
- {{Jref java.util.stream.Stream#distinct}}：去重后再计数
- {{Jref java.util.stream.Stream#collect}}：把元素收集成容器
- {{Jref java.util.stream.Stream#limit}}：截断长度
- [`Stream`](../index.md)：这个类型的全部成员
