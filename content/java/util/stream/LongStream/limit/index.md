---
title: limit()
compat: java.util.stream.LongStream#limit
---

# limit()

```java
public abstract LongStream limit(long maximumSize)
```

## 描述

返回截断后的流：长度不超过指定的最大元素个数。

这是短路的、有状态的中间操作（惰性执行）。在顺序流管道里 `limit()` 通常很便宜；但在有序的并行管道里，特别是 `maximumSize` 很大时可能相当昂贵，因为 `limit(n)` 被约束为返回遇到顺序中的前 n 个元素，而不只是任意 n 个。如果语义允许，使用无序源（例如 `generate`）或去掉顺序约束可能显著提速；如果必须与遇到顺序保持一致而并行效率差，改回顺序执行即可。

## 参数

<dl class="api-list">
<dt><code>maximumSize</code></dt>
<dd>流保留的最大元素个数，不能为负数。</dd>
</dl>

## 返回值

返回新的 `LongStream`，最多包含原流的前 `maximumSize` 个元素，顺序不变。原流元素不足时返回全部元素；`maximumSize` 为 0 时得到空流；对无限流也能借此截断成有限流。

## 异常

| 情况 | 抛出的异常 |
|---|---|
| `maximumSize` 为负数 | `IllegalArgumentException` |

## 示例

<!-- doctest java/util/stream/LongStream/LongStreamExtrasCore.java#limit-basic -->
```java
System.out.println("rangeClosed(1, 10).limit(3)：" + LongStream.rangeClosed(1L, 10L).limit(3L).boxed().collect(Collectors.toList()));
// => rangeClosed(1, 10).limit(3)：[1, 2, 3]
System.out.println("不足 5 个时原样保留：" + LongStream.of(1L, 2L).limit(5L).boxed().collect(Collectors.toList()));
// => 不足 5 个时原样保留：[1, 2]
System.out.println("limit(0) 的 count：" + LongStream.rangeClosed(1L, 10L).limit(0L).count());
// => limit(0) 的 count：0
System.out.println("无限流截断：" + LongStream.iterate(1L, n -> n + 1L).limit(4L).boxed().collect(Collectors.toList()));
// => 无限流截断：[1, 2, 3, 4]
try {
    LongStream.of(1L, 2L, 3L).limit(-1L);
} catch (IllegalArgumentException e) {
    System.out.println("负数 limit 抛：IllegalArgumentException，消息 " + e.getMessage());
// => 负数 limit 抛：IllegalArgumentException，消息 -1
}
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.stream.LongStream#limit}}

## 参见

- {{Jref java.util.stream.LongStream#skip}}：跳过开头若干元素
- {{Jref java.util.stream.LongStream#filter}}：按条件筛选
- {{Jref java.util.stream.LongStream#findFirst}}：取第一个元素
- {{Jref java.util.stream.LongStream#iterate}}：常见搭配是截断无限流
- [`LongStream`](../index.md) —— 这个类型的全部成员
