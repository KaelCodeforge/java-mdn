---
title: filter()
compat: java.util.stream.IntStream#filter
---

# filter()

```java
public abstract IntStream filter(java.util.function.IntPredicate predicate)
```

## 描述

`IntStream` 的 **`filter`** 返回一个由当前流中**满足给定谓词**的元素组成的流。这是中间操作，延迟执行：在终端操作开始消费之前谓词不会被调用。多个 `filter` 可以依次串联，结果相当于各条件同时成立。

## 参数

<dl class="api-list">
<dt><code>predicate</code></dt>
<dd>非干扰、无状态的 <code>IntPredicate</code>，应用到每个元素上，决定该元素是否保留。为 <code>null</code> 时会在求值时抛 <code>NullPointerException</code>。</dd>
</dl>

## 返回值

返回一个**新的** `IntStream`，只包含谓词返回 `true` 的元素，顺序与原流一致。原流不会被修改；没有任何元素满足条件时返回空流。

## 异常

| 情况 | 抛出的异常 |
|---|---|
| `predicate` 为 `null` | `NullPointerException` |

## 示例

**保留偶数**

<!-- doctest java/util/stream/IntStream/IntStreamJob023.java#filter-basic -->
```java
int[] evens = IntStream.rangeClosed(1, 10).filter(value -> value % 2 == 0).toArray();
System.out.println("filter 偶数: " + Arrays.toString(evens));
// => filter 偶数: [2, 4, 6, 8, 10]
```
<!-- /doctest -->

**全部被过滤掉**

<!-- doctest java/util/stream/IntStream/IntStreamJob023.java#filter-none -->
```java
System.out.println("全部过滤掉: " + Arrays.toString(IntStream.of(1, 3, 5).filter(value -> value % 2 == 0).toArray()));
// => 全部过滤掉: []
```
<!-- /doctest -->

**多个 filter 串联**

<!-- doctest java/util/stream/IntStream/IntStreamJob023.java#filter-chain -->
```java
int[] chained = IntStream.rangeClosed(1, 10)
        .filter(value -> value % 2 == 0)
        .filter(value -> value > 5)
        .toArray();
System.out.println("两个 filter 串联: " + Arrays.toString(chained));
// => 两个 filter 串联: [6, 8, 10]
```
<!-- /doctest -->

**filter 是延迟执行的**

<!-- doctest java/util/stream/IntStream/IntStreamJob023.java#filter-lazy -->
```java
final int[] filterCalls = {0};
IntStream lazy = IntStream.of(1, 2, 3).filter(value -> {
    filterCalls[0]++;
    return value > 1;
});
System.out.println("终端操作前 predicate 调用次数: " + filterCalls[0]);
// => 终端操作前 predicate 调用次数: 0
System.out.println("toArray: " + Arrays.toString(lazy.toArray()) + "，终端操作后调用次数: " + filterCalls[0]);
// => toArray: [2, 3]，终端操作后调用次数: 3
```
<!-- /doctest -->

创建 `filter` 返回的流时谓词一次都没有被调用；执行终端操作 `toArray()` 时才对 3 个元素各求值一次。

**谓词为 null**

<!-- doctest java/util/stream/IntStream/IntStreamJob023.java#filter-null -->
```java
try {
    IntStream.of(1, 2).filter(null).toArray();
} catch (Exception e) {
    System.out.println("filter(null): " + e.getClass().getName());
// => filter(null): java.lang.NullPointerException
}
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.stream.IntStream#filter}}

## 参见

- {{Jref java.util.stream.IntStream#map}}：把每个元素映射成新值
- {{Jref java.util.stream.IntStream#distinct}}：去重
- {{Jref java.util.stream.IntStream#allMatch}}：判断是否全部匹配
- {{Jref java.util.stream.IntStream#anyMatch}}：判断是否存在匹配
- [`IntStream`](../index.md)：这个类型的全部成员
