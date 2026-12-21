---
title: subSet()
compat: java.util.SortedSet#subSet
---

# subSet()

```java
public abstract SortedSet<E> subSet(E fromElement, E toElement)
```

## 描述

返回本集合中元素值范围从 `fromElement`（包含）到 `toElement`（不包含）的那一部分视图。

视图支持原集合支持的全部可选集合操作。尝试向视图插入范围之外的元素会抛出 `IllegalArgumentException`。

## 参数

<dl class="api-list">
<dt><code>fromElement</code></dt>
<dd>返回集合的低端点，包含在结果内。</dd>
<dt><code>toElement</code></dt>
<dd>返回集合的高端点，不包含在结果内。</dd>
</dl>

## 返回值

返回一个 `SortedSet<E>` 视图，元素范围为 `fromElement <= e < toElement`。范围是半开的：两端点的值相等时返回空集合。

这个视图**由本集合支撑**，不是拷贝：修改视图会反映到原集合，反之亦然。

## 异常

| 情况 | 抛出的异常 |
|---|---|
| `fromElement` 与 `toElement` 无法用本集合的比较器（或没有比较器时的自然顺序）互相比较 | `ClassCastException` |
| `fromElement` 或 `toElement` 为 `null` 且本集合不允许 `null` 元素 | `NullPointerException` |
| `fromElement` 大于 `toElement`；或者本集合本身是限定范围的视图，而任一端点落在其范围之外 | `IllegalArgumentException` |

实现类可以选择（但不强制）在端点无法与集合中现有元素比较时抛出 `ClassCastException`。

## 示例

<!-- doctest java/util/SortedSet/SortedSetJob081.java#subSet-basic -->
```java
SortedSet<Integer> subBase = new TreeSet<>(Arrays.asList(10, 20, 30, 40, 50));
SortedSet<Integer> sub = subBase.subSet(20, 50);
System.out.println("subSet(20, 50)，左闭右开 -> " + sub);
// => subSet(20, 50)，左闭右开 -> [20, 30, 40]
System.out.println("from == to -> " + subBase.subSet(30, 30));
// => from == to -> []
sub.add(35);
System.out.println("视图里加 35 -> 视图 " + sub + "，原集合 -> " + subBase);
// => 视图里加 35 -> 视图 [20, 30, 35, 40]，原集合 -> [10, 20, 30, 35, 40, 50]
try {
    sub.add(50);
} catch (IllegalArgumentException ex) {
    System.out.println("往视图加 50 -> " + ex.getClass().getSimpleName());
// => 往视图加 50 -> IllegalArgumentException
}
try {
    subBase.subSet(40, 20);
} catch (IllegalArgumentException ex) {
    System.out.println("from > to -> " + ex.getClass().getSimpleName());
// => from > to -> IllegalArgumentException
}
SortedSet<Object> mixed = new TreeSet<>();
mixed.add(10);
try {
    mixed.subSet(10, "z");
} catch (ClassCastException ex) {
    System.out.println("不可比较的端点 -> " + ex.getClass().getSimpleName());
// => 不可比较的端点 -> ClassCastException
}
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.SortedSet#subSet}}

## 参见

- {{Jref java.util.SortedSet#headSet}} —— 只限定高端点
- {{Jref java.util.SortedSet#tailSet}} —— 只限定低端点
- [`SortedSet`](../index.md) —— 这个接口的全部成员
