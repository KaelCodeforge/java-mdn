---
title: skip()
compat: java.util.stream.IntStream#skip
---

# skip()

```java
public abstract IntStream skip(long count)
```

## 描述

`IntStream` 的 **`skip(long)`** 丢弃流开头的 `count` 个元素，返回由剩余元素组成的新流。它是**有状态的中间操作**：必须记住已经跳过了多少个，才能决定从哪个元素开始放行。

顺序管道里 `skip` 通常很便宜；有序并行管道里 `count` 很大时开销可能很高，因为要跳过的是遇到顺序里的**前** `count` 个元素。若不在乎顺序，可用无序源或解除顺序约束来换取并行加速；必须保序又遇到并行性能问题时，可以 `sequential()` 切回串行。

`skip` 和 {{Jref java.util.stream.IntStream#limit}} 正好互补：先 `skip(m)` 再 `limit(n)` 就是取下标 `[m, m + n)` 的一段。

流本身是惰性的，在终端操作执行前不会真的跳过。

## 参数

<dl class="api-list">
<dt><code>count</code></dt>
<dd>开头要跳过的元素个数，必须是非负数。</dd>
</dl>

## 返回值

返回跳过前 `count` 个元素后的新 `IntStream`。

- 流中元素不足 `count` 个时，返回空流；
- `count` 为 `0` 时返回全部元素；
- 返回的流保留原有遇到顺序，只丢弃前 `count` 个。

## 异常

| 情况 | 抛出的异常 |
|---|---|
| `count` 为负数 | `IllegalArgumentException` |

## 示例

**基本用法与边界**

<!-- doctest java/util/stream/IntStream/IntStreamJob24.java#skip-basic -->
```java
System.out.println("rangeClosed(1, 5).skip(2): " + Arrays.toString(IntStream.rangeClosed(1, 5).skip(2).toArray()));
// => rangeClosed(1, 5).skip(2): [3, 4, 5]
System.out.println("skip(0) 原样: " + Arrays.toString(IntStream.of(1, 2, 3).skip(0).toArray()));
// => skip(0) 原样: [1, 2, 3]
System.out.println("skip 超过长度得到空流: " + Arrays.toString(IntStream.of(1, 2, 3).skip(10).toArray()));
// => skip 超过长度得到空流: []
System.out.println("skip 正好等于长度: " + IntStream.of(1, 2, 3).skip(3).count());
// => skip 正好等于长度: 0
```
<!-- /doctest -->

**负数抛 IllegalArgumentException**

<!-- doctest java/util/stream/IntStream/IntStreamJob24.java#skip-negative -->
```java
try {
    IntStream.range(0, 5).skip(-1).count();
} catch (IllegalArgumentException ex) {
    System.out.println("skip(-1) -> " + ex.getClass().getName());
// => skip(-1) -> java.lang.IllegalArgumentException
    System.out.println("message: " + ex.getMessage());
// => message: -1
}
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.stream.IntStream#skip}}

## 参见

- {{Jref java.util.stream.IntStream#limit}}：只保留前 n 个元素
- {{Jref java.util.stream.IntStream#range}}：按区间生成流
- [`IntStream`](../index.md)：这个类型的全部成员
