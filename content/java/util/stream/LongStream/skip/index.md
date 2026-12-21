---
title: skip()
compat: java.util.stream.LongStream#skip
---

# skip()

```java
public abstract LongStream skip(long count)
```

## 描述

`skip` 返回丢弃本流前 `count` 个元素后剩余元素组成的流；如果流中元素少于 `count` 个，则返回空流。它是一个有状态中间操作，需要维护已经跳过的元素计数。

## 参数

<dl class="api-list">
<dt><code>count</code></dt>
<dd>要跳过的开头元素个数。</dd>
</dl>

## 返回值

返回一个新的 `LongStream`，包含原流从第 `count` 个元素（从 0 开始计数）起的剩余元素；`count` 为 0 时返回等价于原流的流，`count` 大于或等于元素个数时返回空流。原流不会被修改。

## 异常

| 情况 | 抛出的异常 |
|---|---|
| `count < 0` | `IllegalArgumentException` |

在有序并行流水线中，`skip(n)` 被约束为跳过遇到顺序中的前 n 个元素，而不是任意 n 个，因此 `n` 较大时开销可能很高；如果语义允许，对无序流或去掉排序约束后再跳过可以明显加速。

## 示例

<!-- doctest java/util/stream/LongStream/LongStreamJob026.java#skip-basic -->
```java
System.out.println("skip(2): " + Arrays.toString(LongStream.range(1, 6).skip(2).toArray()));
// => skip(2): [3, 4, 5]
System.out.println("skip(0): " + Arrays.toString(LongStream.range(1, 4).skip(0).toArray()));
// => skip(0): [1, 2, 3]
System.out.println("skip 超过元素个数: " + Arrays.toString(LongStream.range(1, 4).skip(5).toArray()));
// => skip 超过元素个数: []
System.out.println("skip 刚好取完: " + Arrays.toString(LongStream.range(1, 4).skip(3).toArray()));
// => skip 刚好取完: []
```
<!-- /doctest -->

**负数参数**

<!-- doctest java/util/stream/LongStream/LongStreamJob026.java#skip-negative -->
```java
try {
    LongStream.range(1, 4).skip(-1).toArray();
} catch (IllegalArgumentException ex) {
    System.out.println("skip(-1) -> " + ex.getClass().getName());
// => skip(-1) -> java.lang.IllegalArgumentException
    System.out.println("message: " + ex.getMessage());
// => message: -1
}
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.stream.LongStream#skip}}

## 参见

- {{Jref java.util.stream.LongStream#limit}}：只取前若干个元素
- {{Jref java.util.stream.LongStream#filter}}：按条件筛选元素
- {{Jref java.util.stream.LongStream#peek}}：调试时查看流经的元素
- [`LongStream`](../index.md) —— 这个类型的全部成员
