---
title: higher()
compat: java.util.TreeSet#higher
---

# higher()

```java
public E higher(E element)
```

## 描述

`TreeSet` 的 **`higher`** 返回集合中**严格大于**给定元素的最小元素；集合里没有这样的元素时返回 `null`。与 `ceiling` 的区别是它不接受相等：给定的值本身就在集合里时，`higher` 也不会返回它。它只查找，不修改集合。

## 参数

<dl class="api-list">
<dt><code>element</code></dt>
<dd>要匹配的值。</dd>
</dl>

## 返回值

集合中严格大于 `element` 的最小元素；不存在这样的元素时返回 `null`。空集合返回 `null`。返回的是集合中已有的元素对象，不移除它。

## 异常

| 情况 | 抛出的异常 |
|---|---|
| 指定元素无法与集合中现有的元素比较 | `ClassCastException` |
| 指定元素为 `null`，且集合使用自然顺序，或比较器不允许 `null` | `NullPointerException` |

## 示例

**严格大于的最近元素**

<!-- doctest java/util/TreeSet/TreeSetJob043.java#higher-basic -->
```java
TreeSet<Integer> higherSet = new TreeSet<>();
higherSet.add(10);
higherSet.add(20);
higherSet.add(30);
higherSet.add(40);
System.out.println("higher(25) -> " + higherSet.higher(25));
// => higher(25) -> 30
System.out.println("higher(20) 严格更大 -> " + higherSet.higher(20));
// => higher(20) 严格更大 -> 30
System.out.println("higher(5) -> " + higherSet.higher(5));
// => higher(5) -> 10
System.out.println("higher(40) 无更大元素 -> " + higherSet.higher(40));
// => higher(40) 无更大元素 -> null
```
<!-- /doctest -->

**异常情况**

<!-- doctest java/util/TreeSet/TreeSetJob043.java#higher-errors -->
```java
TreeSet<Integer> higherErr = new TreeSet<>();
higherErr.add(1);
try {
    higherErr.higher(null);
} catch (NullPointerException ex) {
    System.out.println("null 参数 -> " + ex.getClass().getSimpleName());
// => null 参数 -> NullPointerException
}
TreeSet<Object> higherMixed = new TreeSet<>();
higherMixed.add("a");
try {
    higherMixed.higher(Integer.valueOf(1));
} catch (ClassCastException ex) {
    System.out.println("不可比较的类型 -> " + ex.getClass().getSimpleName());
// => 不可比较的类型 -> ClassCastException
}
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.TreeSet#higher}}

## 参见

- {{Jref java.util.TreeSet#ceiling}} —— 大于或等于给定元素的最小元素
- {{Jref java.util.TreeSet#lower}} —— 严格小于给定元素的最大元素
- {{Jref java.util.TreeSet#floor}} —— 小于或等于给定元素的最大元素
- [`TreeSet`](../index.md) —— 这个类型的全部成员
