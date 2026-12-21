---
title: higher()
compat: java.util.NavigableSet#higher
---

# higher()

```java
public abstract E higher(E element)
```

## 描述

`NavigableSet` 的 **`higher`** 返回集合中**严格大于**给定元素的**最小**元素；不存在这样的元素时返回 `null`。

即便集合里正好包含目标值，`higher` 也会跳过它继续往后找；需要包含目标本身时用 {{Jref java.util.NavigableSet#ceiling}}。

## 参数

<dl class="api-list">
<dt><code>element</code></dt>
<dd>要匹配的目标值。方法返回严格大于它的最小元素。</dd>
</dl>

## 返回值

返回集合中严格大于 `element` 的最小元素；没有这样的元素（包括集合为空）时返回 `null`。返回的是集合中已有元素的引用，不会修改集合。

## 异常

| 情况 | 抛出的异常 |
|---|---|
| 指定的元素无法与集合中当前的元素比较 | `ClassCastException` |
| 指定的元素为 `null`，且该集合不允许 `null` 元素 | `NullPointerException` |

## 示例

**查找严格大于目标的下一个元素**

<!-- doctest java/util/NavigableSet/NavigableSetJob067.java#higher-basic -->
```java
NavigableSet<Integer> higherSet = setOf(10, 20, 30, 40);
System.out.println("higher(20) -> " + higherSet.higher(20));
// => higher(20) -> 30
System.out.println("higher(25) -> " + higherSet.higher(25));
// => higher(25) -> 30
System.out.println("higher(40) -> " + higherSet.higher(40));
// => higher(40) -> null
System.out.println("higher(5) -> " + higherSet.higher(5));
// => higher(5) -> 10
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.NavigableSet#higher}}

## 参见

- {{Jref java.util.NavigableSet#ceiling}} —— 大于或等于目标的最小元素
- {{Jref java.util.NavigableSet#lower}} —— 严格小于目标的最大元素
- {{Jref java.util.NavigableSet#floor}} —— 小于或等于目标的最大元素
- [`NavigableSet`](../index.md) —— 这个接口的全部成员
