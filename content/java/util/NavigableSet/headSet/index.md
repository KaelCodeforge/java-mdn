---
title: headSet()
compat: java.util.NavigableSet#headSet
---

# headSet()

`NavigableSet` 的 **`headSet`** 返回本集合中「小于 `toElement`」那部分元素的**范围视图**。单参数重载等价于 `headSet(toElement, false)`，即不包含 `toElement`；双参数重载用 `inclusive` 决定上界是否包含在视图内。

返回的是**视图**而不是副本：它与本集合共享底层数据，对视图或原集合的修改会互相反映；视图支持本集合支持的全部可选集合操作，但向视图插入范围之外的元素会抛出 `IllegalArgumentException`。

```java
public abstract SortedSet<E> headSet(E toElement)
public abstract NavigableSet<E> headSet(E toElement, boolean inclusive)
```

## 参数

<dl class="api-list">
<dt><code>toElement</code></dt>
<dd>返回视图的上界。单参数版与 <code>inclusive = false</code> 时视图包含严格小于它的元素。</dd>
<dt><code>inclusive</code></dt>
<dd>为 <code>true</code> 时上界包含在返回视图中（元素小于或等于 <code>toElement</code>）；为 <code>false</code> 时只包含严格小于它的元素。</dd>
</dl>

## 返回值

返回本集合中元素小于（`inclusive` 为 `true` 时小于或等于）`toElement` 的视图。

- 双参数重载返回 `NavigableSet<E>`；单参数重载声明返回 `SortedSet<E>`，但任何 `NavigableSet` 的子集都必须实现 `NavigableSet` 接口，实现类（如 `TreeSet`）通常把它覆盖为返回 `NavigableSet<E>`。
- 视图由本集合支撑：视图中的修改会反映到本集合，本集合的修改也会反映到视图；
- 视图支持本集合支持的全部可选集合操作；试图插入范围之外的元素会抛 `IllegalArgumentException`。

## 异常

| 情况 | 抛出的异常 |
|---|---|
| `toElement` 与本集合的比较器不兼容（集合没有比较器时，`toElement` 没有实现 `Comparable`）。实现类可以但不要求在此处抛出，也可以在无法与集合中现有元素比较时抛出 | `ClassCastException` |
| `toElement` 为 `null`，且该集合不允许 `null` 元素 | `NullPointerException` |
| 本集合本身已有范围限制，而 `toElement` 落在该范围之外 | `IllegalArgumentException` |

单参数重载与 `SortedSet.headSet` 的约定相同：`fromElement` 与上界、比较器不兼容或越出受限范围时分别抛出上述异常，等价于 `headSet(toElement, false)`。

## 示例

**不含上界的范围视图**

<!-- doctest java/util/NavigableSet/NavigableSetJob067.java#headSet-basic -->
```java
NavigableSet<Integer> headBase = setOf(10, 20, 30, 40);
SortedSet<Integer> head = headBase.headSet(30);
System.out.println("headSet(30) -> " + head);
// => headSet(30) -> [10, 20]
head.add(25);
System.out.println("向视图加 25 后原集合 -> " + headBase);
// => 向视图加 25 后原集合 -> [10, 20, 25, 30, 40]
headBase.add(28);
System.out.println("原集合加 28 后视图 -> " + head);
// => 原集合加 28 后视图 -> [10, 20, 25, 28]
```
<!-- /doctest -->

**用 `inclusive` 控制是否包含上界**

<!-- doctest java/util/NavigableSet/NavigableSetJob067.java#headSet-inclusive -->
```java
NavigableSet<Integer> headIncBase = setOf(10, 20, 30, 40);
System.out.println("headSet(30) -> " + headIncBase.headSet(30));
// => headSet(30) -> [10, 20]
System.out.println("headSet(30, true) -> " + headIncBase.headSet(30, true));
// => headSet(30, true) -> [10, 20, 30]
System.out.println("headSet(10, false) -> " + headIncBase.headSet(10, false));
// => headSet(10, false) -> []
System.out.println("headSet(5, true) -> " + headIncBase.headSet(5, true));
// => headSet(5, true) -> []
```
<!-- /doctest -->

**越界写入与 `null` 参数**

<!-- doctest java/util/NavigableSet/NavigableSetJob067.java#headSet-errors -->
```java
NavigableSet<Integer> headErr = setOf(10, 20, 30);
try {
    headErr.headSet(20).add(20);
} catch (IllegalArgumentException e) {
    System.out.println("向 headSet(20) 视图插入 20 -> " + e.getClass().getSimpleName() + ": " + e.getMessage());
// => 向 headSet(20) 视图插入 20 -> IllegalArgumentException: key out of range
}
try {
    headErr.headSet(null, true);
} catch (NullPointerException e) {
    System.out.println("headSet(null, true) -> " + e.getClass().getSimpleName());
// => headSet(null, true) -> NullPointerException
}
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.NavigableSet#headSet-T, java.util.NavigableSet#headSet-T-boolean}}

## 参见

- {{Jref java.util.NavigableSet#tailSet}} —— 大于（或等于）下界的那部分视图
- {{Jref java.util.NavigableSet#subSet}} —— 同时指定上下界的范围视图
- [`NavigableSet`](../index.md) —— 这个接口的全部成员
