---
title: copyOfRange()
compat: java.util.Arrays#copyOfRange
---

# copyOfRange()

```java
public static int[] copyOfRange(int[] original, int from, int to)
public static <T> T[] copyOfRange(T[] original, int from, int to)
public static <T, U> T[] copyOfRange(U[] original, int from, int to, Class<? extends T[]> newType)
```

## 描述

`Arrays` 的 **`copyOfRange`** 复制数组中的一段 `[from, to)` 到新数组。它是唯一允许 `to` **超过原数组长度**的批量方法——超出的部分补默认值，所以既能截取，也能顺手扩容。

共 10 个重载：8 个基本类型各一个，加 `Object[]` 版和带目标类型的泛型版。

按官方约定：范围的起始下标 `from` 必须落在 `0` 到 `original.length` 之间（含两端）；`original[from]` 处的值会放进副本的第一个元素（除非 `from == original.length` 或 `from == to`），原数组中后续元素依次放进副本的后续位置。范围结束下标 `to` 必须大于或等于 `from`，并且可以大于 `original.length`；此时副本中所有下标大于或等于 `original.length - from` 的元素都填入默认值。返回数组的长度为 `to - from`。对象数组版的结果数组与原数组**完全是同一个类**；带 `newType` 的重载则返回 `newType` 指定的类。

参数和类型错误各抛不同异常，别混：

| 情况 | 异常 |
|---|---|
| `from < 0` 或 `from > original.length` | `ArrayIndexOutOfBoundsException` |
| `from > to` | `IllegalArgumentException` |
| `original == null` | `NullPointerException` |

注意 `to < 0` 不会单独报数组越界，它会先撞上 `from > to`（因为 `from >= 0`），抛 `IllegalArgumentException`。

## 参数

<dl class="api-list">
<dt><code>original</code></dt>
<dd>要从中复制一段范围的数组，为 <code>null</code> 时抛 <code>NullPointerException</code>。</dd>
<dt><code>from</code></dt>
<dd>要复制范围的起始下标，<strong>包含</strong>。必须满足 <code>0 &lt;= from &lt;= original.length</code>，可以等于长度（此时复制出来的全是默认值）。</dd>
<dt><code>to</code></dt>
<dd>要复制范围的结束下标，<strong>不包含</strong>。必须大于或等于 <code>from</code>，可以大于 <code>original.length</code>（下标可以位于数组之外），超出部分补默认值。</dd>
<dt><code>newType</code></dt>
<dd>只有带 <code>Class</code> 的那个重载有：指定返回副本的运行时类型。泛型在运行时被擦掉，想把 <code>U[]</code> 当成 <code>T[]</code> 用就得靠它，例如 <code>Arrays.copyOfRange(old, 0, n, String[].class)</code>。</dd>
</dl>

## 返回值

返回一个长度恒为 `to - from` 的新数组，包含原数组的指定范围；长度不足时用 `null` 或对应基本类型的零值补齐到所需长度：

- `copyOfRange(int[], int, int)` 及各个基本类型重载：返回对应的基本类型数组，结果数组与原数组的类完全相同。
- `copyOfRange(T[], int, int)`：返回 `T[]`，结果数组与原数组的类完全相同。
- `copyOfRange(U[], int, int, Class<? extends T[]>)`：返回运行时类型为 `newType` 的 `T[]`。

| 情况 | 结果 |
|---|---|
| `to <= original.length` | 复制 `original[from]` 到 `original[to - 1]` |
| `to > original.length` | 先复制到末尾，剩下的位置填默认值 |
| `from == to` | 长度为 0 的空数组 |

超出原数组末尾时，各重载填入的默认值如下：

| 数组类型 | 填充值 |
|---|---|
| `boolean[]` | `false` |
| `byte[]` | `(byte)0` |
| `char[]` | `'\u0000'`（空字符） |
| `short[]` | `(short)0` |
| `int[]` | `0` |
| `long[]` | `0L` |
| `float[]` | `0f` |
| `double[]` | `0d` |
| 对象数组（`T[]`、`U[]`） | `null` |

## 异常

| 情况 | 抛出的异常 |
|---|---|
| `from < 0` 或 `from > original.length` | `ArrayIndexOutOfBoundsException` |
| `from > to`（`to` 小于 `from`） | `IllegalArgumentException` |
| `original` 为 `null` | `NullPointerException` |
| 带 `newType` 的重载中，从 `original` 复制的某个元素不是能存入 `newType` 类数组的运行时类型 | `ArrayStoreException` |

## 示例

**截取一段，以及超出末尾时补默认值**

<!-- doctest java/util/Arrays/CopyFill.java#copy-of-range -->
```java
int[] nums = {10, 20, 30, 40, 50};
System.out.println("取 [1, 4): " + Arrays.toString(Arrays.copyOfRange(nums, 1, 4)));
// => 取 [1, 4): [20, 30, 40]
System.out.println("toIndex 超长会补 0: " + Arrays.toString(Arrays.copyOfRange(nums, 3, 7)));
// => toIndex 超长会补 0: [40, 50, 0, 0]
System.out.println("fromIndex == length 给两个 0: " + Arrays.toString(Arrays.copyOfRange(nums, 5, 7)));
// => fromIndex == length 给两个 0: [0, 0]
try {
    Arrays.copyOfRange(nums, 7, 9);
} catch (ArrayIndexOutOfBoundsException e) {
    System.out.println("fromIndex > length -> " + e.getClass().getSimpleName());
// => fromIndex > length -> ArrayIndexOutOfBoundsException
}
```
<!-- /doctest -->

输出逐条对应上表：`[1, 4)` 正常截取；`(3, 7)` 的后两个位置越过原数组末尾，补 `0`；`from` 正好等于长度 5 时，从空位置开始取，得到两个 `0`；`from` 超过长度就抛 `ArrayIndexOutOfBoundsException`，异常类型用 `getSimpleName()` 打印时只有类名。

它只做一次复制：想删中间一个元素、把两段粘回一个数组，都得截两次再自己合并，那已经不属于这个方法要解决的问题。

## 版本兼容性

{{Compat java.util.Arrays#copyOfRange-T-int-int, java.util.Arrays#copyOfRange-int-int-int, java.util.Arrays#copyOfRange-byte-int-int, java.util.Arrays#copyOfRange-char-int-int, java.util.Arrays#copyOfRange-long-int-int, java.util.Arrays#copyOfRange-float-int-int, java.util.Arrays#copyOfRange-short-int-int, java.util.Arrays#copyOfRange-double-int-int, java.util.Arrays#copyOfRange-boolean-int-int, java.util.Arrays#copyOfRange-T-int-int-Class}}

## 参见

- {{Jref java.util.Arrays#copyOf}} —— 从下标 0 开始复制到指定长度
- {{Jref java.util.Arrays#fill}} —— 给截出来的数组填初值
- {{Jref java.util.Arrays#equals}} —— 比较截取结果是否正确
