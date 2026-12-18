---
title: comparator()
compat: java.util.SortedSet#comparator
---

# comparator()

```java
public abstract Comparator<? super E> comparator()
```

## 描述

返回用于给本集合元素排序的 `Comparator`；如果集合按元素的自然顺序排序，则返回 `null`。

接口只规定返回"用来排序的比较器"，不规定每次调用都返回同一个对象；但标准实现 `TreeSet` 会把它保存的那个引用原样返回，传入 `String.CASE_INSENSITIVE_ORDER` 时 `set.comparator() == String.CASE_INSENSITIVE_ORDER` 为 `true`，没有传入时则为 `null`。

## 返回值

返回排序所用的 `Comparator<? super E>`；自然顺序（元素实现 `Comparable`）时返回 `null`，所以调用方要用 `comparator() == null` 判断是否走了自然顺序。

## 示例

<!-- doctest java/util/SortedSet/SortedSetJob081.java#comparator-basic -->
```java
SortedSet<String> natural = new TreeSet<>(Arrays.asList("b", "a", "c"));
System.out.println("自然顺序 comparator() -> " + natural.comparator());
// => 自然顺序 comparator() -> null
SortedSet<String> ci = new TreeSet<>(String.CASE_INSENSITIVE_ORDER);
ci.addAll(Arrays.asList("Banana", "apple", "Cherry"));
System.out.println("忽略大小写 -> " + ci);
// => 忽略大小写 -> [apple, Banana, Cherry]
System.out.println("comparator() 就是传入的比较器 -> " + (ci.comparator() == String.CASE_INSENSITIVE_ORDER));
// => comparator() 就是传入的比较器 -> true
SortedSet<String> reversed = new TreeSet<>(Collections.reverseOrder());
reversed.addAll(Arrays.asList("b", "a", "c"));
System.out.println("逆序 -> " + reversed);
// => 逆序 -> [c, b, a]
System.out.println("逆序 first() -> " + reversed.first() + "，last() -> " + reversed.last());
// => 逆序 first() -> c，last() -> a
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.SortedSet#comparator}}

## 参见

- {{Jref java.util.SortedSet#spliterator}} —— 拆分的比较器与集合的比较器保持一致
- {{Jref java.util.SortedSet#first}} —— 首元素的位置由比较器决定
- [`SortedSet`](../index.md) —— 这个接口的全部成员
