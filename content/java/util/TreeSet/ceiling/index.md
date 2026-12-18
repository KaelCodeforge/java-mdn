---
title: ceiling()
compat: java.util.TreeSet#ceiling
---

# ceiling()

```java
public E ceiling(E element)
```

## 描述

`TreeSet` 的 **`ceiling`** 返回集合中**大于或等于**给定元素的最小元素（「天花板」）；集合里没有这样的元素时返回 `null`。它只查找，不修改集合。

## 参数

<dl class="api-list">
<dt><code>element</code></dt>
<dd>要匹配的值。</dd>
</dl>

## 返回值

集合中大于或等于 `element` 的最小元素；不存在这样的元素时返回 `null`。若集合中存在与 `element` 比较结果为 0 的元素，就返回该元素本身。空集合返回 `null`。本方法返回的是集合中已有的元素对象，不会创建新对象，也不会把它从集合中移除。

## 异常

| 情况 | 抛出的异常 |
|---|---|
| 指定元素无法与集合中现有的元素比较 | `ClassCastException` |
| 指定元素为 `null`，且集合使用自然顺序，或比较器不允许 `null` | `NullPointerException` |

## 示例

**向上取最近元素**

<!-- doctest java/util/TreeSet/TreeSetJob043.java#ceiling-basic -->
```java
TreeSet<Integer> ceil = new TreeSet<>();
ceil.add(10);
ceil.add(20);
ceil.add(30);
ceil.add(40);
System.out.println("ceiling(25) -> " + ceil.ceiling(25));
// => ceiling(25) -> 30
System.out.println("ceiling(20) 精确命中 -> " + ceil.ceiling(20));
// => ceiling(20) 精确命中 -> 20
System.out.println("ceiling(5) -> " + ceil.ceiling(5));
// => ceiling(5) -> 10
System.out.println("ceiling(50) 无更大元素 -> " + ceil.ceiling(50));
// => ceiling(50) 无更大元素 -> null
System.out.println("空集合 ceiling(10) -> " + new TreeSet<Integer>().ceiling(10));
// => 空集合 ceiling(10) -> null
```
<!-- /doctest -->

**异常情况**

<!-- doctest java/util/TreeSet/TreeSetJob043.java#ceiling-errors -->
```java
TreeSet<Integer> ceilErr = new TreeSet<>();
ceilErr.add(1);
try {
    ceilErr.ceiling(null);
} catch (NullPointerException ex) {
    System.out.println("null 参数 -> " + ex.getClass().getSimpleName());
// => null 参数 -> NullPointerException
}
TreeSet<Object> ceilMixed = new TreeSet<>();
ceilMixed.add("a");
try {
    ceilMixed.ceiling(Integer.valueOf(1));
} catch (ClassCastException ex) {
    System.out.println("不可比较的类型 -> " + ex.getClass().getSimpleName());
// => 不可比较的类型 -> ClassCastException
}
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.TreeSet#ceiling}}

## 参见

- {{Jref java.util.TreeSet#floor}} —— 小于或等于给定元素的最大元素
- {{Jref java.util.TreeSet#higher}} —— 严格大于给定元素的最小元素
- {{Jref java.util.TreeSet#lower}} —— 严格小于给定元素的最大元素
- [`TreeSet`](../index.md) —— 这个类型的全部成员
