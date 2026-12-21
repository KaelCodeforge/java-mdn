---
title: sort()
compat: java.util.Arrays#sort
---

# sort()

```java
public static void sort(int[] array)
public static void sort(int[] array, int fromIndex, int toIndex)
public static void sort(T[] array, Comparator<? super T> comparator)
public static void sort(T[] array, int fromIndex, int toIndex, Comparator<? super T> comparator)
```

## 描述

`Arrays` 的 **`sort`** 把整个数组（或其中一个区间）**就地**排成升序。返回类型是 `void`——排序改的是你传进去的那个数组，不存在「返回一个新排好序的数组」。

上面 4 个是形状代表。实际有 18 个重载：7 个基本类型（`int` / `long` / `short` / `char` / `byte` / `float` / `double`）和 `Object[]` 各有一个全数组版 + 一个区间版，再加泛型版的 2 个。

## 参数

<dl class="api-list">
<dt><code>array</code></dt>
<dd>要排序的数组，排序后就地修改，原内容不保留。</dd>
<dt><code>fromIndex</code> / <code>toIndex</code></dt>
<dd>排序范围，半开区间 <code>[fromIndex, toIndex)</code>：含 <code>fromIndex</code>，不含 <code>toIndex</code>。区间外的元素一动不动。</dd>
<dt><code>comparator</code></dt>
<dd>比较器，决定「谁在前」。传 <code>null</code> 表示按元素的自然顺序（元素必须实现 <code>Comparable</code>）。</dd>
</dl>

如果想让原数组保持原样，先用 {{Jref java.util.Arrays#copyOf}} 复制一份再排。

排序顺序与稳定性：

| 数组类型 | 顺序 | 稳定性 |
|---|---|---|
| 基本类型（`int[]`、`double[]`…） | 数值升序；`char` 按码点 | **不稳定**：相等元素之间不保证顺序 |
| `Object[]` / `T[]` | 自然顺序，或由 `comparator` 指定 | **稳定**：相等元素保持原来的相对顺序 |

「稳定」只在多关键字排序里才看得出价值：先按次要关键字排一遍，再按主要关键字排，稳定排序能保住次要关键字的次序。

### 官方行为说明

- **对象数组自然顺序版**：按元素的自然顺序（`Comparable`）把指定对象数组排成升序。数组中的所有元素都必须实现 `Comparable` 接口，并且所有元素必须**互相可比较**（即对数组中任意元素 `e1`、`e2`，`e1.compareTo(e2)` 都不能抛出 `ClassCastException`）。该排序保证是**稳定的**：相等元素不会因排序而重新排列。
- **带比较器的对象数组版**：按指定比较器诱导的顺序排序。数组中的所有元素必须在该比较器下**互相可比较**（即 `c.compare(e1, e2)` 不能抛出 `ClassCastException`）。`comparator` 为 `null` 时表示应使用元素的自然顺序。该排序保证是**稳定的**。
- **区间版**：待排序范围从下标 `fromIndex`（含）到 `toIndex`（不含）；若 `fromIndex == toIndex`，待排序范围为空。对象数组区间版要求该范围内的所有元素满足与全数组版相同的条件。
- **基本类型版**：把指定数组（或从 `fromIndex` 含到 `toIndex` 不含的区间）按数值升序排序。

### 浮点排序的总顺序

`<` 关系不能为所有 `float`、`double` 值提供全序：`-0.0d == 0.0d` 为 `true`，而 `Double.NaN` 与任何值（包括它自己）比较都不小于、大于或等于。`sort(double[])` 使用 `Double.compareTo` 方法施加的全序：`-0.0d` 被视为小于 `0.0d`，`Double.NaN` 被视为大于任何其他值，且所有 `Double.NaN` 视为相等。`float` 版同理使用 `Float.compareTo`：`-0.0f` 被视为小于 `0.0f`，`Float.NaN` 被视为大于任何其他值，且所有 `Float.NaN` 视为相等。

### 实现说明

- 基本类型排序算法是 Vladimir Yaroslavskiy、Jon Bentley 与 Joshua Bloch 的**双轴快速排序（Dual-Pivot Quicksort）**。该算法在许多会让其他快速排序退化为二次性能的数据集上仍提供 O(n log n) 的性能，并且通常比传统的（单轴）快速排序实现更快。
- 对象数组排序（自然顺序版、比较器版及其区间版）的实现是一种稳定、自适应、迭代的归并排序：输入数组部分有序时，所需比较次数远少于 n lg(n)；输入随机有序时提供传统归并排序的性能；输入接近有序时大约需要 n 次比较。临时存储需求从接近有序输入的小常数到随机有序输入的 n/2 个对象引用不等。该实现对输入数组的升序和降序同样利用，也能利用同一数组不同部分的升序和降序；它很适合合并两个或多个已排序数组：只需拼接后对结果数组排序。该实现改编自 Tim Peters 为 Python 实现的列表排序（TimSort），并使用了 Peter McIlroy 的「Optimistic Sorting and Information Theoretic Complexity」（Proceedings of the Fourth Annual ACM-SIAM Symposium on Discrete Algorithms, pp 467-474, January 1993）中的技术。

以下情况都抛异常，不会静默返回：

| 情况 | 结果 |
|---|---|
| `fromIndex > toIndex` | `IllegalArgumentException` |
| `fromIndex < 0` 或 `toIndex > a.length` | `ArrayIndexOutOfBoundsException` |
| 对象元素互相不可比（没实现 `Comparable`，`comparator` 又没兜住） | `ClassCastException` |
| `comparator` 不守比较器的规矩（比如甲排在乙前、乙排在丙前，甲却不排在丙前） | `IllegalArgumentException`（可选行为） |

`fromIndex == toIndex` 是合法的空区间，什么都不做；`array` 为 `null` 时抛 `NullPointerException`。

## 返回值

没有返回值。

## 示例

**基本类型与字符串数组**

<!-- doctest java/util/Arrays/Sort.java#sort-basic -->
```java
int[] nums = {5, 2, 8, 1};
Arrays.sort(nums);
System.out.println("int[] 排序后: " + Arrays.toString(nums));
// => int[] 排序后: [1, 2, 5, 8]
String[] words = {"pear", "apple", "fig"};
Arrays.sort(words);
System.out.println("String[] 排序后: " + Arrays.toString(words));
// => String[] 排序后: [apple, fig, pear]
```
<!-- /doctest -->

`String` 实现了 `Comparable`，自然顺序是按字符的 Unicode 码点逐位比较，所以大写字母排在小写字母前面。

**只排一个区间**

<!-- doctest java/util/Arrays/Sort.java#sort-range -->
```java
int[] part = {9, 5, 3, 7, 1};
Arrays.sort(part, 1, 4);
System.out.println("只排 [1, 4): " + Arrays.toString(part));
// => 只排 [1, 4): [9, 3, 5, 7, 1]
```
<!-- /doctest -->

`[1, 4)` 是下标 1、2、3 这三个元素；下标 0 的 `9` 和下标 4 的 `1` 不参与排序，位置不变。

**用比较器指定顺序**

<!-- doctest java/util/Arrays/Sort.java#sort-comparator -->
```java
String[] byLen = {"ccc", "a", "bb"};
Arrays.sort(byLen, Comparator.comparingInt(String::length));
System.out.println("按长度: " + Arrays.toString(byLen));
// => 按长度: [a, bb, ccc]
```
<!-- /doctest -->

`Comparator.comparingInt(String::length)` 读作"按 `length()` 的结果比"。要反序就在后面接 `.reversed()`。

**对象数组是稳定排序**

<!-- doctest java/util/Arrays/Sort.java#sort-stable -->
```java
String[] words2 = {"bb", "a", "cc", "d"};
Arrays.sort(words2, Comparator.comparingInt(String::length));
System.out.println("等长保持原顺序（稳定）: " + Arrays.toString(words2));
// => 等长保持原顺序（稳定）: [a, d, bb, cc]
```
<!-- /doctest -->

`bb` 和 `cc` 长度都是 2，排序后 `bb` 仍排在 `cc` 前面——这不是巧合，是 `Object[]` 版 `sort` 的稳定性保证。

## 版本兼容性

{{Compat java.util.Arrays#sort-int, java.util.Arrays#sort-byte, java.util.Arrays#sort-char, java.util.Arrays#sort-long, java.util.Arrays#sort-float, java.util.Arrays#sort-short, java.util.Arrays#sort-Object, java.util.Arrays#sort-double, java.util.Arrays#sort-int-int-int, java.util.Arrays#sort-byte-int-int, java.util.Arrays#sort-char-int-int, java.util.Arrays#sort-long-int-int, java.util.Arrays#sort-float-int-int, java.util.Arrays#sort-short-int-int, java.util.Arrays#sort-Object-int-int, java.util.Arrays#sort-double-int-int, java.util.Arrays#sort-T-Comparator, java.util.Arrays#sort-T-int-int-Comparator}}

## 参见

- {{Jref java.util.Arrays#parallelSort}} —— 同样的排序，元素多时用多核
- {{Jref java.util.Arrays#binarySearch}} —— 排好序才好二分查找
- {{Jref java.util.Arrays#copyOf}} —— 想在副本上排序时先复制
- {{Jref java.util.Arrays#sort}} 的 `Comparator` 参数来自 `java.util.Comparator`，`comparing*` / `reversed` / `thenComparing` 都在那里
