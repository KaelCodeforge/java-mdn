---
title: lower()
compat: java.util.TreeSet#lower
---

# lower()

```java
public E lower(E element)
```

## 描述

`TreeSet` 的 **`lower`** 返回集合中**严格小于**给定元素的最大元素；集合里没有这样的元素时返回 `null`。与 `floor` 的区别是它不接受相等：给定的值本身就在集合里时，`lower` 也不会返回它。它只查找，不修改集合。

## 参数

<dl class="api-list">
<dt><code>element</code></dt>
<dd>要匹配的值。</dd>
</dl>

## 返回值

集合中严格小于 `element` 的最大元素；不存在这样的元素时返回 `null`。空集合返回 `null`。返回的是集合中已有的元素对象，不移除它。

## 异常

| 情况 | 抛出的异常 |
|---|---|
| 指定元素无法与集合中现有的元素比较 | `ClassCastException` |
| 指定元素为 `null`，且集合使用自然顺序，或比较器不允许 `null` | `NullPointerException` |

## 示例

**严格小于的最近元素**

<!-- doctest java/util/TreeSet/TreeSetJob043.java#lower-basic -->
```java
TreeSet<Integer> lowerSet = new TreeSet<>();
lowerSet.add(10);
lowerSet.add(20);
lowerSet.add(30);
lowerSet.add(40);
System.out.println("lower(25) -> " + lowerSet.lower(25));
// => lower(25) -> 20
System.out.println("lower(20) 严格更小 -> " + lowerSet.lower(20));
// => lower(20) 严格更小 -> 10
System.out.println("lower(10) 无更小元素 -> " + lowerSet.lower(10));
// => lower(10) 无更小元素 -> null
System.out.println("lower(50) -> " + lowerSet.lower(50));
// => lower(50) -> 40
```
<!-- /doctest -->

**异常情况**

<!-- doctest java/util/TreeSet/TreeSetJob043.java#lower-errors -->
```java
TreeSet<Integer> lowerErr = new TreeSet<>();
lowerErr.add(1);
try {
    lowerErr.lower(null);
} catch (NullPointerException ex) {
    System.out.println("null 参数 -> " + ex.getClass().getSimpleName());
// => null 参数 -> NullPointerException
}
TreeSet<Object> lowerMixed = new TreeSet<>();
lowerMixed.add("a");
try {
    lowerMixed.lower(Integer.valueOf(1));
} catch (ClassCastException ex) {
    System.out.println("不可比较的类型 -> " + ex.getClass().getSimpleName());
// => 不可比较的类型 -> ClassCastException
}
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.TreeSet#lower}}

## 参见

- {{Jref java.util.TreeSet#floor}} —— 小于或等于给定元素的最大元素
- {{Jref java.util.TreeSet#higher}} —— 严格大于给定元素的最小元素
- {{Jref java.util.TreeSet#ceiling}} —— 大于或等于给定元素的最小元素
- [`TreeSet`](../index.md) —— 这个类型的全部成员
