---
title: spliterator()
compat: java.util.TreeSet#spliterator
---

# spliterator()

```java
public Spliterator<E> spliterator()
```

## 描述

`TreeSet` 的 **`spliterator`** 返回一个遍历集合元素的分割迭代器：它是**延迟绑定**（late-binding）且 **fail-fast** 的，并且报告自身元素有序、去重、已按集合顺序排序。

返回的分割迭代器报告以下特征：`Spliterator.SIZED`、`Spliterator.DISTINCT`、`Spliterator.SORTED` 和 `Spliterator.ORDERED`。重写实现应当在文档中说明额外报告的特征值。

分割迭代器的比较器就是集合的比较器：当 `TreeSet` 使用自然顺序（`comparator()` 返回 `null`）时，`Spliterator.getComparator()` 也返回 `null`；否则返回的比较器与集合的比较器是同一个，或者至少给出相同的全序。

它采用延迟绑定与 fail-fast 设计：绑定在首次遍历、首次分割或首次查询大小时才建立；集合在创建分割迭代器之后被结构修改时，后续遍历会抛出 `ConcurrentModificationException`。

## 返回值

返回覆盖这个集合中所有元素的 `Spliterator<E>`。

## 示例

<!-- doctest java/util/TreeSet/TreeSetJob044.java#spliterator-basic -->
```java
TreeSet<String> set = new TreeSet<>(Arrays.asList("banana", "apple", "cherry"));
Spliterator<String> sp = set.spliterator();
System.out.println("SIZED -> " + sp.hasCharacteristics(Spliterator.SIZED));
// => SIZED -> true
System.out.println("DISTINCT -> " + sp.hasCharacteristics(Spliterator.DISTINCT));
// => DISTINCT -> true
System.out.println("SORTED -> " + sp.hasCharacteristics(Spliterator.SORTED));
// => SORTED -> true
System.out.println("ORDERED -> " + sp.hasCharacteristics(Spliterator.ORDERED));
// => ORDERED -> true
System.out.println("estimateSize -> " + sp.estimateSize());
// => estimateSize -> 3
System.out.println("getExactSizeIfKnown -> " + sp.getExactSizeIfKnown());
// => getExactSizeIfKnown -> 3
System.out.println("自然顺序 getComparator -> " + sp.getComparator());
// => 自然顺序 getComparator -> null
StringBuilder first = new StringBuilder();
boolean advanced = sp.tryAdvance(first::append);
System.out.println("tryAdvance 成功 -> " + advanced + "，取到 -> " + first + "，estimateSize -> " + sp.estimateSize());
// => tryAdvance 成功 -> true，取到 -> apple，estimateSize -> 3
StringBuilder rest = new StringBuilder();
sp.forEachRemaining(s -> rest.append(s).append(" "));
System.out.println("forEachRemaining -> " + rest.toString().trim());
// => forEachRemaining -> banana cherry
TreeSet<Integer> desc = new TreeSet<>(Collections.reverseOrder());
desc.addAll(Arrays.asList(1, 3, 2));
Spliterator<Integer> descSp = desc.spliterator();
System.out.println("逆序集合 comparator 非 null -> " + (descSp.getComparator() != null));
// => 逆序集合 comparator 非 null -> true
System.out.println("逆序 comparator.compare(1, 2) > 0 -> " + (descSp.getComparator().compare(1, 2) > 0));
// => 逆序 comparator.compare(1, 2) > 0 -> true
Spliterator<String> emptySp = new TreeSet<String>().spliterator();
System.out.println("空集合 estimateSize -> " + emptySp.estimateSize() + "，tryAdvance -> " + emptySp.tryAdvance(s -> { }));
// => 空集合 estimateSize -> 0，tryAdvance -> false
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.TreeSet#spliterator}}

## 参见

- {{Jref java.util.TreeSet#iterator}} —— 普通的升序迭代器
- {{Jref java.util.TreeSet#descendingIterator}} —— 降序迭代器
- {{Jref java.util.TreeSet#comparator}} —— 查看集合排序用的比较器
- [`TreeSet`](../index.md) —— 这个类型的全部成员
