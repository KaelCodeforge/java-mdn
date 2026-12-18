---
title: lower()
compat: java.util.NavigableSet#lower
---

# lower()

```java
public abstract E lower(E element)
```

## 描述

`NavigableSet` 的 **`lower`** 返回集合中**严格小于**给定元素的**最大**元素；不存在这样的元素时返回 `null`。

即便集合里正好包含目标值，`lower` 也会跳过它继续往前找；需要包含目标本身时用 {{Jref java.util.NavigableSet#floor}}。

## 参数

<dl class="api-list">
<dt><code>element</code></dt>
<dd>要匹配的目标值。方法返回严格小于它的最大元素。</dd>
</dl>

## 返回值

返回集合中严格小于 `element` 的最大元素；没有这样的元素（包括集合为空）时返回 `null`。返回的是集合中已有元素的引用，不会修改集合。

## 异常

| 情况 | 抛出的异常 |
|---|---|
| 指定的元素无法与集合中当前的元素比较 | `ClassCastException` |
| 指定的元素为 `null`，且该集合不允许 `null` 元素 | `NullPointerException` |

## 示例

**查找严格小于目标的前一个元素**

<!-- doctest java/util/NavigableSet/NavigableSetJob067.java#lower-basic -->
```java
NavigableSet<Integer> lowerSet = setOf(10, 20, 30, 40);
System.out.println("lower(20) -> " + lowerSet.lower(20));
// => lower(20) -> 10
System.out.println("lower(25) -> " + lowerSet.lower(25));
// => lower(25) -> 20
System.out.println("lower(10) -> " + lowerSet.lower(10));
// => lower(10) -> null
System.out.println("lower(50) -> " + lowerSet.lower(50));
// => lower(50) -> 40
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.NavigableSet#lower}}

## 参见

- {{Jref java.util.NavigableSet#floor}} —— 小于或等于目标的最大元素
- {{Jref java.util.NavigableSet#ceiling}} —— 大于或等于目标的最小元素
- {{Jref java.util.NavigableSet#higher}} —— 严格大于目标的最小元素
- [`NavigableSet`](../index.md) —— 这个接口的全部成员
