---
title: anyMatch()
compat: java.util.stream.Stream#anyMatch
---

# anyMatch()

```java
public abstract boolean anyMatch(java.util.function.Predicate<? super T> predicate)
```

## 描述

`Stream` 的 **`anyMatch`** 判断流中是否有任意一个元素匹配给定的谓词，是短路终端操作：找到第一个匹配的元素就立即返回 `true`，不必求值剩余元素。流为空时返回 `false`，并且完全不调用谓词。

由于是短路操作，谓词可能只对一部分元素求值。这个操作求值的是谓词在元素上的存在量词（存在 x 使 P(x)）。谓词抛出的异常会原样传给调用方。

## 参数

<dl class="api-list">
<dt><code>predicate</code></dt>
<dd>非干扰、无状态的 <code>Predicate</code>，逐个应用到元素上判断是否匹配。为 <code>null</code> 时会在求值过程中抛 <code>NullPointerException</code>。</dd>
</dl>

## 返回值

返回 `boolean`：至少有一个元素匹配时返回 `true`，否则返回 `false`；流为空时返回 `false`。

## 异常

| 情况 | 抛出的异常 |
|---|---|
| `predicate` 为 `null` | `NullPointerException` |

## 示例

**存在匹配与全部不匹配**

<!-- doctest java/util/stream/Stream/StreamJob033.java#anyMatch-basic -->
```java
System.out.println("有负数: " + Stream.of(1, -2, 3).anyMatch(n -> n < 0));
// => 有负数: true
System.out.println("都是正数: " + Stream.of(1, 2, 3).anyMatch(n -> n < 0));
// => 都是正数: false
```
<!-- /doctest -->

**空流返回 false，且不求值谓词**

<!-- doctest java/util/stream/Stream/StreamJob033.java#anyMatch-empty -->
```java
final int[] anyMatchCalls = {0};
boolean anyOfEmpty = Stream.<Integer>empty().anyMatch(n -> {
    anyMatchCalls[0]++;
    return true;
});
System.out.println("empty.anyMatch: " + anyOfEmpty + "，predicate 调用次数: " + anyMatchCalls[0]);
// => empty.anyMatch: false，predicate 调用次数: 0
```
<!-- /doctest -->

**找到匹配就短路**

<!-- doctest java/util/stream/Stream/StreamJob033.java#anyMatch-short-circuit -->
```java
final int[] anyMatchShortCalls = {0};
boolean anyGreaterThanTwo = Stream.of(1, 2, 3, 4).anyMatch(n -> {
    anyMatchShortCalls[0]++;
    return n > 2;
});
System.out.println("anyMatch(n > 2): " + anyGreaterThanTwo + "，predicate 调用次数: "
        + anyMatchShortCalls[0]);
// => anyMatch(n > 2): true，predicate 调用次数: 3
```
<!-- /doctest -->

第三个元素 `3` 已经满足 `n > 2`，谓词只调用了 3 次，后面的 `4` 不再检查。

**谓词为 null**

<!-- doctest java/util/stream/Stream/StreamJob033.java#anyMatch-null -->
```java
try {
    Stream.of(1, 2).anyMatch(null);
} catch (NullPointerException e) {
    System.out.println("anyMatch(null): " + e.getClass().getName());
// => anyMatch(null): java.lang.NullPointerException
}
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.stream.Stream#anyMatch}}

## 参见

- {{Jref java.util.stream.Stream#allMatch}}：是否所有元素都匹配
- {{Jref java.util.stream.Stream#noneMatch}}：是否没有元素匹配
- {{Jref java.util.stream.Stream#filter}}：只保留匹配的元素
- [`Stream`](../index.md)：这个类型的全部成员
