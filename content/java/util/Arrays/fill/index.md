---
title: fill()
compat: java.util.Arrays#fill
---

# fill()

```java
public static void fill(int[] array, int value)
public static void fill(int[] array, int fromIndex, int toIndex, int value)
public static void fill(Object[] array, Object object)
```

## 描述

`Arrays` 的 **`fill`** 把整个数组（或其中一段）的每个位置都填成同一个值。返回 `void`，就地修改。

共 18 个重载：9 个类型（8 个基本类型 + `Object[]`）各有一个全数组版和一个区间版。全数组版把指定的值赋给指定数组的每个元素；区间版把指定的值赋给指定数组的指定范围，范围从下标 `fromIndex`（含）延伸到下标 `toIndex`（不含）。如果 `fromIndex == toIndex`，要填充的范围为空。

## 参数

<dl class="api-list">
<dt><code>array</code></dt>
<dd>要填充的数组，就地修改。</dd>
<dt><code>value</code></dt>
<dd>填进去的值（<code>char[]</code> 的签名里写作 <code>character</code>，<code>Object[]</code> 写作 <code>object</code>，是同一个参数在不同类型版本的叫法）。对象数组里所有位置都指向<strong>同一个</strong>对象。</dd>
<dt><code>fromIndex</code> / <code>toIndex</code></dt>
<dd>填充范围，半开区间 <code>[fromIndex, toIndex)</code>：<code>fromIndex</code> 是第一个要填充的元素下标（含），<code>toIndex</code> 是最后一个要填充的元素下标（不含）。区间外保持原值；<code>fromIndex == toIndex</code> 时范围为空。</dd>
</dl>

`fill` 最常见的用途是给新数组设初值——`new int[10]` 里全是 `0`，但业务上往往要 `-1`；另一个用途是复用同一个数组前把它清干净（`fill(array, 0)` 或 `fill(array, null)`）。

对象数组有一处必须警惕：`fill` 填的是**引用**，不是副本。`Arrays.fill(list, new StringBuilder())` 会让所有位置指向同一个 `StringBuilder`，改其中一个，全部跟着变。要各自独立，得逐个 `new`：

```java
StringBuilder[] arr = new StringBuilder[3];
for (int i = 0; i < arr.length; i++) {
    arr[i] = new StringBuilder();
}
```

参数错误分两类：`fromIndex > toIndex` 抛 `IllegalArgumentException`；`fromIndex < 0` 或 `toIndex > array.length` 抛 `ArrayIndexOutOfBoundsException`。`fromIndex == toIndex` 合法，什么都不填。对 `Object[]` 重载，如果指定的值不是可存入该数组的运行时类型（例如把 `Integer` 填入 `String[]`），会抛出 `ArrayStoreException`。

## 返回值

没有返回值。

## 异常

| 情况 | 抛出的异常 |
|---|---|
| 区间版中 `fromIndex > toIndex` | `IllegalArgumentException` |
| 区间版中 `fromIndex < 0` 或 `toIndex > array.length` | `ArrayIndexOutOfBoundsException` |
| `Object[]` 重载中指定的值不是可存入该数组的运行时类型 | `ArrayStoreException` |

## 示例

**全填同一个值**

<!-- doctest java/util/Arrays/CopyFill.java#fill-basic -->
```java
int[] grid = new int[5];
Arrays.fill(grid, 7);
System.out.println("全填 7: " + Arrays.toString(grid));
// => 全填 7: [7, 7, 7, 7, 7]
String[] names = new String[3];
Arrays.fill(names, "x");
System.out.println("对象数组同样: " + Arrays.toString(names));
// => 对象数组同样: [x, x, x]
```
<!-- /doctest -->

**只填一段**

<!-- doctest java/util/Arrays/CopyFill.java#fill-range -->
```java
int[] part = new int[6];
Arrays.fill(part, 1, 4, 9);
System.out.println("只填 [1, 4): " + Arrays.toString(part));
// => 只填 [1, 4): [0, 9, 9, 9, 0, 0]
```
<!-- /doctest -->

`[1, 4)` 是下标 1、2、3，其余位置还是 `new int[6]` 的默认值 `0`。

**参数非法时抛什么**

<!-- doctest java/util/Arrays/CopyFill.java#fill-invalid -->
```java
try {
    Arrays.fill(part, 4, 2, 9);
} catch (IllegalArgumentException e) {
    System.out.println("fromIndex > toIndex -> " + e.getClass().getSimpleName());
// => fromIndex > toIndex -> IllegalArgumentException
}
try {
    Arrays.fill(part, -1, 3, 9);
} catch (ArrayIndexOutOfBoundsException e) {
    System.out.println("越界 -> " + e.getClass().getSimpleName());
// => 越界 -> ArrayIndexOutOfBoundsException
}
```
<!-- /doctest -->

两个异常要分清：`fromIndex > toIndex` 是**区间定义**错了（`IllegalArgumentException`），越界是**下标超出数组**（`ArrayIndexOutOfBoundsException`）。

## 版本兼容性

{{Compat java.util.Arrays#fill-int-int, java.util.Arrays#fill-byte-byte, java.util.Arrays#fill-char-char, java.util.Arrays#fill-long-long, java.util.Arrays#fill-float-float, java.util.Arrays#fill-short-short, java.util.Arrays#fill-Object-Object, java.util.Arrays#fill-double-double, java.util.Arrays#fill-boolean-boolean, java.util.Arrays#fill-int-int-int-int, java.util.Arrays#fill-byte-int-int-byte, java.util.Arrays#fill-char-int-int-char, java.util.Arrays#fill-long-int-int-long, java.util.Arrays#fill-float-int-int-float, java.util.Arrays#fill-short-int-int-short, java.util.Arrays#fill-Object-int-int-Object, java.util.Arrays#fill-double-int-int-double, java.util.Arrays#fill-boolean-int-int-boolean}}

## 参见

- {{Jref java.util.Arrays#copyOf}} —— 复制出一个新数组，再填初值
- {{Jref java.util.Arrays#setAll}} —— 按下标生成不同的值，`fill` 只能填同一个值
- {{Jref java.util.Arrays#toString}} —— 填充结果打印出来看
