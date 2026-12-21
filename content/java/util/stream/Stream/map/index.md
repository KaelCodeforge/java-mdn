---
title: map()
compat: java.util.stream.Stream#map
---

# map()

```java
public abstract Stream<R> map(java.util.function.Function<? super T, ? extends R> mapper)
```

## 描述

`Stream` 的 **`map`** 返回一条新流，其元素是把给定函数逐个应用在原流元素上得到的结果。它是中间操作，惰性执行，结果流的元素类型可以与原流不同。

## 参数

<dl class="api-list">
<dt><code>mapper</code></dt>
<dd>非干扰、无状态的函数，应用到每个元素上产生对应的新值。为 <code>null</code> 时会在求值过程中抛 <code>NullPointerException</code>。</dd>
</dl>

## 返回值

返回由映射结果组成的新流 `Stream<R>`。它是惰性的中间操作，调用时不消费原流，结果流保持原流的遇到顺序与顺序/并行模式。一对一的变换用 `map`；一个元素要变成多个元素时用 `flatMap`；映射成原始类型时用 `mapToInt`、`mapToLong`、`mapToDouble` 避免装箱。

## 异常

| 情况 | 抛出的异常 |
|---|---|
| `mapper` 为 `null` | `NullPointerException` |

## 示例

**把字符串映射成长度与大写形式**

<!-- doctest java/util/stream/Stream/StreamJob033.java#map-basic -->
```java
System.out.println("长度映射: " + Stream.of("a", "bb", "ccc").map(String::length).collect(Collectors.toList()));
// => 长度映射: [1, 2, 3]
System.out.println("转大写: " + Stream.of("one", "two").map(String::toUpperCase).collect(Collectors.toList()));
// => 转大写: [ONE, TWO]
```
<!-- /doctest -->

**元素类型可以改变**

<!-- doctest java/util/stream/Stream/StreamJob033.java#map-type-change -->
```java
List<Integer> lengths = Stream.of("apple", "kiwi").map(String::length).collect(Collectors.toList());
System.out.println("String 流映射成 Integer 流: " + lengths);
// => String 流映射成 Integer 流: [5, 4]
```
<!-- /doctest -->

`Stream<String>` 经 `map` 映射后变成 `Stream<Integer>`，泛型参数随映射函数的结果类型变化。

**惰性与短路**

<!-- doctest java/util/stream/Stream/StreamJob033.java#map-lazy -->
```java
final int[] mapCalls = {0};
Stream<Integer> mapped = Stream.of(1, 2, 3, 4).map(n -> {
    mapCalls[0]++;
    return n * 10;
});
System.out.println("构造 map 后调用次数: " + mapCalls[0]);
// => 构造 map 后调用次数: 0
System.out.println("取前两个: " + mapped.limit(2).collect(Collectors.toList())
        + "，map 调用次数: " + mapCalls[0]);
// => 取前两个: [10, 20]，map 调用次数: 2
```
<!-- /doctest -->

构造 `map` 时函数一次都没被调用；`limit(2)` 只需要前两个结果，所以函数只调用了 2 次。

**函数为 null**

<!-- doctest java/util/stream/Stream/StreamJob033.java#map-null -->
```java
try {
    Stream.of("a").map(null).count();
} catch (NullPointerException e) {
    System.out.println("map(null): " + e.getClass().getName());
// => map(null): java.lang.NullPointerException
}
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.stream.Stream#map}}

## 参见

- {{Jref java.util.stream.Stream#flatMap}}：一对多映射并摊平
- {{Jref java.util.stream.Stream#filter}}：按条件保留元素
- {{Jref java.util.stream.Stream#mapToInt}}、{{Jref java.util.stream.Stream#mapToLong}}、{{Jref java.util.stream.Stream#mapToDouble}}：映射成原始类型流
- [`Stream`](../index.md)：这个类型的全部成员
