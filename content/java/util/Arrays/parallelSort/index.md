---
title: parallelSort()
compat: java.util.Arrays#parallelSort
---

# parallelSort()

```java
public static void parallelSort(int[] array)
public static void parallelSort(int[] array, int fromIndex, int toIndex)
public static void parallelSort(T[] array, Comparator<? super T> comparator)
public static void parallelSort(T[] array, int fromIndex, int toIndex, Comparator<? super T> comparator)
```

## 描述

`Arrays` 的 **`parallelSort`** 是 {{Jref java.util.Arrays#sort}} 的并行版本：把数组切成若干子数组，各自排好再归并，任务交给 `ForkJoinPool.commonPool()` 执行。签名、参数、排序结果都和 `sort` 一样，区别只在**用几个核**。

共 18 个重载，和 `sort` 一一对应：7 个基本类型 + `Object[]` 的全数组版与区间版，加泛型 `Comparator` 版的 2 个。各重载把指定数组按升序排列（对象数组按自然顺序或指定比较器）；区间重载的排序范围从下标 `fromIndex`（包含）延伸到 `toIndex`（不包含），若 `fromIndex == toIndex` 则待排序范围为空。

### 对象数组与比较器

- 按自然顺序排序（`T[]` 重载）：数组中的所有元素都必须实现 `Comparable` 接口，并且所有元素必须**相互可比较**（即对数组中任意元素 `e1` 和 `e2`，`e1.compareTo(e2)` 不得抛出 `ClassCastException`）。
- 按比较器排序（带 `Comparator` 的重载）：数组中的所有元素必须能用指定比较器**相互比较**（即对数组中任意元素 `e1` 和 `e2`，`c.compare(e1, e2)` 不得抛出 `ClassCastException`）。比较器为 `null` 表示应使用元素的自然顺序。
- 对象数组的排序保证是**稳定**的：相等元素不会因排序而重新排序。

### 浮点数组的全序

对于 `double[]` 和 `float[]`，`<` 关系不能为所有浮点值提供全序：`-0.0d == 0.0d` 为 `true`，而 `Double.NaN` 与任何值（包括自身）比较时既不小于、也不大于、也不等于。本方法使用 `Double.compareTo` 施加的全序：`-0.0d` 被视为小于 `0.0d`，`Double.NaN` 被视为大于任何其他值，并且所有 `Double.NaN` 值彼此相等。`float` 同理，使用 `Float.compareTo` 施加的全序：`-0.0f` 被视为小于 `0.0f`，`Float.NaN` 被视为大于任何其他值，并且所有 `Float.NaN` 值彼此相等。

### 实现说明

排序算法是并行排序-归并（parallel sort-merge）：把数组拆分为若干子数组，先分别排序再合并。当子数组长度达到最小粒度时，该子数组使用对应的 `Arrays.sort` 方法排序；如果指定数组（区间重载中为指定范围）的长度小于最小粒度，则直接使用对应的 `Arrays.sort` 方法排序。算法所需的工作空间不大于原数组（区间重载中不大于原数组待排序范围）的大小。并行任务由 `ForkJoinPool.commonPool()` 执行。

## 参数

<dl class="api-list">
<dt><code>T</code></dt>
<dd>要排序的对象的类型（类型参数）。</dd>
<dt><code>array</code></dt>
<dd>要排序的数组，就地修改。</dd>
<dt><code>fromIndex</code></dt>
<dd>要排序的第一个元素的下标（包含）。</dd>
<dt><code>toIndex</code></dt>
<dd>要排序的最后一个元素的下标（不包含）。</dd>
<dt><code>comparator</code></dt>
<dd>确定数组顺序的比较器；传 <code>null</code> 表示应使用元素的自然顺序。</dd>
</dl>

怎么选 `sort` 和 `parallelSort`：

| 情况 | 用哪个 |
|---|---|
| 元素少（几百个以内） | `sort`。并行拆分和归并的开销比排序本身还大 |
| 元素多（几万以上）、机器多核 | `parallelSort`，可能快几倍 |
| 数组长度小于并行门槛 | 内部直接退化成 `sort`，不用你判断 |
| 线程池已被占满（在 `commonPool` 里再并行） | `sort`，避免和其他并行任务抢线程 |

行为上和 `sort` 的差异只有两条：

- **对象数组同样稳定**：`parallelSort(T[], Comparator)` 保证相等元素不换位，这一点和 `sort(Object[])` 一致。
- **基本类型仍不稳定**：`int[]` 之类的数值排序不承诺相等元素的相对顺序（值相同本来也看不出来）。

异常口径与 `sort` 相同：`fromIndex > toIndex` 抛 `IllegalArgumentException`，越界抛 `ArrayIndexOutOfBoundsException`，元素互相不可比抛 `ClassCastException`。

## 异常

| 情况 | 抛出的异常 |
|---|---|
| 数组（或排序范围）中含有不能相互比较的元素（例如字符串和整数） | `ClassCastException` |
| 带比较器的重载中，元素不能用指定比较器相互比较 | `ClassCastException` |
| `fromIndex > toIndex` | `IllegalArgumentException` |
| （可选）元素的自然顺序被发现有违 `Comparable` 契约，或比较器被发现有违 `Comparator` 契约 | `IllegalArgumentException` |
| `fromIndex < 0` 或 `toIndex > array.length` | `ArrayIndexOutOfBoundsException` |

## 返回值

没有返回值。

## 示例

**1000 个元素并行排序**

<!-- doctest java/util/Arrays/Sort.java#parallel-sort -->
```java
int[] big = new int[1000];
for (int i = 0; i < big.length; i++) {
    big[i] = (i * 37) % 1000;
}
Arrays.parallelSort(big);
System.out.println("首尾: " + big[0] + " … " + big[big.length - 1]);
// => 首尾: 0 … 999
```
<!-- /doctest -->

这个规模其实还在串行更划算的区间，示例只是验证结果与 `sort` 一致；真实收益要到几十万级元素才明显。

## 版本兼容性

{{Compat java.util.Arrays#parallelSort-T, java.util.Arrays#parallelSort-int, java.util.Arrays#parallelSort-byte, java.util.Arrays#parallelSort-char, java.util.Arrays#parallelSort-long, java.util.Arrays#parallelSort-float, java.util.Arrays#parallelSort-short, java.util.Arrays#parallelSort-double, java.util.Arrays#parallelSort-T-int-int, java.util.Arrays#parallelSort-int-int-int, java.util.Arrays#parallelSort-byte-int-int, java.util.Arrays#parallelSort-char-int-int, java.util.Arrays#parallelSort-long-int-int, java.util.Arrays#parallelSort-float-int-int, java.util.Arrays#parallelSort-short-int-int, java.util.Arrays#parallelSort-double-int-int, java.util.Arrays#parallelSort-T-Comparator, java.util.Arrays#parallelSort-T-int-int-Comparator}}

## 参见

- {{Jref java.util.Arrays#sort}} —— 串行版本，小数组用它
- {{Jref java.util.Arrays#binarySearch}} —— 排好序之后才能二分
- {{Jref java.util.Arrays#parallelPrefix}} / {{Jref java.util.Arrays#parallelSetAll}} —— 另外两个并行批量操作
