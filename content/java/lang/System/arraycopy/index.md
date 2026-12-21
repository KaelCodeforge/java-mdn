---
title: arraycopy()
compat: java.lang.System#arraycopy
---

# arraycopy()

```java
public static void arraycopy(Object source, int sourcePosition, Object destination, int destinationPosition, int length)
```

## 描述

`System` 的 **`arraycopy`** 把源数组中从指定位置开始的一段元素复制到目标数组的指定位置。复制的元素个数等于 `length`：源数组下标 `sourcePosition` 到 `sourcePosition + length - 1` 的元素，依次被复制到目标数组下标 `destinationPosition` 到 `destinationPosition + length - 1`。

如果 `source` 和 `destination` 引用的是**同一个数组对象**，复制会像先把源区间的元素复制到一个长度为 `length` 的临时数组、再把临时数组的内容复制回目标位置那样进行，因此源区间和目标区间重叠时结果仍然正确。

## 参数

<dl class="api-list">
<dt><code>source</code></dt>
<dd>源数组，不能为 <code>null</code>。</dd>
<dt><code>sourcePosition</code></dt>
<dd>源数组中的起始下标（从 <code>0</code> 开始）。</dd>
<dt><code>destination</code></dt>
<dd>目标数组，不能为 <code>null</code>。</dd>
<dt><code>destinationPosition</code></dt>
<dd>目标数组中的起始下标（从 <code>0</code> 开始）。</dd>
<dt><code>length</code></dt>
<dd>要复制的数组元素个数，不能为负数。</dd>
</dl>

## 返回值

没有返回值。

## 异常

| 情况 | 抛出的异常 |
|---|---|
| `source` 为 `null` | `NullPointerException`，目标数组不会被修改 |
| `destination` 为 `null` | `NullPointerException` |
| `source` 或 `destination` 引用的对象不是数组；两个数组的元素类型是不同的基本类型；一边是基本类型数组、另一边是引用类型数组 | `ArrayStoreException`，目标数组不会被修改 |
| `sourcePosition`、`destinationPosition` 或 `length` 为负数；或 `sourcePosition + length` 大于 `source.length`；或 `destinationPosition + length` 大于 `destination.length` | `IndexOutOfBoundsException`，目标数组不会被修改 |
| 源数组中某个实际元素无法通过赋值转换存入目标数组的元素类型（典型情况是两个数组都是引用类型） | `ArrayStoreException`。设 k 是最小的、使 `source[sourcePosition + k]` 无法转换的整数，则抛出异常时 k 之前的元素已经复制完成，目标数组的其余位置不变 |

## 示例

**基本复制**

<!-- doctest java/lang/System/SystemJob038Examples.java#arraycopy-basic -->
```java
int[] ints = {10, 20, 30, 40, 50};
int[] target = new int[5];
System.arraycopy(ints, 1, target, 2, 3);
System.out.println("复制 3 个元素后的目标数组 -> " + Arrays.toString(target));
// => 复制 3 个元素后的目标数组 -> [0, 0, 20, 30, 40]
String[] names = {"a", "b"};
String[] copied = new String[4];
System.arraycopy(names, 0, copied, 1, 2);
System.out.println("对象数组复制结果 -> " + Arrays.toString(copied));
// => 对象数组复制结果 -> [null, a, b, null]
```
<!-- /doctest -->

**源数组与目标数组是同一个数组**

<!-- doctest java/lang/System/SystemJob038Examples.java#arraycopy-overlap -->
```java
int[] data = {1, 2, 3, 4, 5};
System.arraycopy(data, 0, data, 1, 4);
System.out.println("向后重叠复制 -> " + Arrays.toString(data));
// => 向后重叠复制 -> [1, 1, 2, 3, 4]
int[] data2 = {1, 2, 3, 4, 5};
System.arraycopy(data2, 1, data2, 0, 4);
System.out.println("向前重叠复制 -> " + Arrays.toString(data2));
// => 向前重叠复制 -> [2, 3, 4, 5, 5]
```
<!-- /doctest -->

**各种边界与异常**

<!-- doctest java/lang/System/SystemJob038Examples.java#arraycopy-errors -->
```java
try {
    System.arraycopy(null, 0, new int[2], 0, 1);
} catch (NullPointerException e) {
    System.out.println("源数组为 null -> " + e.getClass().getSimpleName());
// => 源数组为 null -> NullPointerException
}
try {
    System.arraycopy(new int[2], 0, null, 0, 1);
} catch (NullPointerException e) {
    System.out.println("目标数组为 null -> " + e.getClass().getSimpleName());
// => 目标数组为 null -> NullPointerException
}
try {
    System.arraycopy(new int[2], 0, new long[2], 0, 1);
} catch (ArrayStoreException e) {
    System.out.println("基本类型不同 -> " + e.getClass().getSimpleName());
// => 基本类型不同 -> ArrayStoreException
}
try {
    System.arraycopy(new int[2], 0, new String[2], 0, 1);
} catch (ArrayStoreException e) {
    System.out.println("基本类型复制到引用数组 -> " + e.getClass().getSimpleName());
// => 基本类型复制到引用数组 -> ArrayStoreException
}
try {
    System.arraycopy(new int[2], 1, new int[2], 0, 5);
} catch (IndexOutOfBoundsException e) {
    System.out.println("复制范围越界 -> " + (e instanceof IndexOutOfBoundsException));
// => 复制范围越界 -> true
}
Object[] objects = {"a", "b", Integer.valueOf(42), "d"};
String[] strings = new String[4];
try {
    System.arraycopy(objects, 0, strings, 0, 4);
} catch (ArrayStoreException e) {
    System.out.println("元素类型不兼容 -> " + e.getClass().getSimpleName()
            + "，部分复制结果 " + Arrays.toString(strings));
// => 元素类型不兼容 -> ArrayStoreException，部分复制结果 [a, b, null, null]
}
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.lang.System#arraycopy}}

## 参见

- {{Jref java.util.Arrays#copyOf-int-int}}：返回新数组的拷贝，不改变源数组
- {{Jref java.lang.System#identityHashCode}}：与数组配合使用的另一个底层工具
- [`System`](../index.md)：这个类型的全部成员
