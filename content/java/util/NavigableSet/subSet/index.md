---
title: subSet()
compat: java.util.NavigableSet#subSet
---

# subSet()

```java
public abstract SortedSet<E> subSet(E fromElement, E toElement)
public abstract NavigableSet<E> subSet(E fromElement, boolean fromInclusive, E toElement, boolean toInclusive)
```

## 描述

`NavigableSet` 的 **`subSet`** 返回本集合中从 `fromElement` 到 `toElement` 的**范围视图**。

- `subSet(E fromElement, E toElement)`：等价于 `subSet(fromElement, true, toElement, false)`，即包含下界、不包含上界。
- `subSet(E fromElement, boolean fromInclusive, E toElement, boolean toInclusive)`：可以分别指定两端是否包含。

返回的是**视图**而不是副本：它与本集合共享底层数据，对视图或原集合的修改会互相反映；视图支持本集合支持的全部可选集合操作，但向视图插入范围之外的元素会抛出 `IllegalArgumentException`。

## 参数

<dl class="api-list">
<dt><code>fromElement</code></dt>
<dd>返回视图的低端点。双参数重载将它视为包含，相当于 <code>fromInclusive = true</code>。</dd>
<dt><code>toElement</code></dt>
<dd>返回视图的高端点。双参数重载将它视为不包含，相当于 <code>toInclusive = false</code>。</dd>
<dt><code>fromInclusive</code></dt>
<dd>为 <code>true</code> 时低端点包含在返回视图中。</dd>
<dt><code>toInclusive</code></dt>
<dd>为 <code>true</code> 时高端点包含在返回视图中。</dd>
</dl>

## 返回值

返回本集合中落在 `fromElement` 与 `toElement` 之间的视图：

- 端点是否包含由 `fromInclusive` 与 `toInclusive` 决定；如果 `fromElement` 与 `toElement` 相等，除非两个包含标志都为 `true`，否则返回的集合为空（双参数重载两端相等时总是空集）；
- 双参数重载返回 `SortedSet<E>`，四参数重载返回 `NavigableSet<E>`；任何 `NavigableSet` 的子集都必须实现 `NavigableSet` 接口。

## 异常

| 情况 | 抛出的异常 |
|---|---|
| `fromElement` 与 `toElement` 无法用本集合的比较器（没有比较器时用自然顺序）相互比较。实现类可以但不要求在 `fromElement` 或 `toElement` 无法与集合中现有元素比较时抛出 | `ClassCastException` |
| `fromElement` 或 `toElement` 为 `null`，且该集合不允许 `null` 元素 | `NullPointerException` |
| `fromElement` 大于 `toElement`；或本集合本身已有范围限制，而 `fromElement` 或 `toElement` 落在该范围之外 | `IllegalArgumentException` |

双参数重载继承 `SortedSet.subSet` 的异常约定，与上述条件一致。

## 示例

**双参数版：包含下界、不包含上界**

<!-- doctest java/util/NavigableSet/NavigableSetJob067.java#subSet-basic -->
```java
NavigableSet<Integer> subBase = setOf(10, 20, 30, 40, 50);
SortedSet<Integer> sub = subBase.subSet(20, 40);
System.out.println("subSet(20, 40) -> " + sub);
// => subSet(20, 40) -> [20, 30]
sub.remove(30);
System.out.println("从视图删 30 后原集合 -> " + subBase);
// => 从视图删 30 后原集合 -> [10, 20, 40, 50]
subBase.add(30);
System.out.println("原集合加回 30 后视图 -> " + sub);
// => 原集合加回 30 后视图 -> [20, 30]
sub.add(25);
System.out.println("向视图加 25 后原集合 -> " + subBase);
// => 向视图加 25 后原集合 -> [10, 20, 25, 30, 40, 50]
```
<!-- /doctest -->

**四参数版：分别控制两端是否包含**

<!-- doctest java/util/NavigableSet/NavigableSetJob067.java#subSet-exclusive -->
```java
NavigableSet<Integer> subExBase = setOf(10, 20, 30, 40, 50);
System.out.println("subSet(20, false, 40, true) -> " + subExBase.subSet(20, false, 40, true));
// => subSet(20, false, 40, true) -> [30, 40]
System.out.println("subSet(20, true, 40, false) -> " + subExBase.subSet(20, true, 40, false));
// => subSet(20, true, 40, false) -> [20, 30]
System.out.println("两端相同且都包含 -> " + subExBase.subSet(30, true, 30, true));
// => 两端相同且都包含 -> [30]
System.out.println("两端相同、默认不含上界 -> " + subExBase.subSet(30, 30));
// => 两端相同、默认不含上界 -> []
```
<!-- /doctest -->

**上下界颠倒与越界写入**

<!-- doctest java/util/NavigableSet/NavigableSetJob067.java#subSet-errors -->
```java
NavigableSet<Integer> subErr = setOf(10, 20, 30);
try {
    subErr.subSet(30, 10);
} catch (IllegalArgumentException e) {
    System.out.println("from > to -> " + e.getClass().getSimpleName() + ": " + e.getMessage());
// => from > to -> IllegalArgumentException: fromKey > toKey
}
try {
    subErr.subSet(10, 30).add(30);
} catch (IllegalArgumentException e) {
    System.out.println("向视图插入范围外元素 -> " + e.getClass().getSimpleName() + ": " + e.getMessage());
// => 向视图插入范围外元素 -> IllegalArgumentException: key out of range
}
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.NavigableSet#subSet-T-T, java.util.NavigableSet#subSet-T-boolean-T-boolean}}

## 参见

- {{Jref java.util.NavigableSet#headSet}} —— 上界视图
- {{Jref java.util.NavigableSet#tailSet}} —— 下界视图
- [`NavigableSet`](../index.md) —— 这个接口的全部成员
