---
title: min()
compat: java.util.stream.Stream#min
---

# min()

```java
public abstract Optional<T> min(java.util.Comparator<? super T> comparator)
```

## 描述

`Stream` 的 **`min`** 按给定比较器求出流中最小的元素。它是归约（reduction）的特例，同样是**终结操作**，调用之后流就被消费掉了。

最小值可能不存在（流为空），所以返回值包在 `Optional<T>` 里；最小元素为 `null` 时无法放进 `Optional`，会抛 `NullPointerException`。

## 参数

<dl class="api-list">
<dt><code>comparator</code></dt>
<dd>用于比较流元素的比较器（<code>Comparator&lt;? super T&gt;</code>），应当非干扰、无状态。比较器返回负数的元素被视为更小。</dd>
</dl>

## 返回值

返回 `Optional<T>`，其中的值是按 `comparator` 比较得到的最小元素；流为空时返回 `Optional.empty()`。这是新创建的 `Optional`，不会修改原流的数据源。

## 异常

| 情况 | 抛出的异常 |
|---|---|
| 最小元素为 `null`（`Optional` 不能容纳 `null`） | `NullPointerException` |

## 示例

<!-- doctest java/util/stream/Stream/StreamJob034.java#min-basic -->
```java
List<Integer> nums = Arrays.asList(5, 2, 9, 1, 7);
System.out.println("最小值 -> " + nums.stream().min(Comparator.naturalOrder()).get());
// => 最小值 -> 1
System.out.println("空流 min -> " + Stream.<Integer>empty().min(Comparator.naturalOrder()));
// => 空流 min -> Optional.empty
System.out.println("isEmpty -> " + !Stream.<Integer>empty().min(Comparator.naturalOrder()).isPresent());
// => isEmpty -> true
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.stream.Stream#min}}

## 参见

- {{Jref java.util.stream.Stream#max}}：按比较器求最大值
- {{Jref java.util.stream.Stream#sorted-Comparator}}：把元素按比较器排序后输出
- {{Jref java.util.stream.Stream#reduce-BinaryOperator}}：更一般的归约
- [`Stream`](../index.md)：这个类型的全部成员
