---
title: limit()
compat: java.util.stream.Stream#limit
---

# limit()

```java
public abstract Stream<T> limit(long maximumSize)
```

## 描述

`Stream` 的 **`limit`** 把流截断到最多 `maximumSize` 个元素，返回一个新流。它是**有状态的中间操作**，还带短路性质：截断够数后不再向上游要元素，所以可以安全地配无限流（如 `iterate`、`generate`）使用。

顺序管道里 `limit` 很便宜；但在**有序的并行管道**里它可能很贵，尤其是 `maximumSize` 较大时：`limit(n)` 要的不是任意 n 个元素，而是遇到顺序里的前 n 个。如果业务上不在乎顺序，可以用无序源（例如 `generate`）或去掉顺序约束来换取并行加速；如果必须保持顺序又在并行下性能不佳，改用 `sequential()` 切回顺序执行往往更好。

这是惰性中间操作，调用时不消费原流。

## 参数

<dl class="api-list">
<dt><code>maximumSize</code></dt>
<dd>结果流允许的最多元素个数，必须是非负数。</dd>
</dl>

## 返回值

返回截断后的新流。

- 原流元素不足 `maximumSize` 个时，返回全部元素；
- `maximumSize` 为 `0` 时，结果为空流；
- 结果流保留原流的遇到顺序，只取前 `maximumSize` 个元素。

## 异常

| 情况 | 抛出的异常 |
|---|---|
| `maximumSize` 为负数 | `IllegalArgumentException` |

## 示例

**基本用法与边界**

<!-- doctest java/util/stream/Stream/StreamJob033.java#limit-basic -->
```java
System.out.println("limit(3): " + Stream.of(1, 2, 3, 4, 5).limit(3).collect(Collectors.toList()));
// => limit(3): [1, 2, 3]
System.out.println("limit 超过元素个数: " + Stream.of(1, 2, 3).limit(10).collect(Collectors.toList()));
// => limit 超过元素个数: [1, 2, 3]
```
<!-- /doctest -->

**配无限流截断**

<!-- doctest java/util/stream/Stream/StreamJob033.java#limit-infinite -->
```java
System.out.println("无限流截断: "
        + Stream.iterate(1, n -> n * 3).limit(5).collect(Collectors.toList()));
// => 无限流截断: [1, 3, 9, 27, 81]
```
<!-- /doctest -->

**limit(0) 得到空流**

<!-- doctest java/util/stream/Stream/StreamJob033.java#limit-zero -->
```java
System.out.println("limit(0): " + Stream.of(1, 2, 3).limit(0).collect(Collectors.toList()));
// => limit(0): []
```
<!-- /doctest -->

**短路：不再向上游要多余元素**

<!-- doctest java/util/stream/Stream/StreamJob033.java#limit-short-circuit -->
```java
List<Integer> limitSeen = new ArrayList<>();
List<Integer> limited = Stream.of(1, 2, 3, 4).peek(limitSeen::add).limit(2).collect(Collectors.toList());
System.out.println("limit(2) 结果: " + limited + "，上游被访问的元素: " + limitSeen);
// => limit(2) 结果: [1, 2]，上游被访问的元素: [1, 2]
```
<!-- /doctest -->

限长 2 之后，上游的 `peek` 只看到 `1` 和 `2`。

**负数抛异常**

<!-- doctest java/util/stream/Stream/StreamJob033.java#limit-negative -->
```java
try {
    Stream.of(1, 2, 3).limit(-1).count();
} catch (IllegalArgumentException e) {
    System.out.println("limit(-1): " + e.getClass().getName() + "，消息: " + e.getMessage());
// => limit(-1): java.lang.IllegalArgumentException，消息: -1
}
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.stream.Stream#limit}}

## 参见

- {{Jref java.util.stream.Stream#skip}}：跳过前 n 个元素，与 `limit` 相反
- {{Jref java.util.stream.Stream#generate}}：无序无限流，常配 `limit` 使用
- {{Jref java.util.stream.Stream#iterate}}：有序无限流，常配 `limit` 使用
- {{Jref java.util.stream.Stream#findFirst}}：短路取第一个元素
- [`Stream`](../index.md)：这个类型的全部成员
