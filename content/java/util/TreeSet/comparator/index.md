---
title: comparator()
compat: java.util.TreeSet#comparator
---

# comparator()

```java
public Comparator<? super E> comparator()
```

## 描述

`TreeSet` 的 **`comparator`** 返回给集合元素排序所用的比较器；如果集合使用元素的自然顺序，则返回 `null`。

## 返回值

返回构造集合时传入的比较器；集合使用自然顺序（`Comparable`）时返回 `null`。同一集合的多次调用返回同一个比较器引用。即使两个集合的元素顺序相同，只要一个用的是自然顺序、另一个传入的是等价的比较器，前者返回 `null`，后者返回该比较器。

## 示例

**查看集合使用的比较器**

<!-- doctest java/util/TreeSet/TreeSetJob043.java#comparator-basic -->
```java
TreeSet<Integer> naturalSet = new TreeSet<>();
System.out.println("自然顺序 comparator() -> " + naturalSet.comparator());
// => 自然顺序 comparator() -> null
Comparator<Integer> reverse = Collections.reverseOrder();
TreeSet<Integer> customSet = new TreeSet<>(reverse);
customSet.add(1);
customSet.add(3);
customSet.add(2);
System.out.println("自定义比较器 -> " + customSet);
// => 自定义比较器 -> [3, 2, 1]
System.out.println("返回构造时传入的比较器 -> " + (customSet.comparator() == reverse));
// => 返回构造时传入的比较器 -> true
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.TreeSet#comparator}}

## 参见

- [TreeSet(...)](../constructors/) —— 通过构造器指定比较器
- {{Jref java.util.TreeSet#descendingSet}} —— 逆序视图的比较器等于 `Collections.reverseOrder(comparator())`
- [`TreeSet`](../index.md) —— 这个类型的全部成员
