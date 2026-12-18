---
title: filter()
compat: java.util.stream.LongStream#filter
---

# filter()

```java
public abstract LongStream filter(java.util.function.LongPredicate predicate)
```

## 描述

返回只包含满足指定谓词的元素的流。

## 参数

<dl class="api-list">
<dt><code>predicate</code></dt>
<dd>非干扰（non-interfering）、无状态（stateless）的谓词，对每个元素求值以决定它是否应被保留。</dd>
</dl>

## 返回值

返回新的 `LongStream`，由当前流中让 `predicate` 返回 `true` 的元素组成，保持原有顺序。这是中间操作（惰性执行），不消耗原流；多个 `filter` 可以连续串联，效果是条件的交集。

## 示例

<!-- doctest java/util/stream/LongStream/LongStreamExtrasTerminal.java#filter-basic -->
```java
System.out.println("保留偶数：" + LongStream.rangeClosed(1L, 10L).filter(n -> n % 2L == 0L).boxed().collect(Collectors.toList()));
// => 保留偶数：[2, 4, 6, 8, 10]
System.out.println("连续 filter 取交集：" + LongStream.rangeClosed(1L, 20L).filter(n -> n % 2L == 0L).filter(n -> n % 3L == 0L).boxed().collect(Collectors.toList()));
// => 连续 filter 取交集：[6, 12, 18]
System.out.println("全部过滤掉：" + LongStream.rangeClosed(1L, 5L).filter(n -> n > 100L).count());
// => 全部过滤掉：0
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.stream.LongStream#filter}}

## 参见

- {{Jref java.util.stream.LongStream#map}}：一对一变换元素
- {{Jref java.util.stream.LongStream#flatMap}}：一对多展开元素
- {{Jref java.util.stream.LongStream#distinct}}：按数值去重
- {{Jref java.util.stream.LongStream#count}}：统计筛选后的个数
- [`LongStream`](../index.md) —— 这个类型的全部成员
