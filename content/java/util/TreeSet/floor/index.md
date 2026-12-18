---
title: floor()
compat: java.util.TreeSet#floor
---

# floor()

```java
public E floor(E element)
```

## 描述

`TreeSet` 的 **`floor`** 返回集合中**小于或等于**给定元素的最大元素（「地板」）；集合里没有这样的元素时返回 `null`。它只查找，不修改集合。

## 参数

<dl class="api-list">
<dt><code>element</code></dt>
<dd>要匹配的值。</dd>
</dl>

## 返回值

集合中小于或等于 `element` 的最大元素；不存在这样的元素时返回 `null`。若集合中存在与 `element` 比较结果为 0 的元素，就返回该元素本身。空集合返回 `null`。返回的是集合中已有的元素对象，不移除它。

## 异常

| 情况 | 抛出的异常 |
|---|---|
| 指定元素无法与集合中现有的元素比较 | `ClassCastException` |
| 指定元素为 `null`，且集合使用自然顺序，或比较器不允许 `null` | `NullPointerException` |

## 示例

**向下取最近元素**

<!-- doctest java/util/TreeSet/TreeSetJob043.java#floor-basic -->
```java
TreeSet<Integer> floorSet = new TreeSet<>();
floorSet.add(10);
floorSet.add(20);
floorSet.add(30);
floorSet.add(40);
System.out.println("floor(25) -> " + floorSet.floor(25));
// => floor(25) -> 20
System.out.println("floor(20) 精确命中 -> " + floorSet.floor(20));
// => floor(20) 精确命中 -> 20
System.out.println("floor(5) 无更小元素 -> " + floorSet.floor(5));
// => floor(5) 无更小元素 -> null
System.out.println("floor(50) -> " + floorSet.floor(50));
// => floor(50) -> 40
```
<!-- /doctest -->

**异常情况**

<!-- doctest java/util/TreeSet/TreeSetJob043.java#floor-errors -->
```java
TreeSet<Integer> floorErr = new TreeSet<>();
floorErr.add(1);
try {
    floorErr.floor(null);
} catch (NullPointerException ex) {
    System.out.println("null 参数 -> " + ex.getClass().getSimpleName());
// => null 参数 -> NullPointerException
}
TreeSet<Object> floorMixed = new TreeSet<>();
floorMixed.add("a");
try {
    floorMixed.floor(Integer.valueOf(1));
} catch (ClassCastException ex) {
    System.out.println("不可比较的类型 -> " + ex.getClass().getSimpleName());
// => 不可比较的类型 -> ClassCastException
}
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.TreeSet#floor}}

## 参见

- {{Jref java.util.TreeSet#ceiling}} —— 大于或等于给定元素的最小元素
- {{Jref java.util.TreeSet#lower}} —— 严格小于给定元素的最大元素
- {{Jref java.util.TreeSet#higher}} —— 严格大于给定元素的最小元素
- [`TreeSet`](../index.md) —— 这个类型的全部成员
