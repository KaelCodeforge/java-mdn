---
title: lastIndexOfSubList()
compat: java.util.Collections#lastIndexOfSubList
---

# lastIndexOfSubList()

```java
public static int lastIndexOfSubList(java.util.List<?> source, java.util.List<?> target)
```

## 描述

`Collections.lastIndexOfSubList` 返回目标列表 `target` 在源列表 `source` 中**最后一次出现**的起始下标；不存在这样的连续片段时返回 `-1`。更正式地说，返回满足 `source.subList(i, i+target.size()).equals(target)` 的最大下标 `i`，不存在时返回 `-1`。若 `target.size() > source.size()`，也返回 `-1`。

## 参数

<dl class="api-list">
<dt><code>source</code></dt>
<dd>要在其中查找 <code>target</code> 最后一次出现的列表。</dd>
<dt><code>target</code></dt>
<dd>要作为 <code>source</code> 的连续子序列查找的列表。</dd>
</dl>

## 返回值

返回 `int`：`target` 作为 `source` 的连续子序列最后一次出现的起始下标；找不到、或 `target` 比 `source` 还长时返回 `-1`。`target` 为空列表时返回 `source.size()`。比较连续片段用的是 `List.equals`，即按下标逐个元素比较。

## 示例

<!-- doctest java/util/Collections/CollectionsJob012Examples.java#lastIndexOfSubList-basic -->
```java
{
    List<String> source = Arrays.asList("a", "b", "c", "b", "c", "d");
    List<String> target = Arrays.asList("b", "c");
    System.out.println("last -> " + Collections.lastIndexOfSubList(source, target));
// => last -> 3
    System.out.println("missing -> " + Collections.lastIndexOfSubList(source, Arrays.asList("c", "b")));
// => missing -> 2
    System.out.println("target longer -> " + Collections.lastIndexOfSubList(source, Arrays.asList("a", "b", "c", "b", "c", "d", "e")));
// => target longer -> -1
    System.out.println("empty target -> " + Collections.lastIndexOfSubList(source, Collections.<String>emptyList()));
// => empty target -> 6
}
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.Collections#lastIndexOfSubList}}

## 参见

- {{Jref java.util.Collections#indexOfSubList}}：返回第一次出现的起始下标
- {{Jref java.util.Collections#frequency}}：统计某个元素出现的次数
- {{Jref java.util.List#subList}}：截取一段视图，可以直接拿来比较
- [`Collections`](../index.md)
