---
title: noneMatch()
compat: java.util.stream.IntStream#noneMatch
---

# noneMatch()

```java
public abstract boolean noneMatch(java.util.function.IntPredicate predicate)
```

## 描述

`IntStream` 的 **`noneMatch(IntPredicate)`** 判断是否**没有任何**元素满足给定谓词。它是**短路终端操作**：一旦发现一个匹配的元素就可以立刻返回 `false`，不必看完剩下的元素。

## 参数

<dl class="api-list">
<dt><code>predicate</code></dt>
<dd>应用到每个元素上的谓词（<code>IntPredicate</code>），应当无状态、不干扰。为了尽快得出结论，它可能只被调用一部分元素。</dd>
</dl>

## 返回值

- 没有任何元素满足 `predicate` 时返回 `true`；
- 只要有一个元素满足就返回 `false`；
- 流为空时返回 `true`，并且**不会调用** `predicate`（全称量词 `∀x ¬P(x)` 在空集上真空成立）。

## 示例

**基本用法与空流**

<!-- doctest java/util/stream/IntStream/IntStreamJob24.java#noneMatch-basic -->
```java
System.out.println("1..5 没有大于 10 的: " + IntStream.rangeClosed(1, 5).noneMatch(x -> x > 10));
// => 1..5 没有大于 10 的: true
System.out.println("1..5 有大于 3 的，noneMatch 为: " + IntStream.rangeClosed(1, 5).noneMatch(x -> x > 3));
// => 1..5 有大于 3 的，noneMatch 为: false
System.out.println("空流: " + IntStream.empty().noneMatch(x -> true));
// => 空流: true
```
<!-- /doctest -->

**短路：遇到匹配元素即停止**

<!-- doctest java/util/stream/IntStream/IntStreamJob24.java#noneMatch-short-circuit -->
```java
int[] calls = {0};
boolean none = IntStream.rangeClosed(1, 10).noneMatch(x -> {
    calls[0]++;
    return x == 3;
});
System.out.println("10 个数里遇到 3 就停，结果: " + none);
// => 10 个数里遇到 3 就停，结果: false
System.out.println("谓词实际调用次数: " + calls[0]);
// => 谓词实际调用次数: 3
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.stream.IntStream#noneMatch}}

## 参见

- {{Jref java.util.stream.IntStream#anyMatch}}：是否存在任一元素匹配
- {{Jref java.util.stream.IntStream#allMatch}}：是否全部元素都匹配
- [`IntStream`](../index.md)：这个类型的全部成员
