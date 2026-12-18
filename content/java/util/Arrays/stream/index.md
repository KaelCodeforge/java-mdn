---
title: stream()
compat: java.util.Arrays#stream
---

# stream()

```java
public static IntStream stream(int[] array)
public static IntStream stream(int[] array, int startInclusive, int endExclusive)
public static <T> Stream<T> stream(T[] array)
public static <T> Stream<T> stream(T[] array, int startInclusive, int endExclusive)
```

## 描述

`Arrays` 的 **`stream`** 把数组（或其中一段）变成流：`int[]` / `long[]` / `double[]` 直接得到专门的 `IntStream` / `LongStream` / `DoubleStream`，对象数组得到 `Stream<T>`。它是数组接进 Stream API 的正门。

共 8 个重载：`int` / `long` / `double` / 对象数组 4 种类型 × 全数组版 + 区间版。其余基本类型（`byte` / `short` / `char` / `float` / `boolean`）没有专属流类型，没有对应的 `stream` 重载——`short[]` 想进流得先自己转 `int`。

基本类型流是这个方法最大的价值：`Arrays.asList(nums)` 对 `int[]` 只会得到 1 个元素的 `List<int[]>`（见 {{Jref java.util.Arrays#asList}}），而 `Arrays.stream(nums)` 把每个 `int` 都放进流，还有 `sum()` / `average()` / `max()` 这些专为数值准备的终端操作。

使用守则：**流操作期间别动数组**。返回的流没有拷贝数据，`filter`、`collect` 都是按需回数组里读；中途改数组（甚至在另一个线程里改）会出现元素重复或跳漏。需要边算边改的，先 `copyOf`。

## 参数

<dl class="api-list">
<dt><code>array</code></dt>
<dd>数据来源。流是<strong>顺序</strong>的（非并行），遍历按数组下标从低到高。</dd>
<dt><code>startInclusive</code> / <code>endExclusive</code></dt>
<dd>流的范围，半开区间 <code>[startInclusive, endExclusive)</code>，区间外的元素不进入流。越界或 <code>startInclusive &gt; endExclusive</code> 时抛 <code>ArrayIndexOutOfBoundsException</code>。</dd>
</dl>

## 返回值

| 数组类型 | 返回 |
|---|---|
| `int[]` | `IntStream`，元素保持 `int`，没有装箱 |
| `long[]` | `LongStream` |
| `double[]` | `DoubleStream` |
| `T[]` | `Stream<T>`，元素类型保持 |

## 示例

**数值数组：求和、拼接**

<!-- doctest java/util/Arrays/Functional.java#stream-array -->
```java
int[] arr = {1, 2, 3, 4};
System.out.println("求和: " + Arrays.stream(arr).sum());
// => 求和: 10
System.out.println("转字符串: " + Arrays.stream(arr).mapToObj(String::valueOf)
        .collect(Collectors.joining("-")));
// => 转字符串: 1-2-3-4
```
<!-- /doctest -->

`sum()` 是 `IntStream` 专属的终端操作，对象流的 `Stream` 上没有它。第二行演示「数值 → 字符串」的走法：`mapToObj` 把 `int` 装箱映射成 `String`，再 `collect(Collectors.joining())` 拼接。

**只取一段**

<!-- doctest java/util/Arrays/Functional.java#stream-range -->
```java
System.out.println("[1, 3): " + Arrays.stream(arr, 1, 3).mapToObj(String::valueOf)
        .collect(Collectors.joining(",")));
// => [1, 3): 2,3
```
<!-- /doctest -->

`[1, 3)` 进流的是下标 1、2 两个元素。

## 版本兼容性

{{Compat java.util.Arrays#stream-T, java.util.Arrays#stream-int, java.util.Arrays#stream-long, java.util.Arrays#stream-double, java.util.Arrays#stream-T-int-int, java.util.Arrays#stream-int-int-int, java.util.Arrays#stream-long-int-int, java.util.Arrays#stream-double-int-int}}

## 参见

- {{Jref java.util.Arrays#spliterator}} —— 需要手动控制遍历/切分时用
- {{Jref java.util.Arrays#asList}} —— 对象数组接进集合世界的那扇门
- {{Jref java.util.Arrays#setAll}} —— 反方向：按下标批量写入数组
