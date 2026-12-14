---
title: parallelSort()
compat: java.util.Arrays#parallelSort
---

# parallelSort()

`Arrays` 的 **`parallelSort`** 是 {{Jref java.util.Arrays#sort}} 的并行版本：把数组切成若干子数组，各自排好再归并，任务交给 `ForkJoinPool.commonPool()` 执行。签名、参数、排序结果都和 `sort` 一样，区别只在**用几个核**。

```java
public static void parallelSort(int[] a)
public static void parallelSort(int[] a, int fromIndex, int toIndex)
public static void parallelSort(T[] a, Comparator<? super T> cmp)
public static void parallelSort(T[] a, int fromIndex, int toIndex, Comparator<? super T> cmp)
```

共 18 个重载，和 `sort` 一一对应：7 个基本类型 + `Object[]` 的全数组版与区间版，加泛型 `Comparator` 版的 2 个。

## 参数

<dl class="api-list">
<dt><code>a</code></dt>
<dd>要排序的数组，就地修改。</dd>
<dt><code>fromIndex</code> / <code>toIndex</code></dt>
<dd>排序范围，半开区间 <code>[fromIndex, toIndex)</code>。</dd>
<dt><code>cmp</code></dt>
<dd>比较器；传 <code>null</code> 表示按自然顺序。参数名在源码里是 <code>cmp</code>，等价于 <code>sort</code> 的 <code>c</code>。</dd>
</dl>

## 返回值

没有返回值，排的是传入的数组本身。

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
