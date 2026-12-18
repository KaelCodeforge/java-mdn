---
title: floor()
compat: java.util.NavigableSet#floor
---

# floor()

```java
public abstract E floor(E element)
```

## 描述

`NavigableSet` 的 **`floor`** 返回集合中**小于或等于**给定元素的**最大**元素，也就是「不大于它的最近一个」；不存在这样的元素时返回 `null`。

它与 {{Jref java.util.NavigableSet#lower}} 只在边界上不同：`floor(x)` 在集合里正好有 `x` 时返回 `x` 本身，`lower(x)` 则要求严格小于。

## 参数

<dl class="api-list">
<dt><code>element</code></dt>
<dd>要匹配的目标值。方法返回集合中小于或等于它的最大元素。</dd>
</dl>

## 返回值

返回集合中小于或等于 `element` 的最大元素；没有这样的元素（包括集合为空）时返回 `null`。返回的是集合中已有元素的引用，不会修改集合。

## 异常

| 情况 | 抛出的异常 |
|---|---|
| 指定的元素无法与集合中当前的元素比较 | `ClassCastException` |
| 指定的元素为 `null`，且该集合不允许 `null` 元素 | `NullPointerException` |

## 示例

**查找不大于目标的最近元素**

<!-- doctest java/util/NavigableSet/NavigableSetJob067.java#floor-basic -->
```java
NavigableSet<Integer> floorSet = setOf(10, 20, 30, 40);
System.out.println("floor(25) -> " + floorSet.floor(25));
// => floor(25) -> 20
System.out.println("floor(20) -> " + floorSet.floor(20));
// => floor(20) -> 20
System.out.println("floor(5) -> " + floorSet.floor(5));
// => floor(5) -> null
System.out.println("空集 floor(1) -> " + new TreeSet<Integer>().floor(1));
// => 空集 floor(1) -> null
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.NavigableSet#floor}}

## 参见

- {{Jref java.util.NavigableSet#lower}} —— 严格小于目标的最大元素
- {{Jref java.util.NavigableSet#ceiling}} —— 大于或等于目标的最小元素
- {{Jref java.util.NavigableSet#higher}} —— 严格大于目标的最小元素
- [`NavigableSet`](../index.md) —— 这个接口的全部成员
