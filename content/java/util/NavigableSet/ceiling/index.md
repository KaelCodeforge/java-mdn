---
title: ceiling()
compat: java.util.NavigableSet#ceiling
---

# ceiling()

```java
public abstract E ceiling(E element)
```

## 描述

`NavigableSet` 的 **`ceiling`** 返回集合中**大于或等于**给定元素的**最小**元素，也就是「不小于它的最近一个」；不存在这样的元素时返回 `null`。

它与 {{Jref java.util.NavigableSet#higher}} 只在边界上不同：`ceiling(x)` 在集合里正好有 `x` 时返回 `x` 本身，`higher(x)` 则要求严格大于。

## 参数

<dl class="api-list">
<dt><code>element</code></dt>
<dd>要匹配的目标值。方法返回集合中大于或等于它的最小元素，而不是把 <code>element</code> 加进集合。</dd>
</dl>

## 返回值

返回集合中大于或等于 `element` 的最小元素；没有这样的元素（包括集合为空）时返回 `null`。返回的是集合中已有元素的引用，不会修改集合。

## 异常

| 情况 | 抛出的异常 |
|---|---|
| 指定的元素无法与集合中当前的元素比较 | `ClassCastException` |
| 指定的元素为 `null`，且该集合不允许 `null` 元素 | `NullPointerException` |

## 示例

**查找不小于目标的最近元素**

<!-- doctest java/util/NavigableSet/NavigableSetJob067.java#ceiling-basic -->
```java
NavigableSet<Integer> ceilingSet = setOf(10, 20, 30, 40);
System.out.println("ceiling(25) -> " + ceilingSet.ceiling(25));
// => ceiling(25) -> 30
System.out.println("ceiling(20) -> " + ceilingSet.ceiling(20));
// => ceiling(20) -> 20
System.out.println("ceiling(50) -> " + ceilingSet.ceiling(50));
// => ceiling(50) -> null
NavigableSet<Integer> ceilingEmpty = new TreeSet<>();
System.out.println("空集 ceiling(1) -> " + ceilingEmpty.ceiling(1));
// => 空集 ceiling(1) -> null
try {
    ceilingSet.ceiling(null);
} catch (NullPointerException e) {
    System.out.println("ceiling(null) -> " + e.getClass().getSimpleName());
// => ceiling(null) -> NullPointerException
}
NavigableSet<Object> ceilingMixed = new TreeSet<>();
ceilingMixed.add(10);
try {
    ceilingMixed.ceiling("a");
} catch (ClassCastException e) {
    System.out.println("与不可比较类型比较 -> " + e.getClass().getSimpleName());
// => 与不可比较类型比较 -> ClassCastException
}
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.NavigableSet#ceiling}}

## 参见

- {{Jref java.util.NavigableSet#higher}} —— 严格大于目标的最小元素
- {{Jref java.util.NavigableSet#floor}} —— 小于或等于目标的最大元素
- {{Jref java.util.NavigableSet#lower}} —— 严格小于目标的最大元素
- [`NavigableSet`](../index.md) —— 这个接口的全部成员
