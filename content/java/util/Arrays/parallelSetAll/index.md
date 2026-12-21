---
title: parallelSetAll()
compat: java.util.Arrays#parallelSetAll
---

# parallelSetAll()

```java
public static void parallelSetAll(int[] array, IntUnaryOperator generator)
public static void parallelSetAll(double[] array, IntToDoubleFunction generator)
public static void parallelSetAll(long[] array, IntToLongFunction generator)
public static <T> void parallelSetAll(T[] array, IntFunction<? extends T> generator)
```

## 描述

`Arrays` 的 **`parallelSetAll`** 是 {{Jref java.util.Arrays#setAll}} 的并行版本：同样的「下标 → 值」函数，多个线程分块同时填。数组小看不出差别，大数组（百万级）能快几倍。

共 4 个重载，与 `setAll` 一一对应。

如果 `generator` 函数抛出异常，`parallelSetAll` 会抛出未受检异常，数组处于不确定状态。

## 参数

<dl class="api-list">
<dt><code>array</code></dt>
<dd>要填充的数组，就地修改。数据被切成多块，由 <code>ForkJoinPool.commonPool()</code> 的线程各自填。</dd>
<dt><code>generator</code></dt>
<dd>接受下标并为该位置产生所需值的函数（下标 → 新值）。因为是多线程调用，<strong>必须是纯函数</strong>：只依赖下标、无副作用、线程安全。</dd>
</dl>

**并行不改结果，只改速度**——generator 只要满足上面的纯函数要求，`parallelSetAll` 和 `setAll` 产出的数组逐位相同。

什么时候用它、什么时候用 `setAll`：

| 情况 | 选择 |
|---|---|
| 数组几千个元素以内 | `setAll`。任务切分和线程调度的开销大于收益 |
| 数组很大，且 generator 每个元素的计算量不小（查表、算三角函数） | `parallelSetAll` |
| generator 有副作用（写日志、改共享变量） | 两个都别用，先改成纯函数 |
| 已经在并行流 / `commonPool` 里执行 | `setAll`，避免嵌套并行 |

返回值的坑位提醒：这一族方法（`parallelSetAll` / `setAll` / `parallelPrefix`）全都返回 `void`，所以不能写 `int[] a = Arrays.parallelSetAll(...)`——链不起来，结果在原数组里。

## 返回值

没有返回值。

## 异常

| 情况 | 抛出的异常 |
|---|---|
| `generator` 为 `null` | `NullPointerException` |
| `generator` 函数抛出异常 | 从 `parallelSetAll` 抛出未受检异常；数组处于不确定状态 |

## 示例

**并行的结果和串行一致**

<!-- doctest java/util/Arrays/Functional.java#parallel-set-all -->
```java
int[] parallel = new int[5];
Arrays.parallelSetAll(parallel, i -> i * i);
System.out.println("并行生成结果一样: " + Arrays.toString(parallel));
// => 并行生成结果一样: [0, 1, 4, 9, 16]
```
<!-- /doctest -->

`i -> i * i` 本身无状态，无论哪个线程算哪个下标，`array[i]` 的值都是 `i * i`，所以输出和 `setAll` 版完全相同。

## 版本兼容性

{{Compat java.util.Arrays#parallelSetAll-int-IntUnaryOperator, java.util.Arrays#parallelSetAll-long-IntToLongFunction, java.util.Arrays#parallelSetAll-T-IntFunction, java.util.Arrays#parallelSetAll-double-IntToDoubleFunction}}

## 参见

- {{Jref java.util.Arrays#setAll}} —— 串行版本，小数组用它
- {{Jref java.util.Arrays#parallelPrefix}} —— 不是每个位置独立填，而是要「累积」时用
- {{Jref java.util.Arrays#parallelSort}} —— 同一拨并行批量操作
