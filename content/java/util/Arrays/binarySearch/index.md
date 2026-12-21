---
title: binarySearch()
compat: java.util.Arrays#binarySearch
---

# binarySearch()

```java
public static int binarySearch(int[] array, int key)
public static int binarySearch(int[] array, int fromIndex, int toIndex, int key)
public static int binarySearch(T[] array, T key, Comparator<? super T> comparator)
public static int binarySearch(T[] array, int fromIndex, int toIndex, T key, Comparator<? super T> comparator)
```

## 描述

`Arrays` 的 **`binarySearch`** 在**已排序**的数组上做二分查找：找到就返回下标，找不到就返回一个**负数**，用它可以同时算出「应该插在哪儿」。

调用前数组必须按其元素的顺序排成升序：自然顺序版要像先调用对应的 `sort` 方法（如 `sort(Object[])`）那样排好序，`Comparator` 版要按指定比较器排好序；如果数组没有排序，结果是未定义的。如果数组（或区间）包含彼此不可比较的元素（例如字符串和整数），就无法按其元素的自然顺序排序，结果同样是未定义的。

共 18 个重载：7 个基本类型 + `Object[]` 的「全数组版 / 区间版」，泛型 `Comparator` 版 2 个，都是 18 个签名里的一员。

为什么不用 `-1` 表示找不到？因为 `-1` 会和「找到了，下标是 -1」混淆——下标本来非负，用 `-1` 就浪费了负数区间的信息。

几个必须注意的边界：

- **数组里有多个相同值时，返回哪一个不确定**。要拿第一个或最后一个，得自己往两边走。
- **对无序数组调用不会报错，只会给出错误答案**。`binarySearch` 不做排序检查，这是它快的代价。
- **基本类型与 `Object[]` 的比较规则不同**：`double[]` / `float[]` 里所有 `NaN` 视为相等且比任何数都大，`0.0` 与 `-0.0` 视为相等；`Object[]` 走 `compareTo`。
- **`Comparator` 版允许查找 `null`**（交给比较器判断），自然顺序版遇到 `null` 元素会在比较时抛 `NullPointerException`。
- 区间版：`fromIndex > toIndex` 抛 `IllegalArgumentException`，越界抛 `ArrayIndexOutOfBoundsException`。

## 参数

<dl class="api-list">
<dt><code>array</code></dt>
<dd>要查找的数组。<strong>必须已经按升序排好</strong>，否则返回值没有意义。</dd>
<dt><code>key</code></dt>
<dd>要找的值。</dd>
<dt><code>fromIndex</code> / <code>toIndex</code></dt>
<dd>查找范围，半开区间 <code>[fromIndex, toIndex)</code>，区间外的元素不参与比较。</dd>
<dt><code>comparator</code></dt>
<dd>比较器，必须和排序时用的是同一个顺序；传 <code>null</code> 表示自然顺序。</dd>
</dl>

## 返回值

找到时返回该元素的下标（`int`，非负）；找不到时返回 `-(插入点) - 1`。这里的**插入点**是"第一个大于 `key` 的元素的下标"，如果所有元素都小于 `key`，插入点就是 `a.length`。对区间重载而言，插入点是区间内第一个大于 `key` 的元素的下标；如果区间内所有元素都小于 `key`，插入点就是 `toIndex`。返回值满足：

> 返回值 `>= 0` 当且仅当找到了。

换算方式：

| 返回值 | 含义 | 恢复插入点 |
|---|---|---|
| `>= 0` | 找到，`a[返回值] == key` | —— |
| `-1` | 没找到，插入点是 0（比所有元素都小） | `-(-1) - 1 = 0` |
| `-n` | 没找到，插入点是 `n - 1` | `-(-n) - 1 = n - 1` |

## 异常

| 情况 | 抛出的异常 |
|---|---|
| 查找键与数组中的元素不可比较（自然顺序版）；或数组包含用指定比较器彼此不可比较的元素，或查找键用该比较器不能与数组元素比较（`Comparator` 版） | `ClassCastException` |
| 区间重载中 `fromIndex > toIndex` | `IllegalArgumentException` |
| 区间重载中 `fromIndex < 0` 或 `toIndex > a.length` | `ArrayIndexOutOfBoundsException` |

## 示例

**找到与找不到**

<!-- doctest java/util/Arrays/Sort.java#binary-search -->
```java
int[] sorted = {1, 3, 5, 7, 9};
System.out.println("找 5 -> " + Arrays.binarySearch(sorted, 5));
// => 找 5 -> 2
System.out.println("找 4 -> " + Arrays.binarySearch(sorted, 4) + "（负数 = -(插入点) - 1）");
// => 找 4 -> -3（负数 = -(插入点) - 1）
System.out.println("找 0 -> " + Arrays.binarySearch(sorted, 0));
// => 找 0 -> -1
System.out.println("找 99 -> " + Arrays.binarySearch(sorted, 99));
// => 找 99 -> -6
```
<!-- /doctest -->

`4` 不在 `{1, 3, 5, 7, 9}` 里，插入点是 2（`5` 的位置），所以返回 `-2 - 1 = -3`。

**只在区间里找**

<!-- doctest java/util/Arrays/Sort.java#binary-search-range -->
```java
int[] range = {1, 3, 5, 7, 9};
System.out.println("只在 [1, 3) 里找 5 -> " + Arrays.binarySearch(range, 1, 3, 5));
// => 只在 [1, 3) 里找 5 -> 2
System.out.println("只在 [1, 3) 里找 7 -> " + Arrays.binarySearch(range, 1, 3, 7));
// => 只在 [1, 3) 里找 7 -> -4
```
<!-- /doctest -->

注意下标是**整个数组**的绝对下标，不是相对 `fromIndex` 的偏移。

**无序数组上结果不可信**

<!-- doctest java/util/Arrays/Sort.java#unsorted-result -->
```java
int[] notSorted = {3, 1, 4, 1, 5};
System.out.println("对无序数组查找 4 -> " + Arrays.binarySearch(notSorted, 4) + "（结果不可信）");
// => 对无序数组查找 4 -> 2（结果不可信）
```
<!-- /doctest -->

这个返回值不是「找不到」的正确编码，只是二分走到某一步的产物。用 `binarySearch` 前一定要先 `sort`。

## 版本兼容性

{{Compat java.util.Arrays#binarySearch-int-int, java.util.Arrays#binarySearch-byte-byte, java.util.Arrays#binarySearch-char-char, java.util.Arrays#binarySearch-long-long, java.util.Arrays#binarySearch-float-float, java.util.Arrays#binarySearch-short-short, java.util.Arrays#binarySearch-Object-Object, java.util.Arrays#binarySearch-double-double, java.util.Arrays#binarySearch-int-int-int-int, java.util.Arrays#binarySearch-byte-int-int-byte, java.util.Arrays#binarySearch-char-int-int-char, java.util.Arrays#binarySearch-long-int-int-long, java.util.Arrays#binarySearch-float-int-int-float, java.util.Arrays#binarySearch-short-int-int-short, java.util.Arrays#binarySearch-Object-int-int-Object, java.util.Arrays#binarySearch-double-int-int-double, java.util.Arrays#binarySearch-T-T-Comparator, java.util.Arrays#binarySearch-T-int-int-T-Comparator}}

## 参见

- {{Jref java.util.Arrays#sort}} —— 查找之前先排序
- {{Jref java.util.Arrays#equals}} —— 判断「是否包含某值」而不需要下标时，逐个比较也行
- {{Jref java.util.Arrays#asList}} —— 转成 `List` 后可以用 `contains` / `indexOf`，但那是线性扫描
