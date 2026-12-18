---
title: anyMatch()
compat: java.util.stream.LongStream#anyMatch
---

# anyMatch()

```java
public abstract boolean anyMatch(java.util.function.LongPredicate predicate)
```

## 描述

判断流中是否有**任意**元素满足给定谓词。一旦找到匹配的元素就立即返回 `true`，不需要判定结果时不会对全部元素求值；流为空时返回 `false`，且不会调用谓词。

这是一个**短路终结操作**，计算的是谓词在流元素上的存在量化（存在某个 x 使 P(x) 成立）。

## 参数

<dl class="api-list">
<dt><code>predicate</code></dt>
<dd>要应用到每个元素上的谓词，用来判断元素是否满足条件。必须是非干扰（non-interfering）、无状态（stateless）的。</dd>
</dl>

## 返回值

返回 `boolean`：流中只要有任意一个元素匹配谓词就返回 `true`；所有元素都不匹配或流为空时返回 `false`。

## 示例

<!-- doctest java/util/stream/LongStream/LongStreamExtrasTerminal.java#anyMatch-basic -->
```java
System.out.println("[1,2,3] 有大于 2 的：" + LongStream.of(1L, 2L, 3L).anyMatch(n -> n > 2L));
// => [1,2,3] 有大于 2 的：true
System.out.println("[1,2,3] 有大于 5 的：" + LongStream.of(1L, 2L, 3L).anyMatch(n -> n > 5L));
// => [1,2,3] 有大于 5 的：false
System.out.println("空流 anyMatch 恒为 false：" + LongStream.empty().anyMatch(n -> true));
// => 空流 anyMatch 恒为 false：false
System.out.println("rangeClosed(1, 10) 有偶数：" + LongStream.rangeClosed(1L, 10L).anyMatch(n -> n % 2L == 0L));
// => rangeClosed(1, 10) 有偶数：true
```
<!-- /doctest -->

空流的 `anyMatch` 对任何谓词都是 `false`，与 `allMatch` 的“空真”正好相对。

## 版本兼容性

{{Compat java.util.stream.LongStream#anyMatch}}

## 参见

- {{Jref java.util.stream.LongStream#allMatch}}：是否所有元素都匹配
- {{Jref java.util.stream.LongStream#noneMatch}}：是否没有任何元素匹配
- {{Jref java.util.stream.LongStream#findAny}}：找出一个匹配的元素
- [`LongStream`](../index.md) —— 这个类型的全部成员
