---
title: subSet()
compat: java.util.TreeSet#subSet
---

# subSet()

```java
public SortedSet<E> subSet(E fromElement, E toElement)
public NavigableSet<E> subSet(E fromElement, boolean fromInclusive, E toElement, boolean toInclusive)
```

## 描述

`TreeSet` 的 **`subSet`** 返回这个集合中一段范围元素的视图；两参数重载固定包含下界、不包含上界，四参数重载可分别控制上下界是否包含。视图由原集合支撑：修改视图会反映到原集合，修改原集合也会反映到视图，且视图支持原集合支持的全部可选集合操作。视图带有范围限制：试图向视图插入范围之外的元素会抛出 `IllegalArgumentException`。

## 参数

<dl class="api-list">
<dt><code>fromElement</code></dt>
<dd>返回视图的低位端点。两参数重载总是包含该端点；四参数重载由 <code>fromInclusive</code> 决定是否包含。</dd>
<dt><code>toElement</code></dt>
<dd>返回视图的高位端点。两参数重载总是不包含该端点；四参数重载由 <code>toInclusive</code> 决定是否包含。</dd>
<dt><code>fromInclusive</code></dt>
<dd>为 <code>true</code> 时低位端点 <code>fromElement</code> 包含在返回视图里；为 <code>false</code> 时不包含。</dd>
<dt><code>toInclusive</code></dt>
<dd>为 <code>true</code> 时高位端点 <code>toElement</code> 包含在返回视图里；为 <code>false</code> 时不包含。</dd>
</dl>

## 返回值

返回这个集合中位于 `[fromElement, toElement)` 范围内元素的**视图**，不是拷贝。两参数重载等价于 `subSet(fromElement, true, toElement, false)`，返回 `SortedSet<E>`；四参数重载返回 `NavigableSet<E>`。如果 `fromElement` 与 `toElement` 相等，除两端都包含外，返回的集合为空。

## 异常

| 情况 | 抛出的异常 |
|---|---|
| `fromElement` 与 `toElement` 无法用本集合的比较器（没有比较器时用自然顺序）相互比较；实现也可能在任一端点无法与集合当前元素比较时抛出 | `ClassCastException` |
| `fromElement` 或 `toElement` 为 `null`，且集合使用自然顺序，或其比较器不允许 `null` | `NullPointerException` |
| `fromElement` 大于 `toElement`；或本集合本身已有范围限制，而 `fromElement` 或 `toElement` 落在该范围之外 | `IllegalArgumentException` |

## 示例

**两端闭开与四参范围**

<!-- doctest java/util/TreeSet/TreeSetJob044.java#subSet-basic -->
```java
TreeSet<Integer> base = new TreeSet<>(Arrays.asList(10, 20, 30, 40, 50));
SortedSet<Integer> sub = base.subSet(20, 50);
System.out.println("subSet(20, 50) -> " + sub);
// => subSet(20, 50) -> [20, 30, 40]
System.out.println("subSet(30, 30) 两端相等 -> " + base.subSet(30, 30));
// => subSet(30, 30) 两端相等 -> []
NavigableSet<Integer> nav = base.subSet(20, false, 50, true);
System.out.println("subSet(20, false, 50, true) -> " + nav);
// => subSet(20, false, 50, true) -> [30, 40, 50]
System.out.println("四参两端都包含 -> " + base.subSet(20, true, 30, true));
// => 四参两端都包含 -> [20, 30]
NavigableSet<Integer> view = base.subSet(20, true, 40, true);
view.add(25);
System.out.println("向视图加 25 后原集合 -> " + base);
// => 向视图加 25 后原集合 -> [10, 20, 25, 30, 40, 50]
base.remove(30);
System.out.println("从原集合删 30 后视图 -> " + view);
// => 从原集合删 30 后视图 -> [20, 25, 40]
view.remove(40);
System.out.println("从视图删 40 后原集合 -> " + base);
// => 从视图删 40 后原集合 -> [10, 20, 25, 50]
try {
    view.add(10);
} catch (IllegalArgumentException ex) {
    System.out.println("向视图加范围外元素 -> " + ex.getClass().getSimpleName());
// => 向视图加范围外元素 -> IllegalArgumentException
}
```
<!-- /doctest -->

**边界与异常**

<!-- doctest java/util/TreeSet/TreeSetJob044.java#subSet-errors -->
```java
TreeSet<Integer> subErr = new TreeSet<>(Arrays.asList(1, 2, 3, 4, 5));
try {
    subErr.subSet(null, 3);
} catch (NullPointerException ex) {
    System.out.println("fromElement 为 null -> " + ex.getClass().getSimpleName());
// => fromElement 为 null -> NullPointerException
}
try {
    subErr.subSet(4, 2);
} catch (IllegalArgumentException ex) {
    System.out.println("fromElement 大于 toElement -> " + ex.getClass().getSimpleName());
// => fromElement 大于 toElement -> IllegalArgumentException
}
SortedSet<Integer> bounded = subErr.subSet(2, 5);
try {
    bounded.subSet(1, 3);
} catch (IllegalArgumentException ex) {
    System.out.println("在有界视图上取超范围子集 -> " + ex.getClass().getSimpleName());
// => 在有界视图上取超范围子集 -> IllegalArgumentException
}
TreeSet<Object> subMixed = new TreeSet<>();
subMixed.add("a");
try {
    subMixed.subSet("a", Integer.valueOf(1));
} catch (ClassCastException ex) {
    System.out.println("端点类型不可比较 -> " + ex.getClass().getSimpleName());
// => 端点类型不可比较 -> ClassCastException
}
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.TreeSet#subSet-T-T, java.util.TreeSet#subSet-T-boolean-T-boolean}}

## 参见

- {{Jref java.util.TreeSet#headSet}} —— 只要小于上界的视图
- {{Jref java.util.TreeSet#tailSet}} —— 只要大于或等于下界的视图
- {{Jref java.util.TreeSet#descendingSet}} —— 反向遍历同一集合的视图
- [`TreeSet`](../index.md) —— 这个类型的全部成员
