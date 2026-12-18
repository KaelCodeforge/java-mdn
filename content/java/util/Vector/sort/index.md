---
title: sort()
compat: java.util.Vector#sort
---

# sort()

```java
public void sort(java.util.Comparator<? super E> comparator)
```

## 描述

按照指定比较器诱导的顺序对向量中的元素排序。

列表中的所有元素在指定比较器下必须两两可比较：对任意两个元素 `e1`、`e2`，`comparator.compare(e1, e2)` 都不应抛 `ClassCastException`。传入 `null` 比较器表示按元素的自然顺序排序，此时元素必须实现 `Comparable`。`Vector` 对实际存放元素的那段数组区间执行排序，排序后大小不变。

## 参数

<dl class="api-list">
<dt><code>comparator</code></dt>
<dd>用于比较元素的比较器；传 <code>null</code> 表示使用元素的自然顺序。</dd>
</dl>

## 返回值

没有返回值。

## 异常

| 情况 | 抛出的异常 |
|---|---|
| 向量中存在在指定比较器下不能两两比较的元素 | `ClassCastException` |
| 比较器被发现违反 `Comparator` 约定（可选行为） | `IllegalArgumentException` |
| 排序过程中向量被并发结构修改 | `ConcurrentModificationException` |

## 示例

<!-- doctest java/util/Vector/VectorOps.java#sort-natural -->
```java
Vector<String> v23 = new Vector<>(Arrays.asList("banana", "apple", "cherry"));
v23.sort(null);
System.out.println("自然排序: " + v23);
// => 自然排序: [apple, banana, cherry]
```
<!-- /doctest -->

<!-- doctest java/util/Vector/VectorOps.java#sort-comparator -->
```java
Vector<String> v24 = new Vector<>(Arrays.asList("bb", "a", "ccc", "dd"));
v24.sort((x, y) -> Integer.compare(x.length(), y.length()));
System.out.println("按长度排序: " + v24);
// => 按长度排序: [a, bb, dd, ccc]
List<String> comparatorCheck = new ArrayList<>(v24);
comparatorCheck.sort((x, y) -> Integer.compare(x.length(), y.length()));
System.out.println("与 List.sort 结果一致: " + comparatorCheck);
// => 与 List.sort 结果一致: [a, bb, dd, ccc]
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.Vector#sort}}

## 参见

- {{Jref java.util.Collections#sort}} —— 直接对列表排序的静态方法
- {{Jref java.util.Vector#replaceAll}} —— 逐个替换元素
- [`Vector`](../index.md) —— 这个类型的全部成员
