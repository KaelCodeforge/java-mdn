---
title: parallelPrefix()
compat: java.util.Arrays#parallelPrefix
---

# parallelPrefix()

```java
public static void parallelPrefix(int[] array, IntBinaryOperator operation)
public static void parallelPrefix(int[] array, int fromIndex, int toIndex, IntBinaryOperator operation)
public static void parallelPrefix(T[] array, BinaryOperator<T> operation)
public static void parallelPrefix(T[] array, int fromIndex, int toIndex, BinaryOperator<T> operation)
```

## 描述

`Arrays` 的 **`parallelPrefix`** 对数组做**原地前缀累积**：填完后每个位置是「从头到这里的累积值」。求前缀和是最典型的用法——`{1, 2, 3, 4}` 变成 `{1, 3, 6, 10}`。

官方说明：使用提供的函数并行地原地累积给定数组的每个元素。例如数组初始为 `[2, 1, 0, 3]`，运算是加法，那么返回时数组变为 `[2, 3, 3, 6]`。对于大数组，并行前缀计算通常比顺序循环更高效。

共 8 个重载：`int` / `long` / `double` / 对象数组 4 种 × 全数组版 + 区间版。区间版对数组的给定子区间执行与全数组版相同的操作。

对于 `double` 数组：由于浮点运算不一定严格满足结合律，返回的结果可能与按顺序执行该运算得到的结果不完全相同。

## 参数

<dl class="api-list">
<dt><code>&lt;T&gt;</code></dt>
<dd>数组中对象的类型（对象数组重载）。</dd>
<dt><code>array</code></dt>
<dd>要累积的数组，<strong>就地修改</strong>：调完它就是累积结果，原数据不保留。</dd>
<dt><code>operation</code></dt>
<dd>二元结合运算，<code>(left, right) -&gt; …</code>。必须是<strong>无副作用、可结合</strong>的（如 +、×、min、字符串拼接），并行正确性全靠结合律。</dd>
<dt><code>fromIndex</code> / <code>toIndex</code></dt>
<dd>累积范围，半开区间 <code>[fromIndex, toIndex)</code>：<code>fromIndex</code> 是第一个元素的下标（含），<code>toIndex</code> 是最后一个元素之后的下标（不含）。区间内做前缀累积，区间外不动。</dd>
</dl>

调用后 `array[i]` 的语义是「`array[0] operation array[1] operation … operation array[i]`」（区间版则是从 `fromIndex` 起算）。

| 调用前的 array | operation | 调用后的 array |
|---|---|---|
| `{1, 2, 3, 4}` | `+` | `{1, 3, 6, 10}` |
| `{1, 2, 3, 4}` | `*` | `{1, 2, 6, 24}` |
| `{1, 2, 3, 4, 5}`，区间 `[1, 4)` | `*` | `{1, 1, 2, 6, 5}` |

为什么要并行？前缀和看起来是纯串行的：`a[1] += a[0]`，`a[2] += a[1]`……但存在分块算法：先把每块内部各算一遍，再把「块间累积」一次性加到右侧块上。两个步骤各自可并行，所以 `parallelPrefix` 对大数组的收益是真实的——前提是 `operation` 满足结合律，否则分块算法算出的结果就是错的。

**`operation` 的求值方向**：Javadoc 保证 `left` 是「更靠前的累积」，`right` 是「更靠后的元素」。所以 `(left, right) -> left - right` 的减法虽然有严格的结果定义，但减法不满足结合律，并行下结果不可信——不要用。

对象数组版注意：运算会改变元素吗？`BinaryOperator<String>` 做 `(a, b) -> a + b` 生成新 `String`，安全；但拿可变对象做原地修改型运算，多线程下就是在裸奔。

## 返回值

没有返回值。

## 异常

| 情况 | 抛出的异常 |
|---|---|
| `array` 或 `operation` 为 `null` | `NullPointerException` |
| 区间版中 `fromIndex > toIndex` | `IllegalArgumentException` |
| 区间版中 `fromIndex < 0` 或 `toIndex > array.length` | `ArrayIndexOutOfBoundsException` |

## 示例

**前缀和**

<!-- doctest java/util/Arrays/Functional.java#parallel-prefix -->
```java
int[] prefix = {1, 2, 3, 4};
Arrays.parallelPrefix(prefix, (left, right) -> left + right);
System.out.println("前缀和: " + Arrays.toString(prefix));
// => 前缀和: [1, 3, 6, 10]
```
<!-- /doctest -->

调用后 `prefix` 数组本身已经变成累积结果，所以直接打印它。

**只在区间里累积**

<!-- doctest java/util/Arrays/Functional.java#parallel-prefix-range -->
```java
int[] part = {1, 2, 3, 4, 5};
Arrays.parallelPrefix(part, 1, 4, (left, right) -> left * right);
System.out.println("只算 [1, 4): " + Arrays.toString(part));
// => 只算 [1, 4): [1, 2, 6, 24, 5]
```
<!-- /doctest -->

`[1, 4)` 是下标 1、2、3：下标 0 保持 1，下标 4 保持 5（不参与），区间内从下标 1 的原值 2 起算：`2、2*3=6、6*4=24`。

## 版本兼容性

{{Compat java.util.Arrays#parallelPrefix-T-BinaryOperator, java.util.Arrays#parallelPrefix-int-IntBinaryOperator, java.util.Arrays#parallelPrefix-long-LongBinaryOperator, java.util.Arrays#parallelPrefix-double-DoubleBinaryOperator, java.util.Arrays#parallelPrefix-T-int-int-BinaryOperator, java.util.Arrays#parallelPrefix-int-int-int-IntBinaryOperator, java.util.Arrays#parallelPrefix-long-int-int-LongBinaryOperator, java.util.Arrays#parallelPrefix-double-int-int-DoubleBinaryOperator}}

## 参见

- {{Jref java.util.Arrays#parallelSetAll}} —— 每个位置独立生成，不回头引用前面的结果
- {{Jref java.util.Arrays#setAll}} —— 串行版生成
- {{Jref java.util.Arrays#parallelSort}} —— 同期的并行批量操作
