---
title: filter()
compat: java.util.stream.Stream#filter
---

# filter()

```java
public abstract Stream<T> filter(java.util.function.Predicate<? super T> predicate)
```

## 描述

`Stream` 的 **`filter`** 返回一条只包含满足给定谓词的元素的流。它是中间操作，惰性执行：只有终结操作启动时，谓词才会逐个作用到元素上。

## 参数

<dl class="api-list">
<dt><code>predicate</code></dt>
<dd>非干扰、无状态的 <code>Predicate</code>：对每个元素判断是否保留。为 <code>null</code> 时会在求值过程中抛 <code>NullPointerException</code>。</dd>
</dl>

## 返回值

返回由匹配元素组成的新流。它是惰性的中间操作，调用时不消费原流，结果流保持原流的遇到顺序，也保持原流的顺序/并行模式。

## 异常

| 情况 | 抛出的异常 |
|---|---|
| `predicate` 为 `null` | `NullPointerException` |

## 示例

**按条件筛选**

<!-- doctest java/util/stream/Stream/StreamJob033.java#filter-basic -->
```java
System.out.println("偶数: " + Stream.of(1, 2, 3, 4, 5, 6)
        .filter(n -> n % 2 == 0)
        .collect(Collectors.toList()));
// => 偶数: [2, 4, 6]
System.out.println("非空字符串: " + Stream.of("a", "", "bb", "").filter(s -> !s.isEmpty()).collect(Collectors.toList()));
// => 非空字符串: [a, bb]
```
<!-- /doctest -->

**惰性与短路**

<!-- doctest java/util/stream/Stream/StreamJob033.java#filter-lazy -->
```java
final int[] filterCalls = {0};
Stream<Integer> pipeline = Stream.of(1, 2, 3, 4).filter(n -> {
    filterCalls[0]++;
    return n % 2 == 0;
});
System.out.println("构造 filter 后调用次数: " + filterCalls[0]);
// => 构造 filter 后调用次数: 0
System.out.println("findFirst 结果: " + pipeline.findFirst() + "，调用次数: " + filterCalls[0]);
// => findFirst 结果: Optional[2]，调用次数: 2
```
<!-- /doctest -->

构造 `filter` 后谓词一次都没被调用；接上 `findFirst` 后，找到第一个偶数 `2` 就停止，所以谓词只调用了 2 次。

**谓词为 null**

<!-- doctest java/util/stream/Stream/StreamJob033.java#filter-null -->
```java
try {
    Stream.of(1, 2).filter(null).count();
} catch (NullPointerException e) {
    System.out.println("filter(null): " + e.getClass().getName());
// => filter(null): java.lang.NullPointerException
}
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.stream.Stream#filter}}

## 参见

- {{Jref java.util.stream.Stream#map}}：把每个元素映射成另一个值
- {{Jref java.util.stream.Stream#flatMap}}：把每个元素映射成流再摊平
- {{Jref java.util.stream.Stream#allMatch}}、{{Jref java.util.stream.Stream#anyMatch}}：只判断是否匹配，不生成新流
- [`Stream`](../index.md)：这个类型的全部成员
