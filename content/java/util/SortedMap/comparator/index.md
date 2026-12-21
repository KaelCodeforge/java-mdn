---
title: comparator()
compat: java.util.SortedMap#comparator
---

# comparator()

```java
public abstract Comparator<? super K> comparator()
```

## 描述

`SortedMap` 的 **`comparator()`** 返回用于给本映射中的键排序的比较器；如果本映射使用键的自然顺序，则返回 `null`。

它反映的是映射创建时确定的排序方式，不是某个临时计算出来的比较器；使用 `TreeMap` 时，不传比较器的实例返回 `null`，传入比较器的实例返回创建时传入的那个对象。

## 返回值

返回对本映射中的键排序所用的 `Comparator<? super K>`；如果本映射使用键的 `Comparable` 自然顺序，则返回 `null`。

## 示例

**自然顺序：返回 null**

<!-- doctest java/util/SortedMap/SortedMapJob077.java#comparator-natural -->
```java
SortedMap<String, Integer> natural = new TreeMap<>();
System.out.println("自然顺序的 comparator() -> " + natural.comparator());
// => 自然顺序的 comparator() -> null
natural.put("b", 2);
natural.put("a", 1);
System.out.println("自然顺序遍历 -> " + natural.keySet());
// => 自然顺序遍历 -> [a, b]
```
<!-- /doctest -->

**自定义比较器：原样返回**

<!-- doctest java/util/SortedMap/SortedMapJob077.java#comparator-custom -->
```java
Comparator<String> desc = Comparator.reverseOrder();
SortedMap<String, Integer> byDesc = new TreeMap<>(desc);
byDesc.put("b", 2);
byDesc.put("a", 1);
byDesc.put("c", 3);
System.out.println("comparator() 就是创建时传入的那个 -> " + (byDesc.comparator() == desc));
// => comparator() 就是创建时传入的那个 -> true
System.out.println("逆序遍历 -> " + byDesc.keySet());
// => 逆序遍历 -> [c, b, a]
```
<!-- /doctest -->

返回的比较器决定了视图与迭代顺序：上面的逆序比较器让 `keySet()` 从大到小输出。

## 版本兼容性

{{Compat java.util.SortedMap#comparator}}

## 参见

- {{Jref java.util.SortedMap#subMap}} ：范围判断也使用同一个比较器
- {{Jref java.util.SortedMap#keySet}} ：迭代顺序由比较器决定
- [`SortedMap`](../index.md) ：这个类型的全部成员
