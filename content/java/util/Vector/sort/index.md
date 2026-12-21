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

列表中的所有元素在指定比较器下必须两两可比较：对任意两个元素 `e1`、`e2`，`comparator.compare(e1, e2)` 都不应抛 `ClassCastException`。传入 `null` 比较器表示按元素的自然顺序排序，此时所有元素必须实现 `Comparable` 接口并使用元素的自然顺序。此列表必须是可修改的，但不必可扩容（need not be resizable）。`Vector` 对实际存放元素的那段数组区间执行排序，排序后大小不变。

默认实现说明（`@implSpec`）：默认实现先取得包含此列表所有元素的数组，对该数组排序，然后遍历此列表，用数组中对应位置的内容重置每个元素。（这避免了试图原地排序链表时出现的 n<sup>2</sup> log(n) 性能。）

实现说明（`@implNote`）：本实现是一种稳定、自适应、迭代的归并排序，基于 Tim Peters 为 Python 实现的 TimSort。输入数组部分有序时所需比较次数远少于 n lg(n)；随机有序时提供传统归并排序的性能；接近有序时大约需要 n 次比较。临时存储需求从接近有序输入的小常数到随机有序输入的 n/2 个对象引用不等。该实现对输入数组的升序和降序同样利用，也能利用同一数组不同部分的升序和降序，适合合并两个或多个已排序数组：只需拼接后对结果数组排序。该实现使用了 Peter McIlroy 的「Optimistic Sorting and Information Theoretic Complexity」（Proceedings of the Fourth Annual ACM-SIAM Symposium on Discrete Algorithms, pp 467-474, January 1993）中的技术。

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
| 列表的列表迭代器不支持 `set` 操作 | `UnsupportedOperationException` |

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
