---
title: noneMatch()
compat: java.util.stream.LongStream#noneMatch
---

# noneMatch()

```java
public abstract boolean noneMatch(java.util.function.LongPredicate predicate)
```

## 描述

`noneMatch` 返回本流是否没有任何元素匹配给定谓词。它不一定对所有元素都求值：只要有一个元素匹配就可以立即得出 `false`（短路）。如果流为空则返回 `true`，且不会调用谓词。它是短路终结操作，等价于对谓词的否定做全称量化。

## 参数

<dl class="api-list">
<dt><code>predicate</code></dt>
<dd>无干扰、无状态的谓词（<code>LongPredicate</code>），用于判断每个元素是否匹配。</dd>
</dl>

## 返回值

返回 `boolean`：当流中没有元素满足 `predicate`（包括流为空）时返回 `true`，只要存在一个满足条件的元素就返回 `false`。

## 示例

<!-- doctest java/util/stream/LongStream/LongStreamJob026.java#noneMatch-basic -->
```java
System.out.println("都不大于 10: " + LongStream.of(1, 2, 3).noneMatch(x -> x > 10));
// => 都不大于 10: true
System.out.println("有元素大于 2: " + LongStream.of(1, 2, 3).noneMatch(x -> x > 2));
// => 有元素大于 2: false
System.out.println("空流: " + LongStream.empty().noneMatch(x -> true));
// => 空流: true
int[] calls = {0};
boolean result = LongStream.of(1, 2, 3, 4).noneMatch(x -> {
    calls[0]++;
    return x > 2;
});
System.out.println("短路返回: " + result);
// => 短路返回: false
System.out.println("谓词调用次数: " + calls[0]);
// => 谓词调用次数: 3
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.stream.LongStream#noneMatch}}

## 参见

- {{Jref java.util.stream.LongStream#allMatch}}：是否所有元素都匹配（空流为 <code>true</code>）
- {{Jref java.util.stream.LongStream#anyMatch}}：是否至少有一个元素匹配（空流为 <code>false</code>）
- {{Jref java.util.stream.LongStream#filter}}：只保留匹配的元素
- [`LongStream`](../index.md) —— 这个类型的全部成员
