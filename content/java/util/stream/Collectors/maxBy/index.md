---
title: maxBy()
compat: java.util.stream.Collectors#maxBy
---

# maxBy()

`Collectors` 的 **`maxBy`** 返回一个按给定 `Comparator` 选出最大元素的收集器，结果用 `Optional<T>` 表示。没有元素时得到 `Optional.empty()`。

```java
public static Collector<T, ?, Optional<T>> maxBy(java.util.Comparator<? super T> comparator)
```

## 参数

<dl class="api-list">
<dt><code>comparator</code></dt>
<dd>比较元素的比较器，按它判断哪个元素更大。</dd>
</dl>

## 返回值

返回 `Collector<T, ?, Optional<T>>`。

- 非空流返回包含最大元素的 `Optional`；空流返回 `Optional.empty()`。
- 顺序流中遇到比较结果相等的元素时，保留先遇到的那个（归约时比较结果大于等于 0 就保留左侧）。
- 这只是 `reducing(BinaryOperator.maxBy(comparator))` 的简写，适合作为分组下游收集器；普通流求最大值也可以直接用流的 `max`。

## 异常

| 情况 | 抛出的异常 | 说明 |
|---|---|---|
| `comparator` 为 `null` | `NullPointerException` | 调用 `maxBy` 时立即抛出 |

## 示例

**基本用法与空流**

<!-- doctest java/util/stream/Collectors/CollectorsJob045Agg.java#maxBy-minBy-basic -->
```java
Optional<String> longest = Stream.of("kiwi", "banana", "fig")
        .collect(Collectors.maxBy(Comparator.comparingInt(String::length)));
Optional<String> shortest = Stream.of("kiwi", "banana", "fig")
        .collect(Collectors.minBy(Comparator.comparingInt(String::length)));
System.out.println("最长 = " + longest + "，最短 = " + shortest);
// => 最长 = Optional[banana]，最短 = Optional[fig]
System.out.println("空流 maxBy = " + Stream.<String>empty().collect(Collectors.maxBy(Comparator.naturalOrder())));
// => 空流 maxBy = Optional.empty
System.out.println("空流 minBy = " + Stream.<String>empty().collect(Collectors.minBy(Comparator.naturalOrder())));
// => 空流 minBy = Optional.empty
```
<!-- /doctest -->

**并列时保留先遇到的元素**

<!-- doctest java/util/stream/Collectors/CollectorsJob045Agg.java#maxBy-minBy-tie -->
```java
Optional<String> firstMax = Stream.of("bb", "cc", "dd")
        .collect(Collectors.maxBy(Comparator.comparingInt(String::length)));
System.out.println("等长时 maxBy 保留先出现的 = " + firstMax.get());
// => 等长时 maxBy 保留先出现的 = bb
```
<!-- /doctest -->

**comparator 为 null**

<!-- doctest java/util/stream/Collectors/CollectorsJob045Agg.java#maxBy-null-comparator -->
```java
try {
    Collectors.maxBy(null);
} catch (NullPointerException e) {
    System.out.println("comparator 为 null 抛 " + e.getClass().getSimpleName());
// => comparator 为 null 抛 NullPointerException
}
try {
    Collectors.minBy(null);
} catch (NullPointerException e) {
    System.out.println("minBy comparator 为 null 抛 " + e.getClass().getSimpleName());
// => minBy comparator 为 null 抛 NullPointerException
}
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.stream.Collectors#maxBy}}

## 参见

- {{Jref java.util.stream.Collectors#minBy}}：按比较器选最小元素
- {{Jref java.util.stream.Collectors#reducing}}：更通用的归约
- {{Jref java.util.stream.Collectors#groupingBy}}：按组求最大值
- [`Collectors`](../index.md)：这个类型的全部成员
