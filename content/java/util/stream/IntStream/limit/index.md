---
title: limit()
compat: java.util.stream.IntStream#limit
---

# limit()

```java
public abstract IntStream limit(long maximumSize)
```

## 描述

`IntStream` 的 **`limit(long)`** 把流截断到最多 `maximumSize` 个元素，返回一个新流。它是**有状态的中间操作**，还带短路性质：截断够数后不再向上游要元素，所以可以安全地配无限流（如 `iterate`、`generate`）使用。

顺序管道里 `limit` 很便宜；但在**有序的并行管道**里它可能很贵，尤其是 `maximumSize` 较大时：`limit(n)` 要的不是任意 n 个元素，而是遇到顺序里的前 n 个。如果业务上不在乎顺序，可以用无序源（例如 `generate`）或去掉顺序约束来换取并行加速；如果必须保持顺序又在并行下性能不佳，改用 `sequential()` 切回串行往往更好。

流本身只是管道描述，调用 `limit` 不会立刻消费元素，要到终端操作执行时才生效。

## 参数

<dl class="api-list">
<dt><code>maximumSize</code></dt>
<dd>结果流允许的最多元素个数，必须是非负数。</dd>
</dl>

## 返回值

返回截断后的新 `IntStream`：

- 原流元素不足 `maximumSize` 个时，返回全部元素。
- `maximumSize` 为 `0` 时，结果为空流。
- 返回的流保留原流的遇到顺序，只取**前** `maximumSize` 个元素。

## 异常

| 情况 | 抛出的异常 |
|---|---|
| `maximumSize` 为负数 | `IllegalArgumentException` |

## 示例

**基本用法与边界**

<!-- doctest java/util/stream/IntStream/IntStreamJob24.java#limit-basic -->
```java
System.out.println("range(0, 10).limit(3): " + Arrays.toString(IntStream.range(0, 10).limit(3).toArray()));
// => range(0, 10).limit(3): [0, 1, 2]
System.out.println("limit 超过元素个数: " + Arrays.toString(IntStream.of(1, 2, 3).limit(10).toArray()));
// => limit 超过元素个数: [1, 2, 3]
System.out.println("limit(0): " + Arrays.toString(IntStream.of(1, 2, 3).limit(0).toArray()));
// => limit(0): []
```
<!-- /doctest -->

**配无限流截断**

<!-- doctest java/util/stream/IntStream/IntStreamJob24.java#limit-infinite -->
```java
System.out.println("无限流靠 limit 截断: " + Arrays.toString(IntStream.iterate(1, x -> x * 2).limit(6).toArray()));
// => 无限流靠 limit 截断: [1, 2, 4, 8, 16, 32]
System.out.println("generate 造 5 个相同元素: " + Arrays.toString(IntStream.generate(() -> 7).limit(5).toArray()));
// => generate 造 5 个相同元素: [7, 7, 7, 7, 7]
```
<!-- /doctest -->

**负数抛 IllegalArgumentException**

<!-- doctest java/util/stream/IntStream/IntStreamJob24.java#limit-negative -->
```java
try {
    IntStream.range(0, 5).limit(-1).count();
} catch (IllegalArgumentException ex) {
    System.out.println("limit(-1) -> " + ex.getClass().getName());
// => limit(-1) -> java.lang.IllegalArgumentException
    System.out.println("message: " + ex.getMessage());
// => message: -1
}
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.stream.IntStream#limit}}

## 参见

- {{Jref java.util.stream.IntStream#skip}}：跳过前 n 个元素，与 `limit` 相反
- {{Jref java.util.stream.IntStream#range}}：按范围生成有界流
- {{Jref java.util.stream.IntStream#generate}}：无序无限流，配 `limit` 使用
- [`IntStream`](../index.md)：这个类型的全部成员
