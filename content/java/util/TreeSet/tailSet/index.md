---
title: tailSet()
compat: java.util.TreeSet#tailSet
---

# tailSet()

```java
public SortedSet<E> tailSet(E fromElement)
public NavigableSet<E> tailSet(E fromElement, boolean inclusive)
```

## 描述

`TreeSet` 的 **`tailSet`** 返回一个由原集合支撑的视图，包含所有大于或等于 `fromElement` 的元素；带 `inclusive` 参数的重载可以改为严格大于 `fromElement`。视图由原集合支撑：修改视图会反映到原集合，修改原集合也会反映到视图，且视图支持原集合支持的全部可选集合操作。视图带有范围限制：试图向视图插入范围之外的元素会抛出 `IllegalArgumentException`。

## 参数

<dl class="api-list">
<dt><code>fromElement</code></dt>
<dd>返回视图的低位端点。单参数重载等价于 <code>tailSet(fromElement, true)</code>，包含该端点。</dd>
<dt><code>inclusive</code></dt>
<dd>为 <code>true</code> 时低位端点 <code>fromElement</code> 包含在返回视图里；为 <code>false</code> 时只包含严格大于它的元素。</dd>
</dl>

## 返回值

返回这个集合中大于（或大于或等于，取决于 `inclusive`）`fromElement` 的元素的**视图**，不是拷贝。单参数重载返回 `SortedSet<E>`；带 `inclusive` 的重载返回 `NavigableSet<E>`。如果集合中没有满足条件的元素，返回的视图为空。

## 异常

| 情况 | 抛出的异常 |
|---|---|
| `fromElement` 无法与本集合的比较器兼容（或没有比较器时 `fromElement` 未实现 `Comparable`）；实现也可能在 `fromElement` 无法与集合当前元素比较时抛出 | `ClassCastException` |
| `fromElement` 为 `null`，且集合使用自然顺序，或其比较器不允许 `null` | `NullPointerException` |
| 本集合本身已有范围限制，且 `fromElement` 落在该范围之外 | `IllegalArgumentException` |

## 示例

**包含与不包含端点**

<!-- doctest java/util/TreeSet/TreeSetJob044.java#tailSet-basic -->
```java
TreeSet<Integer> tailBase = new TreeSet<>(Arrays.asList(10, 20, 30, 40));
SortedSet<Integer> tail = tailBase.tailSet(30);
System.out.println("tailSet(30) -> " + tail);
// => tailSet(30) -> [30, 40]
System.out.println("tailSet(30, false) -> " + tailBase.tailSet(30, false));
// => tailSet(30, false) -> [40]
NavigableSet<Integer> tailInclusive = tailBase.tailSet(30, true);
System.out.println("tailSet(30, true) -> " + tailInclusive);
// => tailSet(30, true) -> [30, 40]
System.out.println("tailSet(50) 超出最大值 -> " + tailBase.tailSet(50));
// => tailSet(50) 超出最大值 -> []
tailInclusive.add(35);
System.out.println("向视图加 35 后原集合 -> " + tailBase);
// => 向视图加 35 后原集合 -> [10, 20, 30, 35, 40]
tailBase.remove(40);
System.out.println("原集合删 40 后视图 -> " + tailInclusive);
// => 原集合删 40 后视图 -> [30, 35]
try {
    tailInclusive.add(10);
} catch (IllegalArgumentException ex) {
    System.out.println("向视图加范围外元素 -> " + ex.getClass().getSimpleName());
// => 向视图加范围外元素 -> IllegalArgumentException
}
```
<!-- /doctest -->

**边界与异常**

<!-- doctest java/util/TreeSet/TreeSetJob044.java#tailSet-errors -->
```java
TreeSet<Integer> tailErr = new TreeSet<>(Arrays.asList(1, 2, 3, 4, 5));
try {
    tailErr.tailSet(null);
} catch (NullPointerException ex) {
    System.out.println("fromElement 为 null -> " + ex.getClass().getSimpleName());
// => fromElement 为 null -> NullPointerException
}
SortedSet<Integer> boundedTail = tailErr.tailSet(2);
System.out.println("tailSet(2) -> " + boundedTail);
// => tailSet(2) -> [2, 3, 4, 5]
try {
    boundedTail.tailSet(0);
} catch (IllegalArgumentException ex) {
    System.out.println("在有界视图上取超范围 tailSet -> " + ex.getClass().getSimpleName());
// => 在有界视图上取超范围 tailSet -> IllegalArgumentException
}
TreeSet<Object> tailMixed = new TreeSet<>();
tailMixed.add("a");
try {
    tailMixed.tailSet(Integer.valueOf(1)).first();
} catch (ClassCastException ex) {
    System.out.println("端点类型不可比较 -> " + ex.getClass().getSimpleName());
// => 端点类型不可比较 -> ClassCastException
}
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.TreeSet#tailSet-T, java.util.TreeSet#tailSet-T-boolean}}

## 参见

- {{Jref java.util.TreeSet#headSet}} —— 小于上界的视图
- {{Jref java.util.TreeSet#subSet}} —— 同时指定上下界的视图
- {{Jref java.util.TreeSet#ceiling}} —— 不建视图，查找大于或等于某元素的最小元素
- [`TreeSet`](../index.md) —— 这个类型的全部成员
