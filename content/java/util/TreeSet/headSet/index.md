---
title: headSet()
compat: java.util.TreeSet#headSet
---

# headSet()

```java
public SortedSet<E> headSet(E toElement)
public NavigableSet<E> headSet(E toElement, boolean inclusive)
```

## 描述

`TreeSet` 的 **`headSet`** 返回一个由原集合支撑的视图，包含所有小于 `toElement` 的元素；带 `inclusive` 参数的重载还能决定是否包含 `toElement` 本身（为 `true` 时包含）。视图由原集合支撑，修改视图会反映到原集合，修改原集合也会反映到视图，且视图支持原集合支持的全部可选操作。有界视图会把范围限制在 `toElement` 以内：试图向视图加入范围之外的元素会抛 `IllegalArgumentException`。

## 参数

<dl class="api-list">
<dt><code>toElement</code></dt>
<dd>返回子集的高位端点。</dd>
<dt><code>inclusive</code></dt>
<dd>为 <code>true</code> 时高位端点 <code>toElement</code> 包含在返回的视图里；为 <code>false</code> 时不包含。</dd>
</dl>

## 返回值

返回这个集合中满足上界条件的元素的视图，**不是拷贝**。单参数重载等价于 `headSet(toElement, false)`，它返回 `SortedSet<E>`；带 `inclusive` 的重载返回 `NavigableSet<E>`。

## 异常

| 情况 | 抛出的异常 |
|---|---|
| `toElement` 无法与本集合的比较器兼容（或没有比较器时 `toElement` 未实现 `Comparable`） | `ClassCastException` |
| `toElement` 为 `null`，且集合使用自然顺序，或比较器不允许 `null` | `NullPointerException` |
| 本集合本身已有范围限制，且 `toElement` 落在该范围之外 | `IllegalArgumentException` |

## 示例

**取小于端点（或无端点）的视图**

<!-- doctest java/util/TreeSet/TreeSetJob043.java#headSet-basic -->
```java
TreeSet<Integer> headOrig = new TreeSet<>();
headOrig.addAll(Arrays.asList(10, 20, 30, 40));
System.out.println("headSet(30) -> " + headOrig.headSet(30));
// => headSet(30) -> [10, 20]
System.out.println("headSet(30, true) -> " + headOrig.headSet(30, true));
// => headSet(30, true) -> [10, 20, 30]
System.out.println("headSet(5) -> " + headOrig.headSet(5));
// => headSet(5) -> []
NavigableSet<Integer> headView = headOrig.headSet(30, true);
headView.remove(20);
System.out.println("从视图移除 20 后原集合 -> " + headOrig);
// => 从视图移除 20 后原集合 -> [10, 30, 40]
try {
    headOrig.headSet(30, true).add(40);
} catch (IllegalArgumentException ex) {
    System.out.println("向视图加入范围外元素 -> " + ex.getClass().getSimpleName());
// => 向视图加入范围外元素 -> IllegalArgumentException
}
```
<!-- /doctest -->

**边界与异常**

<!-- doctest java/util/TreeSet/TreeSetJob043.java#headSet-errors -->
```java
TreeSet<Integer> headErr = new TreeSet<>();
headErr.add(1);
try {
    headErr.headSet(null);
} catch (NullPointerException ex) {
    System.out.println("toElement 为 null -> " + ex.getClass().getSimpleName());
// => toElement 为 null -> NullPointerException
}
TreeSet<Object> headMixed = new TreeSet<>();
headMixed.add("a");
try {
    headMixed.headSet(Integer.valueOf(1)).first();
} catch (ClassCastException ex) {
    System.out.println("不可比较的类型 -> " + ex.getClass().getSimpleName());
// => 不可比较的类型 -> ClassCastException
}
TreeSet<Integer> restricted = new TreeSet<>();
restricted.addAll(Arrays.asList(1, 2, 3, 4, 5));
SortedSet<Integer> head = restricted.headSet(3);
try {
    head.headSet(4);
} catch (IllegalArgumentException ex) {
    System.out.println("在有界视图上取超范围 headSet -> " + ex.getClass().getSimpleName());
// => 在有界视图上取超范围 headSet -> IllegalArgumentException
}
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.TreeSet#headSet-T, java.util.TreeSet#headSet-T-boolean}}

## 参见

- {{Jref java.util.TreeSet#subSet}} —— 同时指定上下界的视图
- {{Jref java.util.TreeSet#tailSet}} —— 大于或等于端点的视图
- {{Jref java.util.TreeSet#lower}} —— 不建视图，查找严格小于某元素的最大元素
- [`TreeSet`](../index.md) —— 这个类型的全部成员
