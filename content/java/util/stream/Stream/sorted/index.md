---
title: sorted()
compat: java.util.stream.Stream#sorted
---

# sorted()

```java
public abstract Stream<T> sorted()
public abstract Stream<T> sorted(java.util.Comparator<? super T> comparator)
```

## 描述

`Stream` 的 **`sorted`** 把流的元素排序后输出：无参重载按元素的自然顺序（`Comparable`）排序，带比较器的重载按给定 `Comparator` 排序。两者都是**有状态的中间操作**，需要看到全部元素才能产出第一个结果。

对有序流，排序是**稳定**的（相等元素保持原来的相对顺序）；对无序流不保证稳定性。

无参重载要求元素实现 `Comparable` 且彼此可比较，否则可能在终结操作执行时抛出 `ClassCastException`。需要按其他规则（比如按长度、倒序、多字段）排序时使用带比较器的重载。

排序发生在流管道内部，不会修改原流的数据源（例如原 `List` 的顺序不变）。原流在排序产出前未被消费。

## 参数

<dl class="api-list">
<dt><code>comparator</code></dt>
<dd>带比较器重载使用的比较器（<code>Comparator&lt;? super T&gt;</code>），应当非干扰、无状态。无参重载没有参数，使用元素自身的自然顺序。</dd>
</dl>

## 返回值

两条重载都返回一条新的 `Stream<T>`，元素为当前流元素排序后的结果。空流返回空流。

## 异常

| 情况 | 抛出的异常 |
|---|---|
| 无参重载流中的元素不是 `Comparable`，或彼此无法比较，在终结操作执行时 | `ClassCastException` |

## 示例

**自然顺序**

<!-- doctest java/util/stream/Stream/StreamJob034.java#sorted-natural -->
```java
System.out.println("数字 -> " + Stream.of(3, 1, 2).sorted().collect(Collectors.toList()));
// => 数字 -> [1, 2, 3]
System.out.println("字符串 -> " + Stream.of("pear", "apple", "fig").sorted().collect(Collectors.toList()));
// => 字符串 -> [apple, fig, pear]
```
<!-- /doctest -->

**自定义比较器**

<!-- doctest java/util/stream/Stream/StreamJob034.java#sorted-comparator -->
```java
System.out.println("降序 -> " + Stream.of(3, 1, 2).sorted(Comparator.reverseOrder()).collect(Collectors.toList()));
// => 降序 -> [3, 2, 1]
System.out.println("按长度 -> " + Stream.of("pear", "fig", "apple")
        .sorted(Comparator.comparingInt(String::length).thenComparing(Comparator.naturalOrder()))
        .collect(Collectors.toList()));
// => 按长度 -> [fig, pear, apple]
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.stream.Stream#sorted, java.util.stream.Stream#sorted-Comparator}}

## 参见

- {{Jref java.util.stream.Stream#max}}：按比较器取最大值
- {{Jref java.util.stream.Stream#min}}：按比较器取最小值
- {{Jref java.util.stream.Stream#distinct}}：去重
- [`Stream`](../index.md)：这个类型的全部成员
