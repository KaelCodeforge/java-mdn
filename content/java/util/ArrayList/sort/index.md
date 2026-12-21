---
title: sort()
compat: java.util.ArrayList#sort
---

# sort()

```java
public void sort(java.util.Comparator<? super E> comparator)
```

## 描述

`ArrayList` 的 **`sort`** 用给定比较器**就地**排序，返回 `void`——排的是这个列表本身。

等价于 `Collections.sort(list, comparator)`，但现在推荐写 `list.sort(comparator)`：一眼看出动的是哪个列表。传 `null` 表示按元素的自然顺序（元素得实现 `Comparable`），和 `Collections.sort(list)` 一个效果。

列表中的所有元素必须能用指定的比较器*相互比较*：对于列表中的任意元素 `e1` 和 `e2`，`c.compare(e1, e2)` 都不能抛出 `ClassCastException`。如果比较器为 `null`，则列表中的所有元素都必须实现 `Comparable` 接口，并使用元素的自然顺序。这个列表必须是可修改的，但不需要是可调整大小的（resizable）。

**实现说明（`@implSpec`）**：默认实现获取一个包含此列表中所有元素的数组，对数组排序，然后遍历此列表并用数组中对应位置的元素重设每个元素。（这样可以避免就地排序链表时出现的 n<sup>2</sup> log(n) 性能。）

**实现注解（`@implNote`）**：该实现是稳定的、自适应的、迭代式归并排序（mergesort）：当输入数组部分有序时，所需的比较次数远少于 n lg(n)；当输入数组随机排列时，性能与传统归并排序相当；如果输入数组接近有序，只需要大约 n 次比较。临时存储需求从接近有序输入数组的小常数，到随机排列输入数组的 n/2 个对象引用不等。

该实现同样能利用输入数组的升序和降序，也能利用同一输入数组中不同部分的升序和降序。它非常适合合并两个或多个已排序的数组：只需将它们拼接起来并排序结果数组即可。该实现改编自 Tim Peters 为 Python 写的列表排序（TimSort），并采用了 Peter McIlroy 在《Optimistic Sorting and Information Theoretic Complexity》（第四届 ACM-SIAM 离散算法研讨会论文集，1993 年 1 月，第 467–474 页）中的技术。

## 参数

<dl class="api-list">
<dt><code>comparator</code></dt>
<dd>比较器，返回负数表示「第一个排前面」。传 <code>null</code> 就用元素的自然顺序。比较器得讲规矩：自己和自己比要给 0，元素甲排在乙前、乙排在丙前时，甲也必须排在丙前。不满足时排序结果不可预测，甚至抛 <code>IllegalArgumentException</code>。</dd>
</dl>

排序是**稳定**的（底层是归并排序的变体）：两元素比较相等时保持原来的相对顺序。

## 返回值

没有返回值。

## 异常

| 情况 | 抛出的异常 |
|---|---|
| 列表包含无法用指定比较器相互比较的元素 | `ClassCastException` |
| 列表的 list-iterator 不支持 `set` 操作 | `UnsupportedOperationException` |
| 发现比较器违反 `Comparator` 契约 | `IllegalArgumentException`（可选） |
| 排序过程中列表被外部改动 | `ConcurrentModificationException` |

## 示例

**按长度排、按自然顺序排**

<!-- doctest java/util/ArrayList/Iterate.java#sort -->
```java
ArrayList<String> names = new ArrayList<String>(Arrays.asList("ccc", "a", "bb"));
names.sort(Comparator.comparingInt(String::length));
System.out.println("按长度排: " + names);
// => 按长度排: [a, bb, ccc]
ArrayList<Integer> natural = new ArrayList<Integer>(Arrays.asList(3, 1, 2));
natural.sort(null);
System.out.println("传 null = 自然顺序: " + natural);
// => 传 null = 自然顺序: [1, 2, 3]
```
<!-- /doctest -->

`Comparator.comparingInt(String::length)` 读作"按 `length()` 的结果比"；`sort(null)` 用 `String` 自己的自然顺序。

**常用比较器写法**

```java
list.sort(Comparator.comparing(Employee::getName));                    // 按字段
list.sort(Comparator.comparing(Employee::getName).reversed());         // 倒序
list.sort(Comparator.comparing(Employee::getAge)
                     .thenComparing(Employee::getName));               // 多关键字
```

## 版本兼容性

{{Compat java.util.ArrayList#sort}}

## 参见

- {{Jref java.util.Arrays#sort}} —— 数组版的排序
- {{Jref java.util.ArrayList#clone}} —— 想在副本上排序时先复制
- {{Jref java.util.ArrayList#replaceAll}} —— 不改变顺序，只换内容
