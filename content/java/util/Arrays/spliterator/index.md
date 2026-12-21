---
title: spliterator()
compat: java.util.Arrays#spliterator
---

# spliterator()

```java
public static Spliterator.OfInt spliterator(int[] array)
public static Spliterator.OfInt spliterator(int[] array, int startInclusive, int endExclusive)
public static <T> Spliterator<T> spliterator(T[] array)
public static <T> Spliterator<T> spliterator(T[] array, int startInclusive, int endExclusive)
```

## 描述

`Arrays` 的 **`spliterator`** 把数组包成可分割迭代器：返回覆盖整个指定数组（或指定数组的指定范围）的 `Spliterator`。既能像 `Iterator` 那样逐个拿元素，还能 `trySplit()` 把自己劈成两半给两个线程。它是并行遍历（`parallelStream` 等）的底层机制，日常手写的场合不多。

共 8 个重载：`int` / `long` / `double` / 对象数组 4 种 × 全数组版 + 区间版。

`spliterator` 与 `stream` 的关系：`stream` 返回的每个流底层就是一个 `spliterator`。并行流能切任务，靠的正是 `trySplit()`。所以这一页更常出现在面试题里，而不是业务代码里——但知道「流为什么能并行」对理解 `parallelSort` / `parallelSetAll` 那一族很有帮助。

对比 `Iterator`：`Iterator` 是「问一个拿一个」，`Spliterator` 是「先问还剩多少，再成批拿、甚至切一半出去」。`tryAdvance` 对应单个拿，`forEachRemaining` 批量处理，`trySplit` 独有。

## 参数

<dl class="api-list">
<dt><code>array</code></dt>
<dd>要遍历的数组，假定在使用期间不被修改。遍历期间不要修改（同 {{Jref java.util.Arrays#stream}} 的守则）。</dd>
<dt><code>startInclusive</code></dt>
<dd>要覆盖的第一个下标（含）。</dd>
<dt><code>endExclusive</code></dt>
<dd>要覆盖的最后一个下标之后紧邻的下标（不含）。范围是半开区间 <code>[startInclusive, endExclusive)</code>。</dd>
</dl>

类型参数 `<T>` 是数组的元素类型，只出现在对象数组的两个重载中。

## 返回值

返回一个 `Spliterator`：对象数组的全数组版和区间版（`spliterator(T[])`、`spliterator(T[], int, int)`）返回 `Spliterator<T>`；`int` / `long` / `double` 数组的全数组版和区间版分别返回 `Spliterator.OfInt` / `Spliterator.OfLong` / `Spliterator.OfDouble`。返回的 spliterator 报告以下四个特征，可以靠 `hasCharacteristics` 查到：

| 特征 | 含义 |
|---|---|
| `SIZED` | 知道自己的元素总数，`estimateSize()` 精确 |
| `SUBSIZED` | 切分后得到的子块也知道自己的精确大小 |
| `ORDERED` | 遇到元素有确定的次序（数组下标顺序） |
| `IMMUTABLE` | 元素源在结构上不可修改，遍历期间不能通过它增删或替换元素 |

## 异常

仅带范围的区间版重载在范围非法时抛出异常：

| 情况 | 抛出的异常 |
|---|---|
| `startInclusive` 为负、`endExclusive` 小于 `startInclusive`，或 `endExclusive` 大于数组长度 | `ArrayIndexOutOfBoundsException` |

## 示例

**特征查询与切分**

<!-- doctest java/util/Arrays/Functional.java#spliterator -->
```java
Spliterator.OfInt sp = Arrays.spliterator(arr);
System.out.println("有序: " + sp.hasCharacteristics(Spliterator.ORDERED));
// => 有序: true
System.out.println("有大小: " + sp.hasCharacteristics(Spliterator.SIZED));
// => 有大小: true
Spliterator.OfInt rest = sp.trySplit();
System.out.println("切一刀后，前半还有元素: " + (rest != null && rest.estimateSize() > 0));
// => 切一刀后，前半还有元素: true
```
<!-- /doctest -->

`trySplit()` 返回前半部分的新 `Spliterator`，自己继续负责后半部分。返回 `null` 表示已经小得切不动了——切分就是靠这个条件递归终止的。

## 版本兼容性

{{Compat java.util.Arrays#spliterator-T, java.util.Arrays#spliterator-int, java.util.Arrays#spliterator-long, java.util.Arrays#spliterator-double, java.util.Arrays#spliterator-T-int-int, java.util.Arrays#spliterator-int-int-int, java.util.Arrays#spliterator-long-int-int, java.util.Arrays#spliterator-double-int-int}}

## 参见

- {{Jref java.util.Arrays#stream}} —— 拿着 spliterator 做成的流，日常用它就够了
- {{Jref java.util.Arrays#parallelPrefix}} / {{Jref java.util.Arrays#parallelSetAll}} —— 同期加入的并行批量操作
