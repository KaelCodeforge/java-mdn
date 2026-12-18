---
title: spliterator()
compat: java.util.Set#spliterator
---

# spliterator()

```java
public Spliterator<E> spliterator()
```

## 描述

创建一个遍历这个 set 中元素的 `Spliterator`。这个 `Spliterator` 会报告 `Spliterator.DISTINCT` 特征（集合的元素互不相等）。实现应当在文档中说明是否还报告其他特征值。

默认实现从 set 的 `Iterator` 创建一个**延迟绑定**（late-binding）的 spliterator，它继承 set 迭代器的 fail-fast 属性；此外还报告 `Spliterator.SIZED`（实现备注中说明还会报告 `Spliterator.SUBSIZED`）。具体实现可以覆盖它，例如 `HashSet` 与 `LinkedHashSet` 会直接基于内部表创建 spliterator，同样报告 `DISTINCT` 和 `SIZED`。

## 返回值

返回一个遍历这个 set 元素的 `Spliterator<E>`，其特征至少包含 `Spliterator.DISTINCT`。

## 示例

<!-- doctest java/util/Set/SetJob063.java#spliterator-basic -->
```java
Set<String> split = new LinkedHashSet<String>(Arrays.asList("a", "b", "c"));
Spliterator<String> sp = split.spliterator();
System.out.println("报告 DISTINCT -> " + sp.hasCharacteristics(Spliterator.DISTINCT));
// => 报告 DISTINCT -> true
System.out.println("报告 SIZED -> " + sp.hasCharacteristics(Spliterator.SIZED));
// => 报告 SIZED -> true
System.out.println("estimateSize -> " + sp.estimateSize());
// => estimateSize -> 3
List<String> collected = new ArrayList<String>();
sp.forEachRemaining(collected::add);
System.out.println("遍历结果 -> " + collected);
// => 遍历结果 -> [a, b, c]
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.Set#spliterator}}

## 参见

- {{Jref java.util.Set#iterator}} —— 顺序遍历的迭代器
- `java.util.Spliterator` —— 特征常量与拆分遍历接口
- [`Set`](../index.md) —— 这个接口的全部成员
