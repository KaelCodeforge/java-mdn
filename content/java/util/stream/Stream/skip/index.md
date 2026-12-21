---
title: skip()
compat: java.util.stream.Stream#skip
---

# skip()

```java
public abstract Stream<T> skip(long count)
```

## 描述

`Stream` 的 **`skip`** 跳过流开头的 `n` 个元素，返回由剩余元素组成的流。它常用来分页：跳过前几页的元素，再 `limit` 取一页。

这是**有状态的中间操作**（还带短路性质）：它需要记住已经丢掉了多少个元素；如果流中元素不足 `n` 个，跳完后没有任何元素，结果就是空流。`n` 为 0 时所有元素原样通过。

在有序并行流上，`skip` 必须跳过遭遇顺序中的**前 n 个**而不是任意 n 个，因此 `n` 较大时开销可能很高；如果语义允许，使用无序数据源或先 `unordered()` 可以显著提速，或者改用 `sequential()` 顺序执行。

## 参数

<dl class="api-list">
<dt><code>count</code></dt>
<dd>要跳过的开头元素数量，对应 javadoc 中的 <code>n</code>；必须不小于 0，为负数会抛异常。</dd>
</dl>

## 返回值

返回一条新的 `Stream<T>`，包含原流中从第 `n` 个（从 0 开始计数）元素开始的其余元素；`count` 为 0 时包含全部元素；`count` 大于或等于原流元素个数时返回空流。原流未被消费或修改。

## 异常

| 情况 | 抛出的异常 |
|---|---|
| `count < 0` | `IllegalArgumentException` |

## 示例

<!-- doctest java/util/stream/Stream/StreamJob034.java#skip-basic -->
```java
System.out.println("skip(2)         -> " + Stream.of(1, 2, 3, 4, 5).skip(2).collect(Collectors.toList()));
// => skip(2)         -> [3, 4, 5]
System.out.println("skip(0)         -> " + Stream.of(1, 2, 3).skip(0).collect(Collectors.toList()));
// => skip(0)         -> [1, 2, 3]
System.out.println("skip 超过长度   -> " + Stream.of(1, 2).skip(10).collect(Collectors.toList()));
// => skip 超过长度   -> []
try {
    Stream.of(1, 2, 3).skip(-1);
} catch (IllegalArgumentException ex) {
    System.out.println("skip(-1) -> " + ex.getClass().getName());
// => skip(-1) -> java.lang.IllegalArgumentException
}
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.stream.Stream#skip}}

## 参见

- {{Jref java.util.stream.Stream#limit}}：只保留前 n 个元素
- {{Jref java.util.stream.Stream#filter}}：按条件筛选元素
- {{Jref java.util.stream.Stream#sorted}}：排序后再跳过
- [`Stream`](../index.md)：这个类型的全部成员
