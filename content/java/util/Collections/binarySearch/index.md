---
title: binarySearch()
compat: java.util.Collections#binarySearch
---

# binarySearch()

```java
public static int binarySearch(java.util.List<? extends java.lang.Comparable<? super T>> list, T key)
public static int binarySearch(java.util.List<? extends T> list, T key, java.util.Comparator<? super T> comparator)
```

## 描述

`Collections.binarySearch` 用**二分查找**在已按升序排好序的列表中查找指定对象，返回命中下标或「未找到时的插入点」编码。调用前列表必须已按自然顺序（或传入的比较器顺序）排好，否则结果未定义；列表里若有多个相等的元素，不保证返回哪一个的下标。

时间复杂度：对支持随机访问的列表（实现 `RandomAccess`，按位置取值接近常数时间）是 `O(log n)`；对不实现 `RandomAccess` 的大列表，会改用迭代器做二分，需要 `O(n)` 次链接遍历和 `O(log n)` 次元素比较。

## 参数

<dl class="api-list">
<dt><code>list</code></dt>
<dd>要在其中查找的已排序列表，不能为 <code>null</code>。</dd>
<dt><code>key</code></dt>
<dd>要查找的键。</dd>
<dt><code>comparator</code></dt>
<dd>列表排序所用的比较器；传 <code>null</code> 表示按元素的自然顺序比较。</dd>
</dl>

## 返回值

返回 `int`：找到 `key` 时返回它的下标（大于等于 0）。没找到时返回 `-(插入点) - 1`，插入点是 `key` 按该顺序插入列表的位置（第一个大于 `key` 的元素下标；若所有元素都小于 `key` 则为 `list.size()`）。因此「返回值 >= 0」当且仅当 `key` 在列表中。

## 异常

| 情况 | 抛出 |
|---|---|
| 列表中的元素用指定比较器（或自然顺序）彼此不可比较，或查找键与列表元素不可比较（例如字符串和整数混在一起） | `ClassCastException` |

## 示例

**自然顺序查找**

<!-- doctest java/util/Collections/CollectionsMembers011.java#binarySearch-basic -->
```java
List<Integer> nums = Arrays.asList(10, 20, 30, 40);
System.out.println("查 30 -> " + Collections.binarySearch(nums, 30));
// => 查 30 -> 2
System.out.println("查 25（不存在） -> " + Collections.binarySearch(nums, 25));
// => 查 25（不存在） -> -3
System.out.println("查 5（比都小） -> " + Collections.binarySearch(nums, 5));
// => 查 5（比都小） -> -1
System.out.println("查 50（比都大） -> " + Collections.binarySearch(nums, 50));
// => 查 50（比都大） -> -5
```
<!-- /doctest -->

命中返回非负下标；未命中的负值可以按 `-(返回值) - 1` 还原成插入点：`-3` 对应下标 `2`，`-1` 对应插入位置 `0`，`-5` 对应插入位置 `4`（即末尾）。

**指定比较器**

<!-- doctest java/util/Collections/CollectionsMembers011.java#binarySearch-comparator -->
```java
List<Integer> sortedNums = Arrays.asList(10, 20, 30, 40);
List<Integer> desc = Arrays.asList(40, 30, 20, 10);
System.out.println("降序列表查 30 -> " + Collections.binarySearch(desc, 30, Collections.reverseOrder()));
// => 降序列表查 30 -> 1
System.out.println("降序列表查 35 -> " + Collections.binarySearch(desc, 35, Collections.reverseOrder()));
// => 降序列表查 35 -> -2
System.out.println("comparator 传 null 按自然顺序 -> " + Collections.binarySearch(sortedNums, 20, null));
// => comparator 传 null 按自然顺序 -> 1
```
<!-- /doctest -->

降序列表要配 `Comparator.reverseOrder()` 使用；`comparator` 传 `null` 等价于自然顺序。

**类型不可比较**

<!-- doctest java/util/Collections/CollectionsMembers011.java#binarySearch-classcast -->
```java
try {
    Collections.binarySearch((List) Arrays.asList(1, "two"), "two");
} catch (ClassCastException e) {
    System.out.println("元素互不可比 -> " + e.getClass().getSimpleName());
// => 元素互不可比 -> ClassCastException
}

// ---------- checkedCollection ----------
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.Collections#binarySearch-Comparable-T, java.util.Collections#binarySearch-List-T-Comparator}}

## 参见

- {{Jref java.util.Collections#sort}}
- {{Jref java.util.Collections#copy}}
- [`Collections`](../index.md)
