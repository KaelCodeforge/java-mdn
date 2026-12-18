---
title: anyMatch()
compat: java.util.stream.IntStream#anyMatch
---

# anyMatch()

```java
public abstract boolean anyMatch(java.util.function.IntPredicate predicate)
```

## 描述

`IntStream` 的 **`anyMatch`** 判断流中是否有任意元素匹配给定的谓词，是短路终端操作：找到一个匹配的元素就立即返回 `true`。流为空时返回 `false`，并且不调用谓词。

由于是短路操作，谓词可能在找到匹配后不再被调用。这个操作求值的是谓词在元素上的**存在量词**（存在 x 使 P(x) 成立）。

## 参数

<dl class="api-list">
<dt><code>predicate</code></dt>
<dd>非干扰、无状态的 <code>IntPredicate</code>，逐个应用到元素上判断是否匹配。为 <code>null</code> 时会在求值过程中抛 <code>NullPointerException</code>。</dd>
</dl>

## 返回值

返回 `boolean`：至少有一个元素匹配返回 `true`，否则返回 `false`。流为空时返回 `false`。

## 异常

| 情况 | 抛出的异常 |
|---|---|
| `predicate` 为 `null` | `NullPointerException` |

## 示例

**存在与不存在匹配**

<!-- doctest java/util/stream/IntStream/IntStreamJob023.java#anyMatch-basic -->
```java
System.out.println("有偶数: " + IntStream.of(1, 2, 3).anyMatch(value -> value % 2 == 0));
// => 有偶数: true
System.out.println("有负数: " + IntStream.of(1, 2, 3).anyMatch(value -> value < 0));
// => 有负数: false
```
<!-- /doctest -->

**空流返回 false，且不求值谓词**

<!-- doctest java/util/stream/IntStream/IntStreamJob023.java#anyMatch-empty -->
```java
final int[] anyMatchCalls = {0};
boolean anyOfEmpty = IntStream.empty().anyMatch(value -> {
    anyMatchCalls[0]++;
    return true;
});
System.out.println("empty.anyMatch: " + anyOfEmpty + "，predicate 调用次数: " + anyMatchCalls[0]);
// => empty.anyMatch: false，predicate 调用次数: 0
```
<!-- /doctest -->

**找到匹配就短路**

<!-- doctest java/util/stream/IntStream/IntStreamJob023.java#anyMatch-short-circuit -->
```java
final int[] anyMatchShortCalls = {0};
boolean anyGreaterThanThree = IntStream.of(1, 4, 5, 6).anyMatch(value -> {
    anyMatchShortCalls[0]++;
    return value > 3;
});
System.out.println("anyMatch(value > 3): " + anyGreaterThanThree + "，predicate 调用次数: " + anyMatchShortCalls[0]);
// => anyMatch(value > 3): true，predicate 调用次数: 2
```
<!-- /doctest -->

第二个元素 `4` 已经满足 `value > 3`，谓词只调用了 2 次，后面的 `5`、`6` 不再检查。

**谓词为 null**

<!-- doctest java/util/stream/IntStream/IntStreamJob023.java#anyMatch-null -->
```java
try {
    IntStream.of(1, 2).anyMatch(null);
} catch (Exception e) {
    System.out.println("anyMatch(null): " + e.getClass().getName());
// => anyMatch(null): java.lang.NullPointerException
}
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.stream.IntStream#anyMatch}}

## 参见

- {{Jref java.util.stream.IntStream#allMatch}}：是否所有元素都匹配
- {{Jref java.util.stream.IntStream#noneMatch}}：是否没有元素匹配
- {{Jref java.util.stream.IntStream#findAny}}：直接取出任意一个元素
- [`IntStream`](../index.md)：这个类型的全部成员
