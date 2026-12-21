---
title: allMatch()
compat: java.util.stream.IntStream#allMatch
---

# allMatch()

```java
public abstract boolean allMatch(java.util.function.IntPredicate predicate)
```

## 描述

`IntStream` 的 **`allMatch`** 判断流中的所有元素是否都匹配给定的谓词，是短路终端操作：一旦遇到不匹配的元素就立即返回 `false`，不必求值剩余元素。流为空时返回 `true`（空集上的全称判断「空真」），并且完全不调用谓词。

由于是短路操作，谓词可能只被调用了一部分；如果谓词抛异常，异常会原样传给调用方。这个操作求值的是谓词在元素上的**全称量词**（对所有 x 都有 P(x)）。

## 参数

<dl class="api-list">
<dt><code>predicate</code></dt>
<dd>非干扰、无状态的 <code>IntPredicate</code>，逐个应用到元素上判断是否匹配。为 <code>null</code> 时会在求值过程中抛 <code>NullPointerException</code>。</dd>
</dl>

## 返回值

返回 `boolean`：所有元素都匹配返回 `true`，否则返回 `false`。流为空时返回 `true`。

## 异常

| 情况 | 抛出的异常 |
|---|---|
| `predicate` 为 `null` | `NullPointerException` |

## 示例

**全部匹配与存在不匹配**

<!-- doctest java/util/stream/IntStream/IntStreamJob023.java#allMatch-basic -->
```java
System.out.println("都大于 0: " + IntStream.of(1, 2, 3).allMatch(value -> value > 0));
// => 都大于 0: true
System.out.println("有一个不大于 0: " + IntStream.of(1, -2, 3).allMatch(value -> value > 0));
// => 有一个不大于 0: false
```
<!-- /doctest -->

**空流返回 true，且不求值谓词**

<!-- doctest java/util/stream/IntStream/IntStreamJob023.java#allMatch-empty -->
```java
final int[] allMatchCalls = {0};
boolean allOfEmpty = IntStream.empty().allMatch(value -> {
    allMatchCalls[0]++;
    return false;
});
System.out.println("empty.allMatch: " + allOfEmpty + "，predicate 调用次数: " + allMatchCalls[0]);
// => empty.allMatch: true，predicate 调用次数: 0
```
<!-- /doctest -->

空流上的全称判断总是成立，所以即使谓词恒返回 `false` 也不会被调用。

**遇到不匹配就短路**

<!-- doctest java/util/stream/IntStream/IntStreamJob023.java#allMatch-short-circuit -->
```java
final int[] allMatchShortCalls = {0};
boolean allLessThanThree = IntStream.of(1, 2, 3, 4).allMatch(value -> {
    allMatchShortCalls[0]++;
    return value < 3;
});
System.out.println("allMatch(value < 3): " + allLessThanThree + "，predicate 调用次数: " + allMatchShortCalls[0]);
// => allMatch(value < 3): false，predicate 调用次数: 3
```
<!-- /doctest -->

第三个元素 `3` 已经不满足 `value < 3`，谓词只调用了 3 次，后面的 `4` 不再检查。

**谓词为 null**

<!-- doctest java/util/stream/IntStream/IntStreamJob023.java#allMatch-null -->
```java
try {
    IntStream.of(1, 2).allMatch(null);
} catch (Exception e) {
    System.out.println("allMatch(null): " + e.getClass().getName());
// => allMatch(null): java.lang.NullPointerException
}
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.stream.IntStream#allMatch}}

## 参见

- {{Jref java.util.stream.IntStream#anyMatch}}：是否有任意一个元素匹配
- {{Jref java.util.stream.IntStream#noneMatch}}：是否没有元素匹配
- {{Jref java.util.stream.IntStream#filter}}：只保留匹配的元素
- [`IntStream`](../index.md)：这个类型的全部成员
