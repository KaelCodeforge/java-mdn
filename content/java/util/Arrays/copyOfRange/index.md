---
title: copyOfRange()
compat: java.util.Arrays#copyOfRange
---

# copyOfRange()

`Arrays` 的 **`copyOfRange`** 复制数组中的一段 `[from, to)` 到新数组。它是唯一允许 `to` **超过原数组长度**的批量方法——超出的部分补默认值，所以既能截取，也能顺手扩容。

```java
public static int[] copyOfRange(int[] original, int from, int to)
public static <T> T[] copyOfRange(T[] original, int from, int to)
public static <T, U> T[] copyOfRange(U[] original, int from, int to, Class<? extends T[]> newType)
```

共 10 个重载：8 个基本类型各一个，加 `Object[]` 版和带目标类型的泛型版。

## 参数

<dl class="api-list">
<dt><code>original</code></dt>
<dd>原数组，为 <code>null</code> 时抛 <code>NullPointerException</code>。</dd>
<dt><code>from</code></dt>
<dd>起始下标，<strong>包含</strong>。必须满足 <code>0 &lt;= from &lt;= original.length</code>，可以等于长度（此时复制出来的全是默认值）。</dd>
<dt><code>to</code></dt>
<dd>结束下标，<strong>不包含</strong>。可以大于 <code>original.length</code>，超出部分补默认值。</dd>
</dl>

## 返回值

一个长度恒为 `to - from` 的新数组：

| 情况 | 结果 |
|---|---|
| `to <= original.length` | 复制 `original[from]` 到 `original[to - 1]` |
| `to > original.length` | 先复制到末尾，剩下的位置填默认值 |
| `from == to` | 长度为 0 的空数组 |

三种参数错误各抛不同异常，别混：

| 情况 | 异常 |
|---|---|
| `from < 0` 或 `from > original.length` | `ArrayIndexOutOfBoundsException` |
| `from > to` | `IllegalArgumentException` |
| `original == null` | `NullPointerException` |

注意 `to < 0` 不会单独报数组越界，它会先撞上 `from > to`（因为 `from >= 0`），抛 `IllegalArgumentException`。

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

**删除中间一个元素**（拼接左右两段）

```java
int[] all = {10, 20, 30, 40};
int[] removed = new int[all.length - 1];
System.arraycopy(all, 0, removed, 0, 2);                    // [10, 20]
System.arraycopy(all, 3, removed, 2, all.length - 3);       // [40]
// removed == {10, 20, 40}
```

要拼接两段 `copyOfRange` 的结果，还得先合到一个新数组里，不如上面这样直接 `System.arraycopy` 两次利落。

## 版本兼容性

{{Compat java.util.Arrays#copyOfRange-T-int-int, java.util.Arrays#copyOfRange-int-int-int, java.util.Arrays#copyOfRange-byte-int-int, java.util.Arrays#copyOfRange-char-int-int, java.util.Arrays#copyOfRange-long-int-int, java.util.Arrays#copyOfRange-float-int-int, java.util.Arrays#copyOfRange-short-int-int, java.util.Arrays#copyOfRange-double-int-int, java.util.Arrays#copyOfRange-boolean-int-int, java.util.Arrays#copyOfRange-T-int-int-Class}}

## 参见

- {{Jref java.util.Arrays#copyOf}} —— 从下标 0 开始复制到指定长度
- {{Jref java.util.Arrays#fill}} —— 给截出来的数组填初值
- {{Jref java.util.Arrays#equals}} —— 比较截取结果是否正确
