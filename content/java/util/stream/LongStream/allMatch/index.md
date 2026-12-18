---
title: allMatch()
compat: java.util.stream.LongStream#allMatch
---

# allMatch()

```java
public abstract boolean allMatch(java.util.function.LongPredicate predicate)
```

## 描述

判断流中**所有**元素是否都满足给定谓词。只要发现一个不满足的就立即返回 `false`，所以不一定会对全部元素求值；流为空时返回 `true`，且不会调用谓词。

这是一个**短路终结操作**，计算的是谓词在流元素上的全称量化（对所有 x 都有 P(x)）。流为空时全称量化被视为“空真”，因此恒为 `true`。

## 参数

<dl class="api-list">
<dt><code>predicate</code></dt>
<dd>要应用到每个元素上的谓词，用来判断元素是否满足条件。必须是非干扰（non-interfering）、无状态（stateless）的。</dd>
</dl>

## 返回值

返回 `boolean`：如果流中所有元素都匹配谓词，或者流为空，返回 `true`；只要有一个元素不匹配就返回 `false`。

## 示例

<!-- doctest java/util/stream/LongStream/LongStreamExtrasTerminal.java#allMatch-basic -->
```java
System.out.println("全偶 [2,4,6]：" + LongStream.of(2L, 4L, 6L).allMatch(n -> n % 2L == 0L));
// => 全偶 [2,4,6]：true
System.out.println("含奇数 [2,3,4]：" + LongStream.of(2L, 3L, 4L).allMatch(n -> n % 2L == 0L));
// => 含奇数 [2,3,4]：false
System.out.println("空流 allMatch 恒为 true：" + LongStream.empty().allMatch(n -> false));
// => 空流 allMatch 恒为 true：true
System.out.println("全为正数：" + LongStream.rangeClosed(1L, 5L).allMatch(n -> n > 0L));
// => 全为正数：true
```
<!-- /doctest -->

注意最后一行：空流的 `allMatch` 对任何谓词都返回 `true`，连恒假谓词也不例外。

## 版本兼容性

{{Compat java.util.stream.LongStream#allMatch}}

## 参见

- {{Jref java.util.stream.LongStream#anyMatch}}：是否存在任意一个元素匹配
- {{Jref java.util.stream.LongStream#noneMatch}}：是否没有任何元素匹配
- {{Jref java.util.stream.LongStream#filter}}：只保留满足谓词的元素
- [`LongStream`](../index.md) —— 这个类型的全部成员
