---
title: tailSet()
compat: java.util.NavigableSet#tailSet
---

# tailSet()

`NavigableSet` 的 **`tailSet`** 返回本集合中「大于 `fromElement`」那部分元素的**范围视图**。单参数重载等价于 `tailSet(fromElement, true)`，即包含 `fromElement`；双参数重载用 `inclusive` 决定下界是否包含在视图内。

返回的是**视图**而不是副本：它与本集合共享底层数据，对视图或原集合的修改会互相反映；视图支持本集合支持的全部可选集合操作，但向视图插入范围之外的元素会抛出 `IllegalArgumentException`。

```java
public abstract SortedSet<E> tailSet(E fromElement)
public abstract NavigableSet<E> tailSet(E fromElement, boolean inclusive)
```

## 参数

<dl class="api-list">
<dt><code>fromElement</code></dt>
<dd>返回视图的下界。单参数版与 <code>inclusive = true</code> 时视图包含它。</dd>
<dt><code>inclusive</code></dt>
<dd>为 <code>true</code> 时下界包含在返回视图中（元素大于或等于 <code>fromElement</code>）；为 <code>false</code> 时只包含严格大于它的元素。</dd>
</dl>

## 返回值

返回本集合中元素大于（`inclusive` 为 `true` 时大于或等于）`fromElement` 的视图。

- 双参数重载返回 `NavigableSet<E>`；单参数重载声明返回 `SortedSet<E>`，但任何 `NavigableSet` 的子集都必须实现 `NavigableSet` 接口，实现类（如 `TreeSet`）通常把它覆盖为返回 `NavigableSet<E>`。
- 视图由本集合支撑：视图中的修改会反映到本集合，本集合的修改也会反映到视图；
- 视图支持本集合支持的全部可选集合操作；试图插入范围之外的元素会抛 `IllegalArgumentException`。

## 异常

| 情况 | 抛出的异常 |
|---|---|
| `fromElement` 与本集合的比较器不兼容（集合没有比较器时，`fromElement` 没有实现 `Comparable`）。实现类可以但不要求在此处抛出，也可以在无法与集合中现有元素比较时抛出 | `ClassCastException` |
| `fromElement` 为 `null`，且该集合不允许 `null` 元素 | `NullPointerException` |
| 本集合本身已有范围限制，而 `fromElement` 落在该范围之外 | `IllegalArgumentException` |

单参数重载与 `SortedSet.tailSet` 的约定相同，等价于 `tailSet(fromElement, true)`。

## 示例

**包含下界的范围视图**

<!-- doctest java/util/NavigableSet/NavigableSetJob067.java#tailSet-basic -->
```java
NavigableSet<Integer> tailBase = setOf(10, 20, 30, 40);
SortedSet<Integer> tail = tailBase.tailSet(30);
System.out.println("tailSet(30) -> " + tail);
// => tailSet(30) -> [30, 40]
tail.add(50);
System.out.println("向视图加 50 后原集合 -> " + tailBase);
// => 向视图加 50 后原集合 -> [10, 20, 30, 40, 50]
tailBase.remove(40);
System.out.println("原集合删 40 后视图 -> " + tail);
// => 原集合删 40 后视图 -> [30, 50]
```
<!-- /doctest -->

**用 `inclusive` 控制是否包含下界**

<!-- doctest java/util/NavigableSet/NavigableSetJob067.java#tailSet-inclusive -->
```java
NavigableSet<Integer> tailIncBase = setOf(10, 20, 30, 40);
System.out.println("tailSet(30) -> " + tailIncBase.tailSet(30));
// => tailSet(30) -> [30, 40]
System.out.println("tailSet(30, false) -> " + tailIncBase.tailSet(30, false));
// => tailSet(30, false) -> [40]
System.out.println("tailSet(40, true) -> " + tailIncBase.tailSet(40, true));
// => tailSet(40, true) -> [40]
System.out.println("tailSet(50, true) -> " + tailIncBase.tailSet(50, true));
// => tailSet(50, true) -> []
```
<!-- /doctest -->

**越界写入与 `null` 参数**

<!-- doctest java/util/NavigableSet/NavigableSetJob067.java#tailSet-errors -->
```java
NavigableSet<Integer> tailErr = setOf(10, 20, 30);
try {
    tailErr.tailSet(20).add(10);
} catch (IllegalArgumentException e) {
    System.out.println("向 tailSet(20) 视图插入 10 -> " + e.getClass().getSimpleName() + ": " + e.getMessage());
// => 向 tailSet(20) 视图插入 10 -> IllegalArgumentException: key out of range
}
try {
    tailErr.tailSet(null);
} catch (NullPointerException e) {
    System.out.println("tailSet(null) -> " + e.getClass().getSimpleName());
// => tailSet(null) -> NullPointerException
}
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.NavigableSet#tailSet-T, java.util.NavigableSet#tailSet-T-boolean}}

## 参见

- {{Jref java.util.NavigableSet#headSet}} —— 小于（或等于）上界的那部分视图
- {{Jref java.util.NavigableSet#subSet}} —— 同时指定上下界的范围视图
- [`NavigableSet`](../index.md) —— 这个接口的全部成员
