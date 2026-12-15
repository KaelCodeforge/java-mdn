---
title: sort()
compat: java.util.Arrays#sort
---

# sort()

`Arrays` 的 **`sort`** 把整个数组（或其中一个区间）**就地**排成升序。返回类型是 `void`——排序改的是你传进去的那个数组，不存在「返回一个新排好序的数组」。

```java
public static void sort(int[] array)
public static void sort(int[] array, int fromIndex, int toIndex)
public static void sort(T[] array, Comparator<? super T> comparator)
public static void sort(T[] array, int fromIndex, int toIndex, Comparator<? super T> comparator)
```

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

## 返回值

没有返回值，排的是传入的数组本身。想让原数组保持原样，先用 {{Jref java.util.Arrays#copyOf}} 复制一份再排。

排序顺序与稳定性：

| 数组类型 | 顺序 | 稳定性 |
|---|---|---|
| 基本类型（`int[]`、`double[]`…） | 数值升序；`char` 按码点；`boolean` 先 `false` 后 `true` | **不稳定**：相等元素之间不保证顺序 |
| `Object[]` / `T[]` | 自然顺序，或由 `comparator` 指定 | **稳定**：相等元素保持原来的相对顺序 |

「稳定」只在多关键字排序里才看得出价值：先按次要关键字排一遍，再按主要关键字排，稳定排序能保住次要关键字的次序。

以下情况都抛异常，不会静默返回：

| 情况 | 结果 |
|---|---|
| `fromIndex > toIndex` | `IllegalArgumentException` |
| `fromIndex < 0` 或 `toIndex > a.length` | `ArrayIndexOutOfBoundsException` |
| 对象元素互相不可比（没实现 `Comparable`，`comparator` 又没兜住） | `ClassCastException` |
| `comparator` 不守比较器的规矩（比如甲排在乙前、乙排在丙前，甲却不排在丙前） | `IllegalArgumentException`（可选行为） |

`fromIndex == toIndex` 是合法的空区间，什么都不做；`array` 为 `null` 时抛 `NullPointerException`。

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
