---
title: max()
compat: java.util.stream.Stream#max
---

# max()

```java
public abstract Optional<T> max(java.util.Comparator<? super T> comparator)
```

## 描述

`Stream` 的 **`max`** 按给定比较器求出流中最大的元素。它是归约（reduction）的特例，也是**终结操作**：调用后流即被消费，不能再使用。

用 `Optional<T>` 承接返回值，是为了把「流里没有元素」这一情况显式表达出来：空流返回 `Optional.empty()`，调用方必须自己决定取默认值还是报错。最大元素本身为 `null` 时会抛 `NullPointerException`，因为 `Optional` 不能包裹 `null`。

## 参数

<dl class="api-list">
<dt><code>comparator</code></dt>
<dd>用于比较流元素的比较器（<code>Comparator&lt;? super T&gt;</code>），应当非干扰、无状态。比较器返回正数的元素被视为更大。</dd>
</dl>

## 返回值

返回 `Optional<T>`，其中的值是按 `comparator` 比较得到的最大元素；流为空时返回 `Optional.empty()`。它不返回原流，也不修改原流的数据源，而是返回一个新的 `Optional` 对象。

## 异常

| 情况 | 抛出的异常 |
|---|---|
| 最大元素为 `null`（`Optional` 不能容纳 `null`） | `NullPointerException` |

## 示例

<!-- doctest java/util/stream/Stream/StreamJob034.java#max-basic -->
```java
List<String> words = Arrays.asList("pear", "fig", "banana", "kiwi");
Optional<String> longest = words.stream().max(Comparator.comparingInt(String::length));
System.out.println("最长的词 -> " + longest.get());
// => 最长的词 -> banana
System.out.println("max 按字母序 -> " + words.stream().max(Comparator.naturalOrder()).get());
// => max 按字母序 -> pear
System.out.println("空流 max -> " + Stream.<String>empty().max(Comparator.naturalOrder()));
// => 空流 max -> Optional.empty
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.stream.Stream#max}}

## 参见

- {{Jref java.util.stream.Stream#min}}：按比较器求最小值
- {{Jref java.util.stream.Stream#sorted-Comparator}}：把元素按比较器排序后输出
- {{Jref java.util.stream.Stream#reduce-BinaryOperator}}：更一般的归约
- [`Stream`](../index.md)：这个类型的全部成员
