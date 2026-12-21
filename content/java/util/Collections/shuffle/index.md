---
title: shuffle()
compat: java.util.Collections#shuffle
---

# shuffle()

```java
public static void shuffle(java.util.List<?> list)
public static void shuffle(java.util.List<?> list, java.util.Random random)
```

## 描述

`Collections.shuffle` 随机地重新排列指定列表中的元素。不带 `Random` 的重载使用默认的随机源，所有排列出现的概率近似相等；带 `Random` 的重载使用指定的随机源，在随机源公平的前提下，所有排列出现的概率相等。

所谓“近似”是因为默认随机源只是近似无偏的独立随机位来源；如果随机位来源完全理想，算法会以相等的概率选择所有排列。

实现上，它从最后一个元素向前遍历到第二个元素，反复把一个随机选中的元素交换到“当前位置”。每次随机选取的元素来自列表从第一个元素到当前位置（含）的这一部分。因此列表本身被原地修改，元素个数不变，只是顺序变了。

本方法运行时间为线性时间。如果指定列表没有实现 `RandomAccess` 接口且规模较大，本实现会先把列表内容转储到数组中，打乱数组后再写回列表。这避免了原地打乱“顺序访问”列表时可能出现的二次方行为。

带 `Random` 的重载用指定的随机源 `random` 随机置换列表；假设随机源是公平的，所有排列以相等的概率出现。

## 参数

<dl class="api-list">
<dt><code>list</code></dt>
<dd>要打乱的列表。</dd>
<dt><code>random</code></dt>
<dd>用来打乱列表的随机源。</dd>
</dl>

## 返回值

没有返回值。

## 异常

| 情况 | 抛出的异常 |
|---|---|
| 指定列表或其列表迭代器不支持 `set` 操作（例如不可变列表） | `UnsupportedOperationException` |

## 示例

**用固定种子的随机源打乱（结果可复现）**

<!-- doctest java/util/Collections/CollectionsJob012Examples.java#shuffle-basic -->
```java
{
    List<Integer> list = new ArrayList<Integer>(Arrays.asList(1, 2, 3, 4, 5));
    Collections.shuffle(list, new Random(42));
    System.out.println("shuffled -> " + list + ", size -> " + list.size());
// => shuffled -> [2, 3, 4, 5, 1], size -> 5
    List<Integer> sorted = new ArrayList<Integer>(list);
    Collections.sort(sorted);
    System.out.println("same elements -> " + sorted);
// => same elements -> [1, 2, 3, 4, 5]
}
```
<!-- /doctest -->

**列表不支持 `set`**

<!-- doctest java/util/Collections/CollectionsJob012Examples.java#shuffle-unmodifiable -->
```java
{
    List<String> fixed = Collections.unmodifiableList(new ArrayList<String>(Arrays.asList("a", "b")));
    try {
        Collections.shuffle(fixed, new Random(1));
    } catch (UnsupportedOperationException e) {
        System.out.println("shuffle -> " + e.getClass().getSimpleName());
// => shuffle -> UnsupportedOperationException
    }
}
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.Collections#shuffle-List, java.util.Collections#shuffle-List-Random}}

## 参见

- {{Jref java.util.Collections#reverse}}：反转顺序，结果确定
- {{Jref java.util.Collections#rotate}}：按固定距离循环移动
- {{Jref java.util.Collections#swap}}：交换列表中两个位置上的元素
- [`Collections`](../index.md)
