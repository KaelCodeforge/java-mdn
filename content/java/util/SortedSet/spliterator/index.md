---
title: spliterator()
compat: java.util.SortedSet#spliterator
---

# spliterator()

```java
public Spliterator<E> spliterator()
```

## 描述

在本有序集合的元素上创建一个 `Spliterator`（可拆分迭代器），它报告 `DISTINCT`、`SORTED` 和 `ORDERED` 特性。

实现类应当说明是否还报告了其他特性值。拆分器的比较器（见 `Spliterator.getComparator()`）在集合的 {{Jref java.util.SortedSet#comparator}} 为 `null` 时必须为 `null`；否则必须与集合的比较器相同，或者至少规定同一个全序。

默认实现从集合的迭代器创建一个**延迟绑定**（late-binding）的拆分器，继承集合迭代器的快速失败（fail-fast）性质，其比较器与集合的比较器相同；它额外报告 `SIZED` 特性，实现注释还指出它报告 `SUBSIZED`。

## 返回值

返回遍历本有序集合元素的 `Spliterator<E>`。它必须报告以下特性：

- `DISTINCT`：元素不重复；
- `SORTED`：元素按排序顺序遍历；
- `ORDERED`：遍历顺序有定义。

## 示例

<!-- doctest java/util/SortedSet/SortedSetJob081.java#spliterator-basic -->
```java
SortedSet<String> spSet = new TreeSet<>(Arrays.asList("b", "c", "a"));
Spliterator<String> sp = spSet.spliterator();
System.out.println("DISTINCT -> " + sp.hasCharacteristics(Spliterator.DISTINCT));
// => DISTINCT -> true
System.out.println("SORTED -> " + sp.hasCharacteristics(Spliterator.SORTED));
// => SORTED -> true
System.out.println("ORDERED -> " + sp.hasCharacteristics(Spliterator.ORDERED));
// => ORDERED -> true
System.out.println("SIZED -> " + sp.hasCharacteristics(Spliterator.SIZED));
// => SIZED -> true
System.out.println("estimateSize() -> " + sp.estimateSize());
// => estimateSize() -> 3
System.out.println("getComparator() 自然顺序 -> " + sp.getComparator());
// => getComparator() 自然顺序 -> null
System.out.println("遍历结果 -> " + StreamSupport.stream(spSet.spliterator(), false).collect(Collectors.toList()));
// => 遍历结果 -> [a, b, c]
SortedSet<String> spReversed = new TreeSet<>(Collections.reverseOrder());
spReversed.addAll(Arrays.asList("a", "b", "c"));
Spliterator<String> rsp = spReversed.spliterator();
System.out.println("逆序集 getComparator() 非空 -> " + (rsp.getComparator() != null));
// => 逆序集 getComparator() 非空 -> true
System.out.println("逆序集遍历 -> " + StreamSupport.stream(rsp, false).collect(Collectors.toList()));
// => 逆序集遍历 -> [c, b, a]
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.SortedSet#spliterator}}

## 参见

- {{Jref java.util.SortedSet#comparator}} —— 拆分器的比较器与它保持一致
- {{Jref java.util.SortedSet#first}} —— 拆分器的遍历顺序从首元素开始
- [`SortedSet`](../index.md) —— 这个接口的全部成员
